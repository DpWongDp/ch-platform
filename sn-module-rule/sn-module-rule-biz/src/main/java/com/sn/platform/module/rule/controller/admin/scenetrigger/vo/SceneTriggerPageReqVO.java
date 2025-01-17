package com.sn.platform.module.rule.controller.admin.scenetrigger.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 场景触发器分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SceneTriggerPageReqVO extends PageParam {

    @Schema(description = "场景ID", example = "32206")
    private String sceneId;

    @Schema(description = "类型名称", example = "李四")
    private String name;

    @Schema(description = "设备触发(json,[type]为[device]时不能为空)")
    private String device;

    @Schema(description = "定时器触发(json,[type]为[timer]时不能为空)")
    private String timer;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "类型(device,timer,manual)", example = "1")
    private String type;

    @Schema(description = "产品ID", example = "26540")
    private String productId;

    @Schema(description = "手动触发(json,[type]为[manual时不能为空])")
    private String manual;

    @Schema(description = "防抖配置(n秒内只处理第一次)")
    private Long shakeLimit;

}