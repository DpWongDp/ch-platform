package com.sn.platform.module.assets.controller.admin.space.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * @author lidongming
 */
@Schema(description = "管理后台 - 空间信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SpacePageReqVO extends PageParam {

    @Schema(description = "空间名称", example = "大厅")
    private String spaceName;

    @Schema(description = "空间编码")
    private String spaceCode;

    @Schema(description = "父id", example = "0")
    private String parentId;

    @Schema(description = "空间面积")
    private Integer areaSize;

    @Schema(description = "空间类型")
    private Integer spaceType;

    @Schema(description = "空间高度")
    private Integer height;

    @Schema(description = "标题")
    private String title;
    @Schema(description = "状态")
    private String status;

    @Schema(description = "描述", example = "空间的作用等")
    private String description;

    @Schema(description = "图片地址", example = "https://www.github.com")
    private String photoUrl;

    @Schema(description = "显示顺序")
    private Integer sort;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
