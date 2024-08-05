package com.sn.platform.module.assets.controller.admin.product.vo.category;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 产品分类信息 Excel VO
 *
 * @author lidongming
 */
@Data
public class ProductCategoryExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("类别编码")
    private String categoryCode;

    @ExcelProperty("类别名称")
    private String categoryName;

    @ExcelProperty("父id")
    private Long parentId;

    @ExcelProperty("排序序号")
    private Long sortIndex;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
