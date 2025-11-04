package com.sn.platform.module.rule.compoents;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleTriggerVO;
import com.sn.platform.module.rule.dal.dataobject.noticelevel.NoticeLevelDO;
import com.sn.platform.module.rule.enums.TriggerTypeEnum;
import com.sn.platform.module.rule.mq.producer.MessageResultProducer;
import com.sn.platform.module.rule.service.noticelevel.NoticeLevelService;
import com.sn.platform.module.rule.solt.CustomContext;
import com.sn.platform.module.rule.util.RuleRateLimiterUtils;
import com.sn.platform.module.security.api.alarm.dto.RuleAlarmMessageDTO;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

/**
 * <h1>触发结果CMP</h1>
 *
 * @author laona
 * @since 2024-10-11
 */
@Slf4j
@LiteflowComponent(value = "triggerResultCmp", name = "触发结果CMP")
@RequiredArgsConstructor
public class TriggerResultComponent extends NodeComponent {

    private final MessageResultProducer<RuleAlarmMessageDTO> resultProducer;
    private final RedisTemplate<String, Object> redisTemplate;
    private final NoticeLevelService noticeLevelService;
    private final RuleRateLimiterUtils ruleRateLimiterUtils;

    @Override
    public void process() throws Exception {
        CustomContext context = this.getContextBean(CustomContext.class);
        Map<String, Object> payload = this.getRequestData();
        String traceId = context.getTraceId(); // 从Context获取TraceId

        log.info("[TRACE-{}] [TriggerResultComponent] 开始处理触发结果: ruleId={}", traceId, context.getId());

        List<RuleTriggerVO> matchTriggerVOList = context.getMatchTriggerVOList();
        List<RuleTriggerVO> mismatchTriggerVOList = context.getMismatchTriggerVOList();

        log.info("[TRACE-{}] [TriggerResultComponent] 匹配条件数量: {}, 不匹配条件数量: {}",
                traceId, CollectionUtil.size(matchTriggerVOList), CollectionUtil.size(mismatchTriggerVOList));

        // **添加消息打印**
        log.info("[TRACE-{}] [TriggerResultComponent] 处理触发结果: payload={}, ruleId={}",
                traceId, JSONUtil.toJsonStr(payload), context.getId());

        if (log.isDebugEnabled()) {
            log.info("matchTriggerVOList size: [{}], mismatchTriggerVOList size: [{}]",
                    CollectionUtil.size(matchTriggerVOList), CollectionUtil.size(mismatchTriggerVOList));
        }

        // 判断是否为消警消息
        boolean isCancelMessage = CollectionUtil.isEmpty(matchTriggerVOList)
                && CollectionUtil.isNotEmpty(mismatchTriggerVOList)
                && context.getAutoCancel();

        log.info("[TRACE-{}] [TriggerResultComponent] 消息类型判断: isCancelMessage={}", traceId, isCancelMessage);

        // 消警消息豁免限流
        String rateLimiterCmpKey = ruleRateLimiterUtils.generateLimitKey(context, this.getRequestData());
        if (!isCancelMessage && Boolean.TRUE.equals(redisTemplate.hasKey(rateLimiterCmpKey))) {
            log.warn("[TRACE-{}] [TriggerResultComponent] 触发限流，跳过告警结果处理: key={}", traceId, rateLimiterCmpKey);
            log.warn("[TriggerSwitchComponent], 限流， key: [{}]，不执行后续逻辑", rateLimiterCmpKey);
            ending();
            return;
        }

        if (isCancelMessage) {
            log.info("[TRACE-{}] [TriggerResultComponent] 消警消息豁免限流检查", traceId);
        }

        // 组装结果，通知到事件中心(告警记录)
        String triggerType = context.getTriggerType();
        Boolean autoCancel = context.getAutoCancel();

        log.info("[TRACE-{}] [TriggerResultComponent] 处理参数: triggerType={}, autoCancel={}", traceId, triggerType, autoCancel);

        RuleAlarmMessageDTO alarmMessageDTO = null;

        if (StrUtil.equals(triggerType, TriggerTypeEnum.matchAll.getId())) {
            log.info("[TRACE-{}] [TriggerResultComponent] 处理全匹配模式结果", traceId);

            if (autoCancel && CollectionUtil.isNotEmpty(mismatchTriggerVOList)) {
                // 存在消警 + 不匹配队列中也有数据，则只需要处理不匹配队列即可
                log.info("[TRACE-{}] [TriggerResultComponent] 生成消警消息: 不匹配条件数={}", traceId, mismatchTriggerVOList.size());
                alarmMessageDTO = convert(context, mismatchTriggerVOList, true, traceId);
                resultProducer.send(alarmMessageDTO);

                // 消警成功后清除限流key
                Boolean deleted = redisTemplate.delete(rateLimiterCmpKey);
                log.info("[TRACE-{}] [TriggerResultComponent] 消警完成，清除限流: key={}, deleted={}",
                        traceId, rateLimiterCmpKey, deleted);

            } else if (CollectionUtil.isNotEmpty(matchTriggerVOList)) {
                // 存在匹配成功，只需要产生告警信息即可
                log.info("[TRACE-{}] [TriggerResultComponent] 生成告警消息: 匹配条件数={}", traceId, matchTriggerVOList.size());
                alarmMessageDTO = convert(context, matchTriggerVOList, false, traceId);
                resultProducer.send(alarmMessageDTO);
                // **设置限流**
                ruleRateLimiterUtils.ruleRateLimit(context, this.getRequestData());
                log.info("[TRACE-{}] [TriggerResultComponent] 告警完成，设置限流: key={}", traceId, rateLimiterCmpKey);
            } else {
                log.warn("[TRACE-{}] [TriggerResultComponent] 全匹配模式但无有效结果: context={}", traceId, JSONUtil.toJsonStr(context));
                log.warn("[TriggerResultComponent] matchAll context but error: [{}]", context);
                ending();
            }
        } else if (StrUtil.equals(triggerType, TriggerTypeEnum.matchAny.getId())) {
            log.info("[TRACE-{}] [TriggerResultComponent] 处理任意匹配模式结果", traceId);

            if (CollectionUtil.isNotEmpty(matchTriggerVOList)) {
                // 存在匹配的规则，则需要产生告警记录，处理 matchTriggerVOList
                log.info("[TRACE-{}] [TriggerResultComponent] 生成告警消息: 匹配条件数={}", traceId, matchTriggerVOList.size());
                alarmMessageDTO = convert(context, matchTriggerVOList, false, traceId);
                resultProducer.send(alarmMessageDTO);
                // **设置限流**
                ruleRateLimiterUtils.ruleRateLimit(context, this.getRequestData());
                log.info("[TRACE-{}] [TriggerResultComponent] 告警完成，设置限流: key={}", traceId, rateLimiterCmpKey);

            } else if (autoCancel && CollectionUtil.isNotEmpty(mismatchTriggerVOList)) {
                // 有自动消警 + 不匹配队列中也有数据，处理 mismatchTriggerVOList
                log.info("[TRACE-{}] [TriggerResultComponent] 生成消警消息: 不匹配条件数={}", traceId, mismatchTriggerVOList.size());
                alarmMessageDTO = convert(context, mismatchTriggerVOList, true, traceId);
                resultProducer.send(alarmMessageDTO);

                // 消警成功后清除限流key
                Boolean deleted = redisTemplate.delete(rateLimiterCmpKey);
                log.info("[TRACE-{}] [TriggerResultComponent] 消警完成，清除限流: key={}, deleted={}",
                        traceId, rateLimiterCmpKey, deleted);

            } else {
                // 乱七八糟的数据，不进行处理
                log.warn("[TRACE-{}] [TriggerResultComponent] 任意匹配模式但无有效结果: context={}", traceId, JSONUtil.toJsonStr(context));
                log.warn("[TriggerResultComponent] matchAny context but error: [{}]", context);
                ending();
            }
        } else {
            log.error("[TRACE-{}] [TriggerResultComponent] 未知触发类型: triggerType={}", traceId, triggerType);
            log.debug("[TriggerResultComponent] 未知 triggerType, context: [{}]", context);
            ending();
            return;
        }

        if (alarmMessageDTO != null) {
            log.info("[TRACE-{}] [TriggerResultComponent] 发送告警消息: deviceId={}, ruleId={}, alarmType={}, isCancel={}",
                    traceId, alarmMessageDTO.getDeviceId(), alarmMessageDTO.getRuleId(),
                    alarmMessageDTO.getAlarmType(), alarmMessageDTO.getAutoCancel());
            try {
                log.info("[TRACE-{}] [TriggerResultComponent] 告警消息发送成功", traceId);
            } catch (Exception e) {
                log.error("[TRACE-{}] [TriggerResultComponent] 告警消息发送失败", traceId, e);
            }
        }

        log.info("[TRACE-{}] [TriggerResultComponent] 触发结果处理完成", traceId);
    }

    private RuleAlarmMessageDTO convert(CustomContext context, List<RuleTriggerVO> triggerVOS, Boolean cancel, String traceId) {
        log.info("[TRACE-{}] [TriggerResultComponent] 开始转换告警消息: triggerCount={}, isCancel={}", traceId, triggerVOS.size(), cancel);

        RuleAlarmMessageDTO result = RuleAlarmMessageDTO.of();
        DeviceRespDTO deviceRespDTO = context.getDeviceRespDTO();
        result.setDeviceId(deviceRespDTO.getId());
        result.setRuleId(context.getId());
        result.setRuleType(context.getType());
        result.setDeviceCode(deviceRespDTO.getDeviceCode());
        result.setDeviceName(deviceRespDTO.getDeviceName());
        result.setDeviceSpaceId(deviceRespDTO.getDevicePlaceId());
        result.setDeviceSpace(deviceRespDTO.getDevicePlace());
        result.setDeviceProductId(deviceRespDTO.getProductId());
        result.setDeviceProductName(deviceRespDTO.getProductName());
        // 2024年10月18日: 按照新的类型进行上报 (1超规范报警、2故障报警)
        result.setAlarmType(context.getAlarmType());
        result.setAlarmTime(LocalDateTimeUtils.now());
        result.setAlarmName(context.getName());
        // 有正常的级别则按照正常的级别进行，如果没有，则设置为 -1，对应到告警记录就是未知级别
        Optional.ofNullable(context.getNoticeLevelId())
                .map(this::getNoticeLevel)
                .ifPresentOrElse(res -> result.setAlarmLevel(res.getOrdinal()), () -> result.setAlarmLevel(-1));
        result.setAlarmDesc(formatDescriptions(
                context.getDeviceRespDTO(), context.getProductSimpleInfoDTO().getProductName(), triggerVOS));
        result.setAutoCancel(cancel);
        // 设置当前租户 id
        result.setTenantId(TenantContextHolder.getTenantId());

        log.info("[TRACE-{}] [TriggerResultComponent] 告警消息转换完成: alarmName={}, alarmDesc={}",
                traceId, result.getAlarmName(), result.getAlarmDesc());

        return result;
    }

    private RuleAlarmMessageDTO convert(CustomContext context, List<RuleTriggerVO> triggerVOS, Boolean cancel) {
        return convert(context, triggerVOS, cancel, "LEGACY");
    }

    /**
     * 提供通知等级(提供缓存机制)
     */
    private NoticeLevelDO getNoticeLevel(String id) {
        String cacheKey = "rule:notice_level:" + StrUtil.COLON + id;
        if (redisTemplate.hasKey(cacheKey)) {
            return JSONUtil.toBean((String) redisTemplate.opsForValue().get(cacheKey), NoticeLevelDO.class);
        }
        NoticeLevelDO noticeLevel = noticeLevelService.getNoticeLevel(id);
        if (noticeLevel == null) {
            return null;
        }
        redisTemplate.opsForValue().set(cacheKey, JSONUtil.toJsonStr(noticeLevel), 180, TimeUnit.SECONDS);
        return noticeLevelService.getNoticeLevel(id);
    }

    /**
     * 告警描述格式化
     */
    private String formatDescriptions(DeviceRespDTO device, String productName, List<RuleTriggerVO> triggers) {
        StringBuilder sb = new StringBuilder();
        // [设备位置]【[产品名称][设备编号]】
        sb.append(device.getSpaceName()).append("【").append(productName).append(device.getDeviceCode()).append("】");
        triggers.forEach(tri -> sb.append("状态为")
                .append(tri.getName())
                .append("，触发告警")
        );
        return sb.toString();
    }

    private String formatDescription(String name, RuleTriggerVO rule) {
        return """
                %s[%s] 当前值:%s %s 阈值:%s
                """.formatted(name, rule.getCode(), rule.getValue(), rule.getCondition(), rule.getThreshold());
    }

    @Override
    public boolean isAccess() {
        CustomContext context = this.getContextBean(CustomContext.class);
        String traceId = context.getTraceId(); // 从Context获取TraceId

        boolean hasMatchTriggers = CollectionUtil.isNotEmpty(context.getMatchTriggerVOList());
        boolean hasMismatchTriggers = CollectionUtil.isNotEmpty(context.getMismatchTriggerVOList());

        log.info("[TRACE-{}] [TriggerResultComponent] 访问权限检查: hasMatchTriggers={}, hasMismatchTriggers={}",
                traceId, hasMatchTriggers, hasMismatchTriggers);

        // 待处理的告警 + 消警数据不能为空
        if (!hasMatchTriggers && !hasMismatchTriggers) {
            // 不需要处理，则无后续处理逻辑
            log.warn("[TRACE-{}] [TriggerResultComponent] 无待处理的告警和消警数据，跳过处理", traceId);
            log.debug("[TriggerResultComponent] 不需要处理，不进入该节点. context: [{}]", context);
            ending();
            return false;
        }
        return true;
    }

    void ending() {
        this.setIsEnd(true);
    }
}
