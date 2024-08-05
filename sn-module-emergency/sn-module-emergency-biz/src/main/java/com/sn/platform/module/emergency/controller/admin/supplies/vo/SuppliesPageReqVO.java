package com.sn.platform.module.emergency.controller.admin.supplies.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 应急物资分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SuppliesPageReqVO extends PageParam {

    @Schema(description = "物资名字", example = "王五")
    private String materialsName;

    @Schema(description = "物资类型", example = "1")
    private Integer materialsType;

    @Schema(description = "规格类型", example = "2")
    private String specificationsType;

    @Schema(description = "物资数量")
    private Long materialsNum;

    @Schema(description = "存放位置")
    private String location;

    @Schema(description = "部门id", example = "7694")
    private Long departmentId;

    @Schema(description = "主负责人id", example = "13707")
    private Long majorPeopleId;

    @Schema(description = "主负责人电话")
    private String majorPeopleTel;

    @Schema(description = "副负责人id", example = "25134")
    private Long deputyPeopleId;

    @Schema(description = "副负责人电话")
    private String deputyPeopleTel;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}
