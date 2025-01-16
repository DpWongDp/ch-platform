package com.sn.platform.module.rule.controller.admin.scene.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.sn.platform.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 场景信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ScenePageReqVO extends PageParam {

    @Schema(description = "场景名称", example = "张三")
    private String name;

    @Schema(description = "场景类型(device,timer,manul)", example = "2")
    private String type;

    @Schema(description = "场景类型名称", example = "李四")
    private String typeName;

    @Schema(description = "产品ID", example = "30319")
    private String productId;

    @Schema(description = "备注信息")
    private String remarks;

    @Schema(description = "是否启用")
    private Integer enabled;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}