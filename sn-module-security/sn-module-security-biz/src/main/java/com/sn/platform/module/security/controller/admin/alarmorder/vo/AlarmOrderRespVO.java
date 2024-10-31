package com.sn.platform.module.security.controller.admin.alarmorder.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.AlarmRecordRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 告警工单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AlarmOrderRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "22989")
    @ExcelProperty("id")
    private String id;

    @Schema(description = "告警记录ID", example = "27682")
    @ExcelProperty("告警记录ID")
    private String alarmRecordId;

    @Schema(description = "工单名称", example = "赵六")
    @ExcelProperty("工单名称")
    private String name;

    @Schema(description = "工单编号")
    @ExcelProperty("工单编号")
    private String code;

    @Schema(description = "工单内容")
    @ExcelProperty("工单内容")
    private String content;

    @Schema(description = "处理人ID", example = "22337")
    @ExcelProperty("处理人ID")
    private String handlerId;

    @Schema(description = "处理人名称", example = "芋艿")
    @ExcelProperty("处理人名称")
    private String handlerName;

    @Schema(description = "处理人电话")
    @ExcelProperty("处理人电话")
    private String handlerMobile;

    @Schema(description = "附件url", example = "https://www.iocoder.cn")
    @ExcelProperty("附件url")
    private String fileUrl;

    @Schema(description = "流程实例ID", example = "12904")
    @ExcelProperty("流程实例ID")
    private String instanceId;

    @Schema(description = "工单状态，详见字典(security_alarm_order_state)")
    @ExcelProperty("工单状态，详见字典(security_alarm_order_state)")
    private Integer state;

    @Schema(description = "是否解决，0 未解决 1已解决")
    @ExcelProperty("是否解决，0 未解决 1已解决")
    private Integer solve;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "告警记录")
    private AlarmRecordRespVO alarmRecordRespVO;

}