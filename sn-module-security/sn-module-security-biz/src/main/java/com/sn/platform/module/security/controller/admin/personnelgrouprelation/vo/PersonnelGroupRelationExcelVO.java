package com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 人员与人脸组关系 Excel VO
 *
 * @author ZhangHH
 */
@Data
public class PersonnelGroupRelationExcelVO {

    @ExcelProperty("人脸组id")
    private String groupId;

    @ExcelProperty("人员id")
    private String personnelId;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
