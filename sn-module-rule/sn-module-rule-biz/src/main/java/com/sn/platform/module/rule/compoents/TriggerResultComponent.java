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
 * <h1>触发结果CMPz</h1>
 *
 * @author laona
 * @since 2024-10-11
 */
@Slf4j
@LiteflowComponent(value = "triggerResultCmp", name = "触发结果CMP")
@RequiredArgsConstructor
public class TriggerResultComponent extends NodeComponent {
    
    //final String PREFIX = "limiterCmp:ruleInfo";
    private final MessageResultProducer<RuleAlarmMessageDTO> resultProducer;
    private final RedisTemplate<String, Object> redisTemplate;
    private final NoticeLevelService noticeLevelService;
    private final RuleRateLimiterUtils ruleRateLimiterUtils;

    @Override
    public void process() throws Exception {
        CustomContext context = this.getContextBean(CustomContext.class);
        Map<String, Object> payload = this.getRequestData();

        // **添加消息打印**
        log.info("[TriggerResultComponent] 处理触发结果: payload={}, ruleId={}",
                JSONUtil.toJsonStr(payload), context.getId());

        List<RuleTriggerVO> matchTriggerVOList = context.getMatchTriggerVOList();
        List<RuleTriggerVO> mismatchTriggerVOList = context.getMismatchTriggerVOList();
        if (log.isDebugEnabled()) {
            log.info("matchTriggerVOList size: [{}], mismatchTriggerVOList size: [{}]",
                    CollectionUtil.size(matchTriggerVOList), CollectionUtil.size(mismatchTriggerVOList));
        }
        //String rateLimiterCmpKey = PREFIX + StrUtil.COLON + context.getId();
        String rateLimiterCmpKey = ruleRateLimiterUtils.generateLimitKey(context,this.getRequestData());
        // 如果为-1，则不设置频率限制
        if (Boolean.TRUE.equals(redisTemplate.hasKey(rateLimiterCmpKey))) {
            log.warn("[TriggerSwitchComponent], 限流， key: [{}]，不执行后续逻辑", rateLimiterCmpKey);
            ending();
            return;
        }
        // 组装结果，通知到事件中心(告警记录)
        String triggerType = context.getTriggerType();
        Boolean autoCancel = context.getAutoCancel();
        if (StrUtil.equals(triggerType, TriggerTypeEnum.matchAll.getId())) {
            if (autoCancel && CollectionUtil.isNotEmpty(mismatchTriggerVOList)) {
                // 存在消警 + 不匹配队列中也有数据，则只需要处理不匹配队列即可
                RuleAlarmMessageDTO alarmMessageDTO = convert(context, mismatchTriggerVOList, true);
                resultProducer.send(alarmMessageDTO);
            } else if (CollectionUtil.isNotEmpty(matchTriggerVOList)) {
                // 存则匹配成功，只需要产生告警信息即可
                RuleAlarmMessageDTO alarmMessageDTO = convert(context, matchTriggerVOList, false);
                resultProducer.send(alarmMessageDTO);
            } else {
                log.warn("[TriggerResultComponent] matchAll context but error: [{}]", context);
                ending();
            }
        } else if (StrUtil.equals(triggerType, TriggerTypeEnum.matchAny.getId())) {
            if (CollectionUtil.isNotEmpty(matchTriggerVOList)) {
                // 存在匹配的规则，则需要产生告警记录，处理 matchTriggerVOList
                RuleAlarmMessageDTO alarmMessageDTO = convert(context, matchTriggerVOList, false);
                resultProducer.send(alarmMessageDTO);
            } else if (autoCancel && CollectionUtil.isNotEmpty(mismatchTriggerVOList)) {
                // 有自动消警 + 不匹配队列中也有数据，处理 mismatchTriggerVOList
                // 存在匹配的规则，则需要产生告警记录，处理 matchTriggerVOList
                RuleAlarmMessageDTO alarmMessageDTO = convert(context, mismatchTriggerVOList, true);
                resultProducer.send(alarmMessageDTO);
            } else {
                // 乱七八糟的数据，不进行处理
                log.warn("[TriggerResultComponent] matchAny context but error: [{}]", context);
                ending();
            }
        } else {
            log.debug("[TriggerResultComponent] 未知 triggerType, context: [{}]", context);
            ending();
            return;
        }

        ruleRateLimiterUtils.ruleRateLimit(context,this.getRequestData());
       // long expireSecond = Optional.ofNullable(context.getFrequency()).orElse(-1L);
       // if (expireSecond <= 0) {
       //     return;
       // }
        // 进行限流
       // redisTemplate.opsForValue().set(rateLimiterCmpKey, 1, expireSecond, TimeUnit.SECONDS);
    }
    
    private RuleAlarmMessageDTO convert(CustomContext context, List<RuleTriggerVO> triggerVOS, Boolean cancel) {
        RuleAlarmMessageDTO result = RuleAlarmMessageDTO.of();
        DeviceRespDTO deviceRespDTO = context.getDeviceRespDTO();
        result.setDeviceId(deviceRespDTO.getId());
        result.setRuleId(context.getId());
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
        return result;
    }

    /**
     * 提供通知等级(提供缓存机制)
     * @param id id
     * @return 通知等级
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
     * 告警描述：（根据前面填写内容）<br/>
     * [设备位置]【[产品名称][设备编号]】[属性1][触发条件1][参数值范围1][单位1]，[运算符][属性n][触发条件n][参数值范围n][单位n]则触发告警，
     * 当前[属性1][实时数值][单位1]超出正常范围，当前[属性n][实时数值][单位n]超出正常范围。<br/>
     * 如：A栋502室【温湿度传感器CGQ9072681】温度＞30℃或湿度小＜70%则触发告警，当前温度32℃超出正常范围，当前湿度60%超出正常范围。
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
    
    /**
     * 告警描述：（根据前面填写内容）<br/>
     * [设备位置]【[产品名称][设备编号]】[属性1][触发条件1][参数值范围1][单位1]，[运算符][属性n][触发条件n][参数值范围n][单位n]则触发告警，
     * 当前[属性1][实时数值][单位1]超出正常范围，当前[属性n][实时数值][单位n]超出正常范围。<br/>
     * 如：A栋502室【温湿度传感器CGQ9072681】温度＞30℃或湿度小＜70%则触发告警，当前温度32℃超出正常范围，当前湿度60%超出正常范围。
     */
    private String formatDescription(String name, RuleTriggerVO rule) {
        return """
                %s[%s] 当前值:%s %s 阈值:%s
                """.formatted(name, rule.getCode(), rule.getValue(), rule.getCondition(), rule.getThreshold());
    }
    
    
     @Override
     public boolean isAccess() {
         CustomContext context = this.getContextBean(CustomContext.class);
         // 待处理的告警 + 消警数据不能为空
         if (CollectionUtil.isEmpty(context.getMatchTriggerVOList())
                 && CollectionUtil.isEmpty(context.getMismatchTriggerVOList())) {
             // 不需要处理，则无后续处理逻辑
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
