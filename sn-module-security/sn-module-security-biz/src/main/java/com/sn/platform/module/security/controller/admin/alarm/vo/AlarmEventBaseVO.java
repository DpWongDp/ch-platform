package com.sn.platform.module.security.controller.admin.alarm.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 安全管理告警 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class AlarmEventBaseVO {

    @Schema(description = "告警事件")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime alarmTime;

    @Schema(description = "告警等级", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "告警等级不能为空")
    private Integer alarmLevel;

    @Schema(description = """
            告警类型（1门禁异常故障告警、2黑名单人员告警、3陌生人告警、4未穿戴安全帽告警、5未穿戴劳保服告警、6人员匹配告警、7玩手机告警、
            8打电话告警、9在离岗告警、10倒地告警、11人数异常告警、12车辆违停告警、13车辆超速告警、14声光报警、15高温告警、16明火告警、
            17烟雾告警）
            """,
            requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = """
            告警类型（1门禁异常故障告警、2黑名单人员告警、3陌生人告警、4未穿戴安全帽告警、5未穿戴劳保服告警、6人员匹配告警、7玩手机告警、
            8打电话告警、9在离岗告警、10倒地告警、11人数异常告警、12车辆违停告警、13车辆超速告警、14声光报警、15高温告警、16明火告警、
            17烟雾告警）不能为空
            """)
    private Integer alarmType;

    @Schema(description = "事件编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "事件编码不能为空")
    private String eventCode;

    @Schema(description = "设备id", example = "21361")
    private String deviceId;

    @Schema(description = "设备code")
    private String deviceCode;

    @Schema(description = "处理状态 0待处理 1已经派单 2已处理", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "处理状态 0待处理 1已经派单 2已处理不能为空")
    private Integer status;

    @Schema(description = "是否生成工单 true转换成1，false转换成0", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否生成工单 true转换成1，false转换成0不能为空")
    private Integer isOrder;

    @Schema(description = "是否误报 1正常 2误报")
    private Integer isFalse;

    @Schema(description = "处理人", example = "8388")
    private String handlerId;

    @Schema(description = "处理时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime handleTime;

    @Schema(description = "处理结果")
    private String handleResult;

    @Schema(description = "告警地点")
    private String alarmAddress;

    @Schema(description = "创建人")
    private String createBy;

    @Schema(description = "告警描述")
    private String alarmDesc;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "告警图片URL", example = "https://www.iocoder.cn")
    private String photoUrl;

    @Schema(description = "处理照片文件名   ----暂时废弃")
    private String handlePhoto;

    @Schema(description = "流程id", example = "30634")
    private String flowId;

    @Schema(description = "工单编号")
    private String orderCode;

    @Schema(description = "工单类型", example = "1,出入安全管理 2, 人员安全管理 3, 作业安全管理 4, 运输安全管理 5, 重点设备房安全管理")
    private Integer orderType;

    @Schema(description = "工单名称", example = "芋艿")
    private String orderName;

    @Schema(description = "处理图片URL", example = "https://www.iocoder.cn")
    private String handleUrl;

    @Schema(description = "设备位置")
    @NotNull(message = "设备位置不能为空")
    private String devicePlace;

    @Schema(description = "设备位置Id")
    @NotNull(message = "设备位置Id不能为空")
    private String devicePlaceId;

    @Schema(description = "录像回放地址")
    private String videoBackUrl;

    @Schema(description = "第三方标识")
    private String deviceNameEn;
    /**
     * 处理方式（0人工处理 1仅做记录）
     */
    @Schema(description = "处理方式（0人工处理 1仅做记录）")
    private Integer dealType;

    /**
     * 设备名称
     */
    @Schema(description = "设备名称")
    private String deviceName;

    @Schema(description = "告警规则")
    private String alarmRules;


    @Schema(description = "关联工艺")
    private String relatedProcesses;

    @Schema(description = "触发属性")
    private String triggerAttr;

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

    @Schema(description = "'设备规则引擎告警类型'")
    private String deAlarmType;

    @Schema(description = "设备产品id")
    private String deviceProductId;
    
    @Schema(description = "规则ID")
    private String ruleId;
}
