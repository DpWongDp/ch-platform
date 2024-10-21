package com.sn.platform.module.security.controller.admin.eventalarm.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 安全管理告警新增/修改 Request VO")
@Data
public class EventAlarmSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "5815")
    private String id;

    @Schema(description = "告警时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "告警时间不能为空")
    private LocalDateTime alarmTime;

    @Schema(description = "告警等级", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "告警等级不能为空")
    private Integer alarmLevel;

    @Schema(description = "告警类型（门禁异常故障告警、黑名单人员告警、陌生人告警、未穿戴安全帽告警、未穿戴劳保服告警、人员匹配告警、玩手机告警、打电话告警、在离岗告警、倒地告警、人数异常告警、车辆违停告警、车辆超速告警、声光报警、高温告警、明火告警、烟雾告警）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "告警类型（门禁异常故障告警、黑名单人员告警、陌生人告警、未穿戴安全帽告警、未穿戴劳保服告警、人员匹配告警、玩手机告警、打电话告警、在离岗告警、倒地告警、人数异常告警、车辆违停告警、车辆超速告警、声光报警、高温告警、明火告警、烟雾告警）不能为空")
    private Integer alarmType;

    @Schema(description = "事件编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "事件编码不能为空")
    private String eventCode;

    @Schema(description = "设备id", example = "31324")
    private String deviceId;

    @Schema(description = "设备code")
    private String deviceCode;

    @Schema(description = "处理状态 0待处理 1已经派单 2已处理", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "处理状态 0待处理 1已经派单 2已处理不能为空")
    private Integer status;

    @Schema(description = "是否生成工单 true转换成1，false转换成0", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否生成工单 true转换成1，false转换成0不能为空")
    private Integer isOrder;

    @Schema(description = "是否误报 1正常 2误报")
    private Integer isFalse;

    @Schema(description = "处理人", example = "6402")
    private String handlerId;
    
    @Schema(description = "处理人电话")
    private String handlerMobile;

    @Schema(description = "处理时间")
    private LocalDateTime handleTime;
    /**
     * 处理结果<br/>
     * {@see AlarmHandleResultEnum} 告警记录处理结果枚举类
     */
    @Schema(description = "处理结果")
    private String handleResult;

    @Schema(description = "处理意见")
    private String handleSuggestion;

    @Schema(description = "告警地点")
    private String alarmAddress;

    @Schema(description = "告警描述")
    private String alarmDesc;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "告警图片URL", example = "https://www.iocoder.cn")
    private String photoUrl;

    @Schema(description = "处理照片文件名   ----暂时废弃")
    private String handlePhoto;

    @Schema(description = "流程id", example = "22794")
    private String flowId;

    @Schema(description = "工单编号")
    private String orderCode;

    @Schema(description = "工单类型（order_type）", example = "1")
    private Integer orderType;

    @Schema(description = "工单名称", example = "李四")
    private String orderName;
    
    /**
     * 工单处理人
     */
    @Schema(description = "工单处理人")
    private String orderHandler;
    /**
     * 工单处理人手机号
     */
    @Schema(description = "工单处理人手机号")
    private String orderHandlerMobile;
    /**
     * 工单状态
     */
    @Schema(description = "工单状态")
    private Integer orderStatus;
    /**
     * 工单附件(json)
     */
    @Schema(description = "工单附件(json)")
    private String orderAttach;
    /**
     * 工单说明
     */
    @Schema(description = "工单说明")
    private String orderRemarks;

    @Schema(description = "处理图片URL", example = "https://www.iocoder.cn")
    private String handleUrl;

    @Schema(description = "设备点位", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "设备点位不能为空")
    private String devicePlace;

    @Schema(description = "录像回放地址", example = "https://www.iocoder.cn")
    private String videoBackUrl;

    @Schema(description = "第三方标识")
    private String deviceNameEn;

    @Schema(description = "处理方式（0人工处理 1仅做记录）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "处理方式（0人工处理 1仅做记录）不能为空")
    private Integer dealType;

    @Schema(description = "设备名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotEmpty(message = "设备名称不能为空")
    private String deviceName;

    @Schema(description = "设备位置id", requiredMode = Schema.RequiredMode.REQUIRED, example = "32504")
    @NotEmpty(message = "设备位置id不能为空")
    private String devicePlaceId;

    @Schema(description = "告警规则")
    private String alarmRules;

    @Schema(description = "关联工艺")
    private String relatedProcesses;

    @Schema(description = "触发属性")
    private String triggerAttr;

    @Schema(description = "触发属性名称", example = "张三")
    private String triggerName;

    @Schema(description = "属性单位")
    private String attrUnit;

    @Schema(description = "告警数值")
    private String alarmValue;

    @Schema(description = "触发条件")
    private String triggerCon;

    @Schema(description = "一体化平台确认")
    private Boolean platConfirm;

    @Schema(description = "低碳平台确认")
    private Boolean dtConfirm;

    @Schema(description = "设备规则引擎告警类型", example = "1")
    private String deAlarmType;

    @Schema(description = "设备产品id", example = "1512")
    private String deviceProductId;

    @Schema(description = "设备产品名称", example = "张三")
    private String deviceProductName;

    @Schema(description = "规则ID", example = "12987")
    private String ruleId;

}