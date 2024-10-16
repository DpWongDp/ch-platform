package com.sn.platform.module.rule.compoents;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleTriggerVO;
import com.sn.platform.module.rule.enums.TriggerTypeEnum;
import com.sn.platform.module.rule.mq.producer.MessageResultProducer;
import com.sn.platform.module.rule.solt.CustomContext;
import com.sn.platform.module.security.api.alarm.dto.RuleAlarmMessageDTO;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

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
    
    private final MessageResultProducer<RuleAlarmMessageDTO> resultProducer;
    
    @Override
    public void process() throws Exception {
        CustomContext context = this.getContextBean(CustomContext.class);
        List<RuleTriggerVO> matchTriggerVOList = context.getMatchTriggerVOList();
        List<RuleTriggerVO> mismatchTriggerVOList = context.getMismatchTriggerVOList();
        if (log.isDebugEnabled()) {
            log.info("matchTriggerVOList size: [{}], mismatchTriggerVOList size: [{}]", matchTriggerVOList.size(), mismatchTriggerVOList.size());
        }
        // 组装结果，通知到事件中心(告警记录)
        String triggerType = context.getTriggerType();
        Boolean autoCancel = context.getAutoCancel();
        if (StrUtil.equals(triggerType, TriggerTypeEnum.matchAll.getId())) {
            if (autoCancel && CollectionUtil.isNotEmpty(mismatchTriggerVOList)) {
                // 存在消警 + 不匹配队列中也有数据，则只需要处理不匹配队列即可
                RuleAlarmMessageDTO alarmMessageDTO = convert(context, mismatchTriggerVOList, true);
                resultProducer.send(alarmMessageDTO);
            } else if (!autoCancel && CollectionUtil.isNotEmpty(matchTriggerVOList)) {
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
                RuleAlarmMessageDTO alarmMessageDTO = convert(context, mismatchTriggerVOList, false);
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
    }
    
    private RuleAlarmMessageDTO convert(CustomContext context, List<RuleTriggerVO> triggerVOS, Boolean cancel) {
        RuleAlarmMessageDTO result = RuleAlarmMessageDTO.of();
        DeviceRespDTO deviceRespDTO = context.getDeviceRespDTO();
        result.setRuleId(context.getId());
        result.setDeviceCode(deviceRespDTO.getDeviceCode());
        result.setDeviceName(deviceRespDTO.getDeviceName());
        result.setDevicePlaceId(deviceRespDTO.getDevicePlaceId());
        result.setDevicePlace(deviceRespDTO.getDevicePlace());
        result.setDeviceProductId(deviceRespDTO.getProductId());
        result.setDeviceProductName(deviceRespDTO.getProductName());
        result.setAlarmType(convertAlarmType(context.getAlarmType()));
        result.setAlarmTime(LocalDateTimeUtils.now());
        result.setAlarmRules(context.getName());
        result.setAlarmDesc(formatDescriptions(
                context.getDeviceRespDTO(), context.getProductSimpleInfoDTO().getProductName(), triggerVOS));
        result.setAutoCancel(cancel);
        return result;
    }
    
    /**
     * 将告警规则类型转换成告警记录的告警类型
     *
     * @param type (1超规范报警、2故障报警)
     * @return {@link com.sn.platform.module.security.dal.dataobject.alarm.AlarmEventDO#alarmType} 30超规范报警 31故障报警
     */
    private Integer convertAlarmType(Integer type) {
        // (1超规范报警、2故障报警)
        switch (type) {
            case 1 -> {
                return 30;
            }
            case 2 -> {
                return 31;
            }
        }
        return -1;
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
        triggers.forEach(tri -> {
            sb.append(tri.getName()).append(tri.getSymbol()).append(tri.getThreshold()).append("则触发告警，");
        });
        triggers.forEach(tri -> {
            sb.append("当前").append(tri.getName()).append(tri.getValue()).append(tri.getUnit()).append("超出正常范围").append(";");
        });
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
        boolean isUntreated = !ObjectUtil.isNotNull(context) && (CollectionUtil.isNotEmpty(context.getMatchTriggerVOList()) || CollectionUtil.isNotEmpty(context.getMismatchTriggerVOList()));
        if (!isUntreated) {
            // 不需要处理，则无后续处理逻辑
            ending();
        }
        return isUntreated;
    }
    
    void ending() {
        this.setIsEnd(true);
    }
}
