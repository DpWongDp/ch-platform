package com.sn.platform.module.rule.mq.consumer;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.device.dto.ProductSimpleInfoDTO;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleInfoRespVO;
import com.sn.platform.module.rule.dal.dataobject.ruleinfo.RuleInfoDO;
import com.sn.platform.module.rule.domain.message.CustomMessage;
import com.sn.platform.module.rule.service.ruleinfo.RuleInfoService;
import com.sn.platform.module.rule.solt.CustomContext;
import com.yomahub.liteflow.core.FlowExecutor;
import com.yomahub.liteflow.flow.LiteflowResponse;
import jakarta.annotation.Resource;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * <h1>资产实时消息消费者</h1>
 *
 * @author laona
 * @since 2024-10-09
 */
@Slf4j
@Component
@RocketMQMessageListener(
        topic = "kxc_tp_assets_properties_report",
        consumerGroup = "kxc_tp_assets_realtime_report_consume_group222",
        maxReconsumeTimes = 1,
        consumeTimeout = 30L
)
public class RealtimeMessageConsumer implements RocketMQListener<CustomMessage> {

    @Resource
    private FlowExecutor flowExecutor;
    @Resource
    private DeviceApi deviceApi;
    @Resource
    private RuleInfoService ruleInfoService;
    
    
    @Override
    public void onMessage(CustomMessage message) {
        // CustomMessage message = customMessageMessage.getPayload();
        if (log.isDebugEnabled()) {
            log.debug("[RealTimeMessageConsumer] receive message: {}, msgTime: [{}]", message,
                    LocalDateTimeUtil.format(LocalDateTimeUtil.of(message.getTimestamp()), FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND));
        }
        if (!message.validate()) {
            log.warn("[RealTimeMessageConsumer] 非法上报信息 message: [{}]", message);
            return;
        }
        // mock tenant id
        TenantContextHolder.setTenantId(message.getTenantId());
        // 设备信息
        String deviceCode = message.getThingId();
        DeviceRespDTO deviceInfo = getDevice(deviceCode);
        if (ObjectUtil.isNull(deviceInfo)) {
            log.warn("[RealTimeMessageConsumer] 设备不存在, deviceCode: [{}] ", deviceCode);
            return;
        }
        // 产品信息
        String productId = deviceInfo.getProductId();
        ProductSimpleInfoDTO productInfo = getProductInfo(productId);
        if (ObjectUtil.isNull(productInfo)) {
            log.warn("[RealTimeMessageConsumer] 产品不存在, deviceCode: [{}], productId: [{}]", deviceCode, productId);
            return;
        }
        // 生效规则
        List<RuleInfoRespVO> ruleInfoList = getRuleInfoList(productInfo.getId(), deviceCode);
        if (CollectionUtil.isEmpty(ruleInfoList)) {
            log.warn("[RealTimeMessageConsumer] 没有生效的规则, deviceCode: [{}], productId: [{}]", deviceCode, productId);
            return;
        }
        
        // 组装 ruleInfoContext
        for (RuleInfoRespVO info : ruleInfoList) {
            CustomContext customContext = BeanUtil.copyProperties(info, CustomContext.class);
            customContext.setDeviceRespDTO(deviceInfo);
            customContext.setProductSimpleInfoDTO(productInfo);
            
            // success
            String traceId = Optional.ofNullable(message.getMessageId())
                    .filter(StrUtil::isBlankIfStr).orElse(IdUtil.fastSimpleUUID());
            LiteflowResponse response = flowExecutor.execute2RespWithRid(
                    "ruleEngineChain", message.getPayload(), traceId, customContext);
            log.info("LiteflowResponse execute result: [{}]", JSONUtil.toJsonStr(response));
        }

        // // 组装 ruleInfoContext
        // Flux.fromIterable(ruleInfoList)
        //         .map(info -> {
        //             CustomContext customContext = BeanUtil.copyProperties(info, CustomContext.class);
        //             customContext.setDeviceRespDTO(deviceInfo);
        //             customContext.setProductSimpleInfoDTO(productInfo);
        //             return customContext;
        //         })
        //         .doOnError(error -> {
        //             log.error("Error occurred in Reactor flow: [{}]", error.getLocalizedMessage(), error);
        //         })
        //         .subscribe(ctx -> {
        //             // success
        //             String traceId = Optional.ofNullable(message.getMessageId())
        //                     .filter(StrUtil::isBlankIfStr).orElse(IdUtil.fastSimpleUUID());
        //             LiteflowResponse response = flowExecutor.execute2RespWithRid(
        //                     "ruleEngineChain", message.getPayload(), traceId, ctx);
        //             log.info("LiteflowResponse execute result: [{}]", JSONUtil.toJsonStr(response));
        //         }, err -> {
        //             // error
        //             log.error("[RealTimeMessageConsumer] 执行 ruleEngineChain 失败: [{}]", err.getMessage());
        //         }, () -> {
        //             // complete
        //             log.debug("[RealTimeMessageConsumer] 执行 ruleEngineChain 完成, message : [{}]", message);
        //         });
    }

    /**
     * 获取生效的规则
     * @param productId 产品ID
     * @param deviceCode 设备编号
     * @return 生效的规则列表
     */
    private List<RuleInfoRespVO> getRuleInfoList(Long productId, String deviceCode) {
        List<RuleInfoDO> legalRuleInfoList = ruleInfoService.getLegalRuleInfoList(productId, deviceCode);
        if (CollectionUtil.isEmpty(legalRuleInfoList)) {
            return List.of();
        }
        return legalRuleInfoList.stream()
                .map(info -> BeanUtil.copyProperties(info, RuleInfoRespVO.class))
                .collect(Collectors.toList());
        // return Flux.fromIterable(legalRuleInfoList)
        //         .map(info -> BeanUtil.copyProperties(info, RuleInfoRespVO.class))
        //         .collectList()
        //         .block();
    }

    /**
     * 筛选上报信息中有效的物模型
     * @param payload 上报信息体
     * @param deriveMetadata 设备物模型
     * @param productMetadata 产品物模型
     * @return 有效的上报信息，如果有则返回 map，没有有效数据则返回 size == 0 或者为 map == null，
     */
    private Map<String, Object> filterPayload(Map<String, Object> payload, String deriveMetadata, String productMetadata) {
        if (CollectionUtil.isEmpty(payload)) {
            return Map.of();
        }
        if (StrUtil.isBlank(deriveMetadata) && StrUtil.isBlank(productMetadata)) {
            return null;
        }

        Map<String, Object> deviceMetadataMap = BeanUtil.toBean(deriveMetadata, Map.class);
        Map<String, Object> productMetadataMap = BeanUtil.toBean(productMetadata, Map.class);
        final Map<String, Object> metadataMap = merge(deviceMetadataMap, productMetadataMap);
        if (CollectionUtil.isEmpty(metadataMap)) {
            return Map.of();
        }
        return payload.entrySet()
                .stream()
                .filter(e -> metadataMap.containsKey(e.getKey()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    public <K, V> Map<K, V> merge(Map<K, V> map1, Map<K, V> map2) {
        map1 = MapUtil.emptyIfNull(map1);
        map2 = MapUtil.emptyIfNull(map2);
        map1.putAll(map2);
        return map1;
    }

    /**
     * 通过产品ID获取产品信息
     */
    private ProductSimpleInfoDTO getProductInfo(String productId) {
        TenantContextHolder.setIgnore(true);
        return deviceApi.getProductInfo(Long.parseLong(productId)).getCheckedData();
    }

    /**
     * 通过设备编号获取设备信息
     */
    private DeviceRespDTO getDevice(@NonNull String deviceCode) {
        TenantContextHolder.setIgnore(true);
        CommonResult<DeviceRespDTO> byDeviceCode = deviceApi.getByDeviceCode(DeviceQueryRespDTO.of().setDeviceCode(deviceCode));
        log.info("getDevice: [{}]", JSONUtil.toJsonStr(byDeviceCode));
        return byDeviceCode.getCheckedData();
    }
}
