package com.sn.platform.module.event.enums.event;

import lombok.AllArgsConstructor;
import lombok.Getter;

import static cn.hutool.core.util.ArrayUtil.firstMatch;

/**
 * @author ZHH
 * @description 业务事件状态映射
 * @date 2023/11/6 11:01
 */
@AllArgsConstructor
@Getter
public enum EventTypeStatusEnum {

    AI_FIN(EventTypeEnum.AI_ALARM, EventStatusEnum.FIN.getValue().toString(), EventStatusEnum.FIN),
    AI_DEALING(EventTypeEnum.AI_ALARM,EventStatusEnum.DEALING.getValue().toString(), EventStatusEnum.DEALING),
    AI_PENDING(EventTypeEnum.AI_ALARM, EventStatusEnum.PENDING.getValue().toString(), EventStatusEnum.PENDING),

    // 隐患处理： 待处理(待整改)→处理中(待验收、待再整改、待复查)→已处理(已整改、逾期未整改)
    YH_FIN(EventTypeEnum.DEFECT_TREATMENT, convertVulnerabilityHandlingState(EventStatusEnum.FIN), EventStatusEnum.FIN),
    YH_DEALING(EventTypeEnum.DEFECT_TREATMENT, convertVulnerabilityHandlingState(EventStatusEnum.DEALING), EventStatusEnum.DEALING),
    YH_PENDING(EventTypeEnum.DEFECT_TREATMENT, convertVulnerabilityHandlingState(EventStatusEnum.PENDING), EventStatusEnum.PENDING),

    YJ_FIN(EventTypeEnum.EMERGENCY_DRILL, null, EventStatusEnum.FIN),
    YJ_PENDING(EventTypeEnum.EMERGENCY_DRILL, null, EventStatusEnum.PENDING),

    PX_FIN(EventTypeEnum.SAFETY_TRAINING, EventStatusEnum.FIN.getValue().toString(), EventStatusEnum.FIN),
    PX_DEALING(EventTypeEnum.SAFETY_TRAINING,EventStatusEnum.DEALING.getValue().toString(), EventStatusEnum.DEALING),
    PX_PENDING(EventTypeEnum.SAFETY_TRAINING, EventStatusEnum.PENDING.getValue().toString(), EventStatusEnum.PENDING),

    KS_FIN(EventTypeEnum.SAFETY_EXAM, EventStatusEnum.FIN.getValue().toString(), EventStatusEnum.FIN),
    KS_DEALING(EventTypeEnum.SAFETY_EXAM,EventStatusEnum.DEALING.getValue().toString(), EventStatusEnum.DEALING),
    KS_PENDING(EventTypeEnum.SAFETY_EXAM, EventStatusEnum.PENDING.getValue().toString(), EventStatusEnum.PENDING),
    // 巡检处理： 待处理(待派单)→处理中(处理中、待审核)→已处理(已完成)
    XJ_FIN(EventTypeEnum.MAINTENANCE_PATROL, null, EventStatusEnum.FIN),
    XJ_DEALING(EventTypeEnum.MAINTENANCE_PATROL, null, EventStatusEnum.DEALING),
    XJ_PENDING(EventTypeEnum.MAINTENANCE_PATROL, null, EventStatusEnum.PENDING),
    // 报修处理： 待处理(待派单)→处理中(处理中)→已处理(已完成)
    BX_FIN(EventTypeEnum.MAINTENANCE_REPAIR, null, EventStatusEnum.FIN),
    BX_DEALING(EventTypeEnum.MAINTENANCE_REPAIR, null, EventStatusEnum.DEALING),
    BX_PENDING(EventTypeEnum.MAINTENANCE_REPAIR, null, EventStatusEnum.PENDING),
    // 维保处理： 待处理(待派单)→处理中(处理中、待审核)→已处理(已完成)
    WB_FIN(EventTypeEnum.MAINTENANCE_TEMPLATE, null, EventStatusEnum.FIN),
    WB_DEALING(EventTypeEnum.MAINTENANCE_TEMPLATE, null, EventStatusEnum.DEALING),
    WB_PENDING(EventTypeEnum.MAINTENANCE_TEMPLATE, null, EventStatusEnum.PENDING),
    ;

    
    /**
     * <pre class="code">
     *     待处理(待审核)→处理中(待整改、待验收)→已处理(无隐患、已整改)
     * </pre>
     * @param statusEnum {@linkplain EventStatusEnum 事件状态（已处理，处理中，待处理）} 事件状态（已处理，处理中，待处理）
     */
    private static String convertCasualPhotoState(EventStatusEnum statusEnum) {
        return null;
    }

    private final EventTypeEnum eventType;
    private final String status;
    private final EventStatusEnum eventStatus;

    public static EventTypeStatusEnum valueOf(Integer eventType, Integer status){
        return  firstMatch(eventTypeStatusEnum -> eventTypeStatusEnum.getEventType().getValue().equals(eventType)
                && eventTypeStatusEnum.getStatus().contains(status.toString()) , values());
    }

    /**
     * <pre class="code">
     *     待处理(待整改)→处理中(待验收、待再整改、待复查)→已处理(已整改、逾期未整改)
     * </pre>
     * @param statusEnum {@linkplain EventStatusEnum 事件状态（已处理，处理中，待处理）} 事件状态（已处理，处理中，待处理）
     */
    private static String convertVulnerabilityHandlingState(EventStatusEnum statusEnum) {
        return null;
    }

    public static void main(String[] args) {
        String s = convertVulnerabilityHandlingState(EventStatusEnum.PENDING);
        System.out.println("s = " + s);
        s = convertVulnerabilityHandlingState(EventStatusEnum.DEALING);
        System.out.println("s = " + s);
        s = convertVulnerabilityHandlingState(EventStatusEnum.FIN);
        System.out.println("s = " + s);
    }
}
