package com.sn.platform.module.linkage.controller.admin.scene.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.sn.platform.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 场景联动分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ScenePageReqVO extends PageParam {

    @Schema(description = "告警名称", example = "赵六")
    private String name;

    @Schema(description = "触发器类型", example = "1")
    private String triggerType;

    @Schema(description = "触发器")
    private String trigger;

    @Schema(description = "触发条件")
    private String terms;

    @Schema(description = "是否并行执行动作")
    private Integer parallel;

    @Schema(description = "执行动作")
    private String actions;

    @Schema(description = "动作分支")
    private String branches;

    @Schema(description = "状态")
    private String state;

    @Schema(description = "扩展配置")
    private String options;

    @Schema(description = "说明")
    private String remarks;

    @Schema(description = "启动时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] startTime;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}