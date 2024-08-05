package com.sn.platform.module.risk.controller.admin.inspectsignin.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 检查人员签到 Excel VO
 *
 * @author 广西文船
 */
@Data
public class InspectSignInExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("检查记录ID")
    private Long recordId;

    @ExcelProperty("检查记录名称")
    private String recordName;

    @ExcelProperty("类型(0未报到,1已签到,2请假)")
    private Integer type;

    @ExcelProperty("检查人员ID")
    private String inspectorId;

    @ExcelProperty("检查人员姓名")
    private String inspectorName;

    @ExcelProperty("签发人签名图片")
    private String signInPic;

    @ExcelProperty("创建时间")
    private LocalDateTime signInTime;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
