package com.sn.platform.module.rule.controller.admin.sceneaction.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.sn.platform.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 场景执行器分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SceneActionPageReqVO extends PageParam {

    @Schema(description = "场景ID", example = "14153")
    private String sceneId;

    @Schema(description = "触发器ID", example = "27441")
    private String triggerId;

    @Schema(description = "是否并行执行动作")
    private Integer parallel;

    @Schema(description = "执行器(alarm,device,notify)")
    private String executor;

    @Schema(description = "告警([executor]为[alarm]时不能为空)")
    private String alarm;

    @Schema(description = "通知([executor]为[notify]时不能为空)")
    private String notify;

    @Schema(description = "设备([executor]为[device]时不能为空)")
    private String device;

    @Schema(description = "拓展字段")
    private String options;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}