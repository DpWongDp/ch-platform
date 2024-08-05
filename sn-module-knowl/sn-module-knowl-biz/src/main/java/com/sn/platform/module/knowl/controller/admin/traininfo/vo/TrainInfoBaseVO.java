package com.sn.platform.module.knowl.controller.admin.traininfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 培训计划 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TrainInfoBaseVO {

    @Schema(description = "培训名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotNull(message = "培训名称不能为空")
    private String name;

    @Schema(description = "培训类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "培训类型不能为空")
    private Integer type;

    @Schema(description = "培训级别", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "培训级别不能为空")
    private Integer level;

    @Schema(description = "培训部门", requiredMode = Schema.RequiredMode.REQUIRED, example = "11513")
    @NotNull(message = "培训部门不能为空")
    private Long deptId;

    @Schema(description = "培训名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "培训部门名称不能为空")
    private String deptName;

    @Schema(description = "培训开始时间")
    private LocalDateTime startTime;

    @Schema(description = "培训结束时间")
    private LocalDateTime endTime;

    @Schema(description = "学习时长")
    private String learnTime;

    @Schema(description = "培训内容, 使用json字符串", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "培培训内容不能为空")
    private Map<String, Object> content;

    @Schema(description = "培训介绍")
    private String introduce;

    @Schema(description = "培训形式")
    private Integer trainForm;

    @Schema(description = "培训地址")
    private String trainAddr;

    @Schema(description = "是否为内部员工，0否 1是")
    private Integer employee;

    @Schema(description = "是否考核，0 否 1是")
    @NotNull(message = "是否考核状态不能为空")
    private Integer examine;

    @Schema(description = "发布状态，0未发布 1已发布")
    private Integer publishState;

    @Schema(description = "培训状态，0未开始 1进行中 2已结束")
    private Integer trainState;

    @Schema(description = "考核计划id", example = "27084")
    private Long examineInfoId;

}
