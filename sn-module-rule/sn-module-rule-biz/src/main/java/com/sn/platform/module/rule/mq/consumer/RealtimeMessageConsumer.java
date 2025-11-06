package com.sn.platform.module.rule.mq.consumer;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.framework.tenant.core.util.TenantUtils;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.device.dto.ProductSimpleInfoDTO;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleInfoRespVO;
import com.sn.platform.module.rule.dal.dataobject.ruleinfo.RuleInfoDO;
import com.sn.platform.module.rule.dal.redis.RedisKeyConstants;
import com.sn.platform.module.rule.domain.message.CustomMessage;
import com.sn.platform.module.rule.service.ruleinfo.RuleInfoService;
import com.sn.platform.module.rule.solt.CustomContext;
import com.sn.platform.module.rule.util.MdcTaskWrapper;
import com.sn.platform.module.rule.util.TraceIdContext;
import com.yomahub.liteflow.core.FlowExecutor;
import com.yomahub.liteflow.flow.LiteflowResponse;
import jakarta.annotation.Resource;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 资产实时消息消费者
 *
 * @author laona
 * @since 2024-10-09
 */
@Slf4j
@Component
public class RealtimeMessageConsumer implements Consumer<Message<CustomMessage>> {

    @Resource
    private FlowExecutor flowExecutor;
    @Resource
    private DeviceApi deviceApi;
    @Resource
    private RuleInfoService ruleInfoService;
    @Resource
    private RedisUtil redisUtil;
    @Autowired
    @Qualifier("messageProcessorPool")
    private Executor messageProcessorExecutor;

    @Override
    public void accept(Message<CustomMessage> customMessage) {
        CustomMessage message = customMessage.getPayload();
        String traceId = IdUtil.fastSimpleUUID();

        TraceIdContext.setTraceId(traceId);

        log.info("[RealtimeMessageConsumer] 接收消息: thingId={}, tenantId={}, timestamp={}, messageId={}, payload={}",
                message.getThingId(), message.getTenantId(), message.getTimestamp(),
                message.getMessageId(), JSONUtil.toJsonStr(message));

        // 使用MdcTaskWrapper包装异步任务，确保MDC上下文传递
        CompletableFuture.runAsync(
                MdcTaskWrapper.wrap(() -> processMessage(customMessage, traceId)),
                messageProcessorExecutor
        ).exceptionally(ex -> {
            log.error("[RealtimeMessageConsumer] 规则执行异常: thingId={}", message.getThingId(), ex);
            return null;
        });
    }

    private void processMessage(Message<CustomMessage> customMessage, String traceId) {
        try {
            CustomMessage message = customMessage.getPayload();

            log.debug("[RealtimeMessageConsumer] receive message: {}, msgTime: [{}]", message,
                    LocalDateTimeUtil.format(LocalDateTimeUtil.of(message.getTimestamp()),
                            FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND));

            if (!message.validate()) {
                log.warn("[RealtimeMessageConsumer] 消息验证失败: {}", JSONUtil.toJsonStr(message));
                return;
            }

            if (ObjectUtil.isNull(message.getTenantId())) {
                log.warn("[RealtimeMessageConsumer] 租户ID为空: {}", JSONUtil.toJsonStr(message));
                return;
            }

            log.info("[RealtimeMessageConsumer] 开始处理租户消息: tenantId={}", message.getTenantId());

            TenantUtils.execute(message.getTenantId(), () -> {
                String thingId = message.getThingId();
                log.info("[RealtimeMessageConsumer] 获取设备信息: thingId={}", thingId);
                DeviceRespDTO deviceInfo = getDevice(thingId);
                if (ObjectUtil.isNull(deviceInfo)) {
                    log.warn("[RealtimeMessageConsumer] 设备不存在，处理终止: thingId={}", thingId);
                    return;
                }
                log.info("[RealtimeMessageConsumer] 设备信息获取成功: deviceId={}, deviceCode={}, productId={}, deviceName={}",
                        deviceInfo.getId(), deviceInfo.getDeviceCode(), deviceInfo.getProductId(), deviceInfo.getDeviceName());

                String productId = deviceInfo.getProductId();
                log.info("[RealtimeMessageConsumer] 获取产品信息: productId={}", productId);
                ProductSimpleInfoDTO productInfo = this.getProductInfo(productId);
                if (ObjectUtil.isNull(productInfo)) {
                    log.warn("[RealtimeMessageConsumer] 产品不存在，处理终止: thingId={}, productId={}", thingId, productId);
                    return;
                }
                log.info("[RealtimeMessageConsumer] 产品信息获取成功: productName={}", productInfo.getProductName());

                log.info("[RealtimeMessageConsumer] 获取生效规则: productId={}, thingId={}", productInfo.getId(), thingId);
                List<RuleInfoRespVO> ruleInfoList = getRuleInfoList(productInfo.getId(), thingId);
                if (CollectionUtil.isEmpty(ruleInfoList)) {
                    log.warn("[RealtimeMessageConsumer] 没有生效的规则，处理终止: thingId={}, productId={}", thingId, productId);
                    return;
                }

                log.info("[RealtimeMessageConsumer] 找到{}条生效规则，开始逐一处理", ruleInfoList.size());

                for (int i = 0; i < ruleInfoList.size(); i++) {
                    RuleInfoRespVO info = ruleInfoList.get(i);

                    String ruleTraceId = traceId + "_RULE_" + info.getId() + "_" + (i + 1);
                    TraceIdContext.setTraceId(ruleTraceId);

                    log.info("[RealtimeMessageConsumer] 开始执行规则[{}/{}]: ruleId={}, ruleName={}, triggerType={}, frequency={}",
                            i + 1, ruleInfoList.size(), info.getId(), info.getName(), info.getTriggerType(), info.getFrequency());

                    log.info("[RealtimeMessageConsumer] 规则详细信息: autoCancel={}, alarmType={}, levelId={}",
                            info.getAutoCancel(), info.getAlarmType(), info.getLevelId());

                    CustomContext customContext = BeanUtil.copyProperties(info, CustomContext.class);
                    customContext.setDeviceRespDTO(deviceInfo);
                    customContext.setProductSimpleInfoDTO(productInfo);
                    customContext.setNoticeLevelId(info.getLevelId());
                    customContext.setTraceId(ruleTraceId);

                    try {
                        log.info("[RealtimeMessageConsumer] 准备执行LiteFlow链路: chainName=ruleEngineChain");

                        LiteflowResponse response = flowExecutor.execute2RespWithRid(
                                "ruleEngineChain", message.getPayload(), ruleTraceId, customContext);

                        log.info("[RealtimeMessageConsumer] 规则执行完成: chainId={}, success={}, message={}, executeTime={}",
                                response.getChainId(), response.isSuccess(), response.getMessage(), response.getExecuteStepStrWithTime());

                        if (!response.isSuccess()) {
                            log.error("[RealtimeMessageConsumer] 规则执行失败: cause={}, executeSteps={}",
                                    response.getCause(), response.getExecuteStepStr());
                        }
                    } catch (Exception e) {
                        log.error("[RealtimeMessageConsumer] 规则执行异常: ruleId={}", info.getId(), e);
                    }
                }

                log.info("[RealtimeMessageConsumer] 所有规则处理完成");
            });
        } catch (Throwable e) {
            log.error("[RealtimeMessageConsumer] 消息处理异常", e);
        }
    }

    private List<RuleInfoRespVO> getRuleInfoList(String productId, String thingId) {
        String redisKey = RedisKeyConstants.CACHE_PREFIX_RULE_INFO + thingId;

        log.debug("[RealtimeMessageConsumer] 检查规则缓存: key={}", redisKey);
        if (redisUtil.hasKey(redisKey)) {
            List<RuleInfoRespVO> resultList = JSONUtil.toList(redisUtil.getStr(redisKey), RuleInfoRespVO.class);
            if (CollectionUtil.isNotEmpty(resultList)) {
                log.info("[RealtimeMessageConsumer] 从缓存获取到{}条规则", resultList.size());
                return resultList;
            }
        }

        log.info("[RealtimeMessageConsumer] 从数据库查询规则: productId={}, thingId={}", productId, thingId);
        List<RuleInfoDO> legalRuleInfoList = ruleInfoService.getLegalRuleInfoList(productId, thingId);
        if (CollectionUtil.isEmpty(legalRuleInfoList)) {
            log.info("[RealtimeMessageConsumer] 数据库查询结果为空");
            return List.of();
        }

        List<RuleInfoRespVO> data = legalRuleInfoList.stream()
                .map(info -> BeanUtil.copyProperties(info, RuleInfoRespVO.class))
                .collect(Collectors.toList());

        int expireTime = 180 + RandomUtil.randomInt(60);
        redisUtil.set(redisKey, JSONUtil.toJsonStr(data), expireTime);
        log.info("[RealtimeMessageConsumer] 规则缓存更新: 规则数量={}, 缓存时间={}秒", data.size(), expireTime);

        return data;
    }

    private ProductSimpleInfoDTO getProductInfo(String productId) {
        String redisKey = RedisKeyConstants.CACHE_PREFIX_PRODUCT + productId;

        log.debug("[RealtimeMessageConsumer] 检查产品缓存: key={}", redisKey);
        if (redisUtil.hasKey(redisKey)) {
            ProductSimpleInfoDTO result = JSONUtil.toBean(redisUtil.getStr(redisKey), ProductSimpleInfoDTO.class);
            if (ObjectUtil.isNotNull(result) && StrUtil.isNotBlank(result.getId())) {
                log.info("[RealtimeMessageConsumer] 从缓存获取产品信息成功");
                return result;
            }
        }

        log.info("[RealtimeMessageConsumer] 调用产品API: productId={}", productId);
        ProductSimpleInfoDTO data = deviceApi.getProductInfo(productId).getUncheckedData();
        if (ObjectUtil.isEmpty(data)) {
            log.warn("[RealtimeMessageConsumer] 产品API返回空数据");
            return null;
        }

        int expireTime = 180 + RandomUtil.randomInt(60);
        redisUtil.set(redisKey, JSONUtil.toJsonStr(data), expireTime);
        log.info("[RealtimeMessageConsumer] 产品缓存更新: 缓存时间={}秒", expireTime);

        return data;
    }

    private DeviceRespDTO getDevice(@NonNull String thingId) {
        log.info("[RealtimeMessageConsumer] 调用设备API: thingId={}", thingId);
        CommonResult<DeviceRespDTO> byThirdId = deviceApi.getByThirdId(thingId);
        log.info("[RealtimeMessageConsumer] 设备API响应: {}", JSONUtil.toJsonStr(byThirdId));

        DeviceRespDTO data = Optional.ofNullable(byThirdId)
                .filter(result -> {
                    boolean success = result.isSuccess();
                    log.debug("[RealtimeMessageConsumer] 设备API调用成功: {}", success);
                    return success;
                })
                .map(CommonResult::getData)
                .orElse(null);

        if (ObjectUtil.isEmpty(data)) {
            log.warn("[RealtimeMessageConsumer] 获取设备信息失败: response={}", JSONUtil.toJsonStr(byThirdId));
            return null;
        }

        return data;
    }
}
