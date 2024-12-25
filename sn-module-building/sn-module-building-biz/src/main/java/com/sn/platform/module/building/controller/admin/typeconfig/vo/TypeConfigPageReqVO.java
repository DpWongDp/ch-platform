package com.sn.platform.module.building.controller.admin.typeconfig.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 资产类型信息管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TypeConfigPageReqVO extends PageParam {

    @Schema(description = "类型code")
    private String typeCode;

    @Schema(description = "类型名称", example = "王五")
    private String typeName;

    @Schema(description = "父id", example = "19520")
    private Long parentId;

    @Schema(description = "父名称", example = "李四")
    private String parentName;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "启用状态", example = "1")
    private Integer status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}