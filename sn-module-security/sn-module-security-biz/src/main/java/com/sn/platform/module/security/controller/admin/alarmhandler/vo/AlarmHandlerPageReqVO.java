package com.sn.platform.module.security.controller.admin.alarmhandler.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 告警处理人分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AlarmHandlerPageReqVO extends PageParam {

    @Schema(description = "人员Id", example = "26757")
    private String userId;

    @Schema(description = "昵称", example = "王五")
    private String nickname;

    @Schema(description = "部门ID", example = "2108")
    private Long deptId;

    @Schema(description = "部门名称", example = "王五")
    private String deptName;

    @Schema(description = "手机号码")
    private String mobile;

    @Schema(description = "备注(200字)")
    private String remarks;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}