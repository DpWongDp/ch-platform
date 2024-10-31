package com.sn.platform.module.security.controller.admin.alarmorder.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 告警工单分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AlarmOrderPageReqVO extends PageParam {

    @Schema(description = "告警记录ID", example = "27682")
    private String alarmRecordId;

    @Schema(description = "工单名称", example = "赵六")
    private String name;

    @Schema(description = "工单编号")
    private String code;

    @Schema(description = "工单内容")
    private String content;

    @Schema(description = "处理人ID", example = "22337")
    private String handlerId;

    @Schema(description = "处理人名称", example = "芋艿")
    private String handlerName;

    @Schema(description = "处理人电话")
    private String handlerMobile;

    @Schema(description = "附件url", example = "https://www.iocoder.cn")
    private String fileUrl;

    @Schema(description = "流程实例ID", example = "12904")
    private String instanceId;

    @Schema(description = "工单状态，详见字典(security_alarm_order_state)")
    private Integer state;

    @Schema(description = "是否解决，0 未解决 1已解决")
    private Integer solve;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}