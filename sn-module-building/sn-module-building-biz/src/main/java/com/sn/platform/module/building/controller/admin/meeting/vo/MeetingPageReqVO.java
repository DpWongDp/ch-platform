package com.sn.platform.module.building.controller.admin.meeting.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 会议室信息管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MeetingPageReqVO extends PageParam {

    @Schema(description = "会议室名称", example = "芋艿")
    private String name;

    @Schema(description = "会议室类型", example = "1")
    private String type;

    @Schema(description = "会议室地点绑定", example = "26097")
    private String locationId;

    @Schema(description = "可容纳人数")
    private Integer capacity;

    @Schema(description = "管理部门")
    private String adminDept;

    @Schema(description = "启用状态", example = "2")
    private Integer status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "备注")
    private String remarks;

}