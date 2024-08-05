package com.sn.platform.module.knowl.controller.admin.traininfo.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 培训计划分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TrainInfoPageReqVO extends PageParam {

    @Schema(description = "培训名称", example = "张三")
    private String name;

    @Schema(description = "培训类型", example = "1")
    private Integer type;

    @Schema(description = "培训级别")
    private Integer level;

    @Schema(description = "培训部门", example = "11513")
    private Long deptId;

    @Schema(description = "培训开始时间")
    private LocalDateTime startTime;

    @Schema(description = "培训结束时间")
    private LocalDateTime endTime;

    @Schema(description = "学习时长")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String[] learnTime;

    @Schema(description = "培训介绍")
    private String introduce;

    @Schema(description = "培训形式")
    private Integer trainForm;

    @Schema(description = "培训地址")
    private String trainAddr;

    @Schema(description = "是否为内部员工，0否 1是")
    private Integer employee;

    @Schema(description = "是否考核，0 否 1是")
    private Integer examine;

    @Schema(description = "发布状态，0未发布 1已发布")
    private Integer publishState;

    @Schema(description = "培训状态，0未开始 1进行中 2已结束")
    private Integer trainState;

    @Schema(description = "考核计划id", example = "27084")
    private Long examineInfoId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
