package com.sn.platform.module.security.controller.admin.facegroup.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 人脸组管理 Excel VO
 *
 * @author ZhangHH
 */
@Data
public class FaceGroupExcelVO {

    @ExcelProperty("主键id")
    private String id;

    @ExcelProperty("名称")
    private String name;

    @ExcelProperty("描述")
    private String description;

    @ExcelProperty("对侧返回的人脸唯一标识")
    private String indexCode;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("备注")
    private String remarks;

}
