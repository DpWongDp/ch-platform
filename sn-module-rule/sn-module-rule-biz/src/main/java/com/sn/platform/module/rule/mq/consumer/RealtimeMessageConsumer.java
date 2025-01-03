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
import com.sn.platform.framework.redis.utils.RedisUtil;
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
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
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
public class RealtimeMessageConsumer implements Consumer<Message<CustomMessage>> {
    /**
     * 缓存 key
     */
    private final String CACHE_PREFIX = "RULE_CACHE:REALTIME_MESSAGE:";
    
    @Resource
    private FlowExecutor flowExecutor;
    @Resource
    private DeviceApi deviceApi;
    @Resource
    private RuleInfoService ruleInfoService;
    @Resource
    private RedisUtil redisUtil;

    @Override
    public void accept(Message<CustomMessage> customMessage) {
        CustomMessage message = customMessage.getPayload();
        log.debug("[RealTimeMessageConsumer] receive message: {}, msgTime: [{}]", message,
                LocalDateTimeUtil.format(LocalDateTimeUtil.of(message.getTimestamp()),
                        FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND));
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
            customContext.setNoticeLevelId(info.getLevelId());

            // success
            String traceId = Optional.ofNullable(message.getMessageId())
                    .filter(StrUtil::isBlankIfStr).orElse(IdUtil.fastSimpleUUID());
            LiteflowResponse response = flowExecutor.execute2RespWithRid(
                    "ruleEngineChain", message.getPayload(), traceId, customContext);
            log.info("Liteflow Response execute result: [{}]", JSONUtil.toJsonStr(response));
        }
    }
    
    /**
     * 获取生效的规则
     *
     * @param productId  产品ID
     * @param deviceCode 设备编号
     * @return 生效的规则列表
     */
    private List<RuleInfoRespVO> getRuleInfoList(Long productId, String deviceCode) {
        String redisKey = CACHE_PREFIX + "RULE_INFO:" + deviceCode;
        if (redisUtil.hasKey(redisKey)) {
            List<RuleInfoRespVO> resultList = JSONUtil.toList(redisUtil.getStr(redisKey), RuleInfoRespVO.class);
            if (CollectionUtil.isNotEmpty(resultList)) {
                return resultList;
            }
        }
        List<RuleInfoDO> legalRuleInfoList = ruleInfoService.getLegalRuleInfoList(productId, deviceCode);
        if (CollectionUtil.isEmpty(legalRuleInfoList)) {
            return List.of();
        }
        List<RuleInfoRespVO> data = legalRuleInfoList.stream()
                .map(info -> BeanUtil.copyProperties(info, RuleInfoRespVO.class))
                .collect(Collectors.toList());
        redisUtil.set(redisKey, JSONUtil.toJsonStr(data), 180);
        return data;
    }
    
    /**
     * 筛选上报信息中有效的物模型
     *
     * @param payload         上报信息体
     * @param deriveMetadata  设备物模型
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
        String redisKey = CACHE_PREFIX + "PRODUCT:" + productId;
        if (redisUtil.hasKey(redisKey)) {
            ProductSimpleInfoDTO result = JSONUtil.toBean(redisUtil.getStr(redisKey), ProductSimpleInfoDTO.class);
            if (ObjectUtil.isNotNull(result)) {
                return result;
            }
        }
        TenantContextHolder.setIgnore(true);
        ProductSimpleInfoDTO data = deviceApi.getProductInfo(Long.parseLong(productId)).getUncheckedData();
        if (ObjectUtil.isEmpty(data)) {
            return null;
        }
        redisUtil.set(redisKey, JSONUtil.toJsonStr(data), 180);
        return data;
    }
    
    /**
     * 通过设备编号获取设备信息
     */
    private DeviceRespDTO getDevice(@NonNull String deviceCode) {
        String redisKey = CACHE_PREFIX + "DEVICE:" + deviceCode;
        if (redisUtil.hasKey(redisKey)) {
            DeviceRespDTO result = JSONUtil.toBean(redisUtil.getStr(redisKey), DeviceRespDTO.class);
            if (ObjectUtil.isNotNull(result)) {
                return result;
            }
        }
        TenantContextHolder.setIgnore(true);
        CommonResult<DeviceRespDTO> byDeviceCode = deviceApi.getByDeviceCode(DeviceQueryRespDTO.of().setDeviceCode(deviceCode));
        log.info("getDevice: [{}]", JSONUtil.toJsonStr(byDeviceCode));
        DeviceRespDTO data = Optional.ofNullable(byDeviceCode)
                .filter(CommonResult::isSuccess)
                .map(CommonResult::getData)
                .orElse(null);
        if (ObjectUtil.isEmpty(data)) {
            log.warn("[getDevice]获取设备信息失败:[{}]", JSONUtil.toJsonStr(data));
            return null;
        }
        redisUtil.set(redisKey, JSONUtil.toJsonStr(data), 180);
        return data;
    }

}
