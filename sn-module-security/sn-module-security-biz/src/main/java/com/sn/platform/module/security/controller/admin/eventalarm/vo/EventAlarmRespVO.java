package com.sn.platform.module.security.controller.admin.eventalarm.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 安全管理告警 Response VO")
@Data
@ExcelIgnoreUnannotated
public class EventAlarmRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "5815")
    @ExcelProperty("id")
    private String id;

    @Schema(description = "告警时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("告警时间")
    private LocalDateTime alarmTime;

    @Schema(description = "告警等级", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("告警等级")
    private Integer alarmLevel;

    @Schema(description = "告警类型（门禁异常故障告警、黑名单人员告警、陌生人告警、未穿戴安全帽告警、未穿戴劳保服告警、人员匹配告警、玩手机告警、打电话告警、在离岗告警、倒地告警、人数异常告警、车辆违停告警、车辆超速告警、声光报警、高温告警、明火告警、烟雾告警）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("告警类型（门禁异常故障告警、黑名单人员告警、陌生人告警、未穿戴安全帽告警、未穿戴劳保服告警、人员匹配告警、玩手机告警、打电话告警、在离岗告警、倒地告警、人数异常告警、车辆违停告警、车辆超速告警、声光报警、高温告警、明火告警、烟雾告警）")
    private Integer alarmType;

    @Schema(description = "事件编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("事件编码")
    private String eventCode;

    @Schema(description = "设备id", example = "31324")
    @ExcelProperty("设备id")
    private String deviceId;

    @Schema(description = "设备code")
    @ExcelProperty("设备code")
    private String deviceCode;

    @Schema(description = "处理状态 0待处理 1已经派单 2已处理", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("处理状态 0待处理 1已经派单 2已处理")
    private Integer status;

    @Schema(description = "是否生成工单 true转换成1，false转换成0", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否生成工单 true转换成1，false转换成0")
    private Integer isOrder;

    @Schema(description = "是否误报 1正常 2误报")
    @ExcelProperty("是否误报 1正常 2误报")
    private Integer isFalse;

    @Schema(description = "处理人", example = "6402")
    @ExcelProperty("处理人")
    private String handlerId;
    
    @Schema(description = "处理人电话")
    @ExcelProperty("处理人电话")
    private String handlerMobile;

    @Schema(description = "处理时间")
    @ExcelProperty("处理时间")
    private LocalDateTime handleTime;

    @Schema(description = "处理结果")
    @ExcelProperty("处理结果")
    private String handleResult;

    @Schema(description = "处理意见")
    @ExcelProperty("处理意见")
    private String handleSuggestion;

    @Schema(description = "告警地点")
    @ExcelProperty("告警地点")
    private String alarmAddress;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "告警描述")
    @ExcelProperty("告警描述")
    private String alarmDesc;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

    @Schema(description = "告警图片URL", example = "https://www.iocoder.cn")
    @ExcelProperty("告警图片URL")
    private String photoUrl;

    @Schema(description = "处理照片文件名   ----暂时废弃")
    @ExcelProperty("处理照片文件名   ----暂时废弃")
    private String handlePhoto;

    @Schema(description = "流程id", example = "22794")
    @ExcelProperty("流程id")
    private String flowId;

    @Schema(description = "工单编号")
    @ExcelProperty("工单编号")
    private String orderCode;

    @Schema(description = "工单类型（order_type）", example = "1")
    @ExcelProperty("工单类型（order_type）")
    private Integer orderType;

    @Schema(description = "工单名称", example = "李四")
    @ExcelProperty("工单名称")
    private String orderName;
    /**
     * 工单处理人
     */
    @Schema(description = "工单处理人")
    @ExcelProperty("工单处理人")
    private String orderHandler;
    /**
     * 工单处理人手机号
     */
    @Schema(description = "工单处理人手机号")
    @ExcelProperty("工单处理人手机号")
    private String orderHandlerMobile;
    /**
     * 工单状态
     */
    @Schema(description = "工单状态")
    @ExcelProperty("工单状态")
    private Integer orderStatus;
    /**
     * 工单附件(json)
     */
    @Schema(description = "工单附件(json)")
    @ExcelProperty("工单附件(json)")
    private String orderAttach;
    /**
     * 工单说明
     */
    @Schema(description = "工单说明")
    @ExcelProperty("工单说明")
    private String orderRemarks;
    
    @Schema(description = "是否解决(1是，0否)")
    @ExcelProperty("是否解决(1是，0否)")
    private Boolean orderIsSolve;
    
    @Schema(description = "处理图片URL", example = "https://www.iocoder.cn")
    @ExcelProperty("处理图片URL")
    private String handleUrl;

    @Schema(description = "设备点位", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("设备点位")
    private String devicePlace;

    @Schema(description = "录像回放地址", example = "https://www.iocoder.cn")
    @ExcelProperty("录像回放地址")
    private String videoBackUrl;

    @Schema(description = "第三方标识")
    @ExcelProperty("第三方标识")
    private String deviceNameEn;

    @Schema(description = "处理方式（0人工处理 1仅做记录）", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("处理方式（0人工处理 1仅做记录）")
    private Integer dealType;

    @Schema(description = "设备名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("设备名称")
    private String deviceName;

    @Schema(description = "设备位置id", requiredMode = Schema.RequiredMode.REQUIRED, example = "32504")
    @ExcelProperty("设备位置id")
    private String devicePlaceId;

    @Schema(description = "告警规则")
    @ExcelProperty("告警规则")
    private String alarmRules;

    @Schema(description = "关联工艺")
    @ExcelProperty("关联工艺")
    private String relatedProcesses;

    @Schema(description = "触发属性")
    @ExcelProperty("触发属性")
    private String triggerAttr;

    @Schema(description = "触发属性名称", example = "张三")
    @ExcelProperty("触发属性名称")
    private String triggerName;

    @Schema(description = "属性单位")
    @ExcelProperty("属性单位")
    private String attrUnit;

    @Schema(description = "告警数值")
    @ExcelProperty("告警数值")
    private String alarmValue;

    @Schema(description = "触发条件")
    @ExcelProperty("触发条件")
    private String triggerCon;

    @Schema(description = "一体化平台确认")
    @ExcelProperty("一体化平台确认")
    private Boolean platConfirm;

    @Schema(description = "低碳平台确认")
    @ExcelProperty("低碳平台确认")
    private Boolean dtConfirm;

    @Schema(description = "设备规则引擎告警类型", example = "1")
    @ExcelProperty("设备规则引擎告警类型")
    private String deAlarmType;

    @Schema(description = "设备产品id", example = "1512")
    @ExcelProperty("设备产品id")
    private String deviceProductId;

    @Schema(description = "设备产品名称", example = "张三")
    @ExcelProperty("设备产品名称")
    private String deviceProductName;

    @Schema(description = "规则ID", example = "12987")
    @ExcelProperty("规则ID")
    private String ruleId;

}