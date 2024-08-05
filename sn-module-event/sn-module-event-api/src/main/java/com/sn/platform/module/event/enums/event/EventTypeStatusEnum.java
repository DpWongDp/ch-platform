package com.sn.platform.module.event.enums.event;

import cn.hutool.core.util.StrUtil;
import com.sn.platform.module.emergency.enums.EmergencyDataTypeEnums;
import com.sn.platform.module.maintenance.enums.MaintenanceEnums;
import com.sn.platform.module.risk.enums.assesstaskrisk.AssessRiskObjectStateEnum;
import com.sn.platform.module.risk.enums.casualphoto.CasualPhotoStateEnum;
import com.sn.platform.module.risk.enums.vulnerability.VulnerabilityStateEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.stream.Collectors;
import java.util.stream.Stream;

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

    FX_FIN(EventTypeEnum.RISK_ASSESS, AssessRiskObjectStateEnum.CHECKED.getCode().toString(), EventStatusEnum.FIN),
    FX_DEALING(EventTypeEnum.RISK_ASSESS,AssessRiskObjectStateEnum.SALESMAN_AUDIT.getCode().toString().concat(",")+ AssessRiskObjectStateEnum.LEADER_AUDIT.getCode(), EventStatusEnum.DEALING),
    FX_PENDING(EventTypeEnum.RISK_ASSESS, AssessRiskObjectStateEnum.WAITING_START.getType(), EventStatusEnum.PENDING),
    
    // 随手拍：待处理(待审核)→处理中(待整改、待验收)→已处理(无隐患、已整改)
    SSP_FIN(EventTypeEnum.SAFE_SNAP, convertCasualPhotoState(EventStatusEnum.FIN), EventStatusEnum.FIN),
    SSP_DEALING(EventTypeEnum.SAFE_SNAP, convertCasualPhotoState(EventStatusEnum.DEALING), EventStatusEnum.DEALING),
    SSP_PENDING(EventTypeEnum.SAFE_SNAP, convertCasualPhotoState(EventStatusEnum.PENDING), EventStatusEnum.PENDING),
    
    // 安全检查(检查状态，传参时已经处理)： 待处理(未检查)→已处理(已检查)
    AQ_FIN(EventTypeEnum.SAFETY_INSPECTION, EventStatusEnum.FIN.getValue().toString(), EventStatusEnum.FIN),
    AQ_PENDING(EventTypeEnum.SAFETY_INSPECTION, EventStatusEnum.PENDING.getValue().toString(), EventStatusEnum.PENDING),
    
    // 隐患处理： 待处理(待整改)→处理中(待验收、待再整改、待复查)→已处理(已整改、逾期未整改)
    YH_FIN(EventTypeEnum.DEFECT_TREATMENT, convertVulnerabilityHandlingState(EventStatusEnum.FIN), EventStatusEnum.FIN),
    YH_DEALING(EventTypeEnum.DEFECT_TREATMENT, convertVulnerabilityHandlingState(EventStatusEnum.DEALING), EventStatusEnum.DEALING),
    YH_PENDING(EventTypeEnum.DEFECT_TREATMENT, convertVulnerabilityHandlingState(EventStatusEnum.PENDING), EventStatusEnum.PENDING),

    YJ_FIN(EventTypeEnum.EMERGENCY_DRILL, EmergencyDataTypeEnums.DRILL_START.getValue(), EventStatusEnum.FIN),
    YJ_PENDING(EventTypeEnum.EMERGENCY_DRILL, EmergencyDataTypeEnums.DRILL_STOP.getValue(), EventStatusEnum.PENDING),

    PX_FIN(EventTypeEnum.SAFETY_TRAINING, EventStatusEnum.FIN.getValue().toString(), EventStatusEnum.FIN),
    PX_DEALING(EventTypeEnum.SAFETY_TRAINING,EventStatusEnum.DEALING.getValue().toString(), EventStatusEnum.DEALING),
    PX_PENDING(EventTypeEnum.SAFETY_TRAINING, EventStatusEnum.PENDING.getValue().toString(), EventStatusEnum.PENDING),

    KS_FIN(EventTypeEnum.SAFETY_EXAM, EventStatusEnum.FIN.getValue().toString(), EventStatusEnum.FIN),
    KS_DEALING(EventTypeEnum.SAFETY_EXAM,EventStatusEnum.DEALING.getValue().toString(), EventStatusEnum.DEALING),
    KS_PENDING(EventTypeEnum.SAFETY_EXAM, EventStatusEnum.PENDING.getValue().toString(), EventStatusEnum.PENDING),
    // 巡检处理： 待处理(待派单)→处理中(处理中、待审核)→已处理(已完成)
    XJ_FIN(EventTypeEnum.MAINTENANCE_PATROL, MaintenanceEnums.MAINTENANCE_ORDER_TYPE_4.getValue(), EventStatusEnum.FIN),
    XJ_DEALING(EventTypeEnum.MAINTENANCE_PATROL, MaintenanceEnums.MAINTENANCE_ORDER_TYPE_2.getValue(), EventStatusEnum.DEALING),
    XJ_PENDING(EventTypeEnum.MAINTENANCE_PATROL, MaintenanceEnums.MAINTENANCE_ORDER_TYPE_1.getValue().toString(), EventStatusEnum.PENDING),
    // 报修处理： 待处理(待派单)→处理中(处理中)→已处理(已完成)
    BX_FIN(EventTypeEnum.MAINTENANCE_REPAIR, MaintenanceEnums.REPAIR_ORDER_TYPE_3.getValue(), EventStatusEnum.FIN),
    BX_DEALING(EventTypeEnum.MAINTENANCE_REPAIR, MaintenanceEnums.REPAIR_ORDER_TYPE_2.getValue(), EventStatusEnum.DEALING),
    BX_PENDING(EventTypeEnum.MAINTENANCE_REPAIR, MaintenanceEnums.REPAIR_ORDER_TYPE_1.getValue(), EventStatusEnum.PENDING),
    // 维保处理： 待处理(待派单)→处理中(处理中、待审核)→已处理(已完成)
    WB_FIN(EventTypeEnum.MAINTENANCE_TEMPLATE, MaintenanceEnums.MAINTENANCE_ORDER_TYPE_4.getValue(), EventStatusEnum.FIN),
    WB_DEALING(EventTypeEnum.MAINTENANCE_TEMPLATE, MaintenanceEnums.MAINTENANCE_ORDER_TYPE_2.getValue(), EventStatusEnum.DEALING),
    WB_PENDING(EventTypeEnum.MAINTENANCE_TEMPLATE, MaintenanceEnums.MAINTENANCE_ORDER_TYPE_1.getValue(), EventStatusEnum.PENDING),
    ;

    
    /**
     * 通过事件状态获取随手拍的状态转换成列表 {@linkplain CasualPhotoStateEnum 随手拍事件类型枚举类} 字符串(使用,分割)
     * <pre class="code">
     *     待处理(待审核)→处理中(待整改、待验收)→已处理(无隐患、已整改)
     * </pre>
     * @param statusEnum {@linkplain EventStatusEnum 事件状态（已处理，处理中，待处理）} 事件状态（已处理，处理中，待处理）
     * @return 对应数据的状态 {@linkplain CasualPhotoStateEnum 随手拍事件类型枚举类} 集合字符串(使用, 分割)
     */
    private static String convertCasualPhotoState(EventStatusEnum statusEnum) {
        if (EventStatusEnum.FIN.equals(statusEnum)) {
            // 已处理(无隐患、已整改)
            return Stream.of(
                            CasualPhotoStateEnum.NO_VULNERABILITY,
                            CasualPhotoStateEnum.SUCCESS_ACCEPTED
                    )
                    .mapToInt(CasualPhotoStateEnum::getCode)
                    .mapToObj(String::valueOf)
                    .collect(Collectors.joining(StrUtil.COMMA));
        } else if (EventStatusEnum.DEALING.equals(statusEnum)) {
            // 处理中(待整改、待验收)
            return Stream.of(
                            CasualPhotoStateEnum.REFORM_WAIT,
                            CasualPhotoStateEnum.ACCEPT_WAIT
                    )
                    .mapToInt(CasualPhotoStateEnum::getCode)
                    .mapToObj(String::valueOf)
                    .collect(Collectors.joining(StrUtil.COMMA));
        } else {
            // EventStatusEnum.PENDING, 待处理(待审核)
            return String.valueOf(CasualPhotoStateEnum.JUDGING.getCode());
        }
    }
    
    private final EventTypeEnum eventType;
    private final String status;
    private final EventStatusEnum eventStatus;

    public static EventTypeStatusEnum valueOf(Integer eventType, Integer status){
        return  firstMatch(eventTypeStatusEnum -> eventTypeStatusEnum.getEventType().getValue().equals(eventType)
                && eventTypeStatusEnum.getStatus().contains(status.toString()) , values());
    }
    
    /**
     * 通过事件状态获取隐患处理的状态转换成列表 {@linkplain VulnerabilityStateEnum 隐患处理记录状态枚举类} 字符串(使用,分割)
     * <pre class="code">
     *     待处理(待整改)→处理中(待验收、待再整改、待复查)→已处理(已整改、逾期未整改)
     * </pre>
     * @param statusEnum {@linkplain EventStatusEnum 事件状态（已处理，处理中，待处理）} 事件状态（已处理，处理中，待处理）
     * @return 对应数据的状态 {@linkplain VulnerabilityStateEnum 隐患处理记录状态枚举类} 集合字符串(使用, 分割)
     */
    private static String convertVulnerabilityHandlingState(EventStatusEnum statusEnum) {
        if (EventStatusEnum.FIN.equals(statusEnum)) {
            // 已处理(已整改、逾期未整改)
            return Stream.of(
                            VulnerabilityStateEnum.REFORM_COMPLETE,
                            VulnerabilityStateEnum.REFORM_OUT_OF_DATE
                    ).mapToInt(VulnerabilityStateEnum::getCode)
                    .mapToObj(String::valueOf)
                    .collect(Collectors.joining(StrUtil.COMMA));
        } else if (EventStatusEnum.DEALING.equals(statusEnum)) {
            // 处理中(待验收、待再整改、待复查)
            return Stream.of(
                            VulnerabilityStateEnum.ACCEPT_WAITING,
                            VulnerabilityStateEnum.REFORM_WAITING_AGAIN,
                            VulnerabilityStateEnum.REVIEW_WAITING
                    ).mapToInt(VulnerabilityStateEnum::getCode)
                    .mapToObj(String::valueOf)
                    .collect(Collectors.joining(StrUtil.COMMA));
        } else {
            // VulnerabilityStateEnum.PENDING   待处理(待整改)
            return Stream.of(
                            VulnerabilityStateEnum.REFORM_WAITING
                    ).mapToInt(VulnerabilityStateEnum::getCode)
                    .mapToObj(String::valueOf)
                    .collect(Collectors.joining(StrUtil.COMMA));
        }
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
