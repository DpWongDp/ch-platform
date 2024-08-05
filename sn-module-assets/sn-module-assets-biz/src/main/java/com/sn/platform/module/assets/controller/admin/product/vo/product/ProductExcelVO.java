package com.sn.platform.module.assets.controller.admin.product.vo.product;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 产品信息 Excel VO
 *
 * @author lidongming
 */
@Data
public class ProductExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("产品编码")
    private String productCode;

    @ExcelProperty("产品名称")
    private String productName;

    @ExcelProperty("设备类型")
    private String deviceType;

    @ExcelProperty("物模型")
    private String metadata;

    @ExcelProperty("所属品类ID")
    private String classifiedId;

    @ExcelProperty("所属品类名称")
    private String classifiedName;

    @ExcelProperty("图片地址")
    private String photoUrl;

    @ExcelProperty("状态(0:禁用,1:启用)")
    private Boolean state;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
