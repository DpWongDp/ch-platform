package com.sn.platform.module.assets.controller.admin.space.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 空间信息 Excel VO
 *
 * @author lidongming
 */
@Data
public class SpaceExcelVO {

    @ExcelProperty("主键")
    private String id;

    @ExcelProperty("空间名称")
    private String spaceName;

    @ExcelProperty("空间编码")
    private String spaceCode;

    @ExcelProperty("父id")
    private String parentId;

    @ExcelProperty("空间面积")
    private Integer areaSize;

    @Schema(description = "空间类型")
    private Integer spaceType;

    @ExcelProperty("空间高度")
    private Integer height;

    @ExcelProperty("标题")
    private String title;

    @ExcelProperty("描述")
    private String description;

    @ExcelProperty("图片地址")
    private String photoUrl;

    @ExcelProperty("显示顺序")
    private Integer sort;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
