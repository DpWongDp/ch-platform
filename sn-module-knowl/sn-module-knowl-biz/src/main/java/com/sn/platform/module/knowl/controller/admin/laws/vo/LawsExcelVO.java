package com.sn.platform.module.knowl.controller.admin.laws.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.framework.excel.core.annotations.DictFormat;
import com.sn.platform.framework.excel.core.convert.DictConvert;
import com.sn.platform.module.knowl.enums.DictTypeConstants;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 安全知识法规库 Excel VO
 *
 * @author 广西文船
 */
@Data
public class LawsExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty(value = "状态", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.KNOWL_EFFICACY_STATE)
    private Integer state;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("附件编号")
    private String attachCode;

    @ExcelProperty("附件名称")
    private String attachName;

    @ExcelProperty("发布时间")
    private LocalDateTime issuedTime;

    @ExcelProperty("生效时间")
    private LocalDateTime effectiveTime;

    @ExcelProperty("发布单位")
    private String issuedUnit;

    @ExcelProperty(value = "效力级别", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.KNOWL_POTENCY_LEVEL)
    private Integer potencyLevel;

    @ExcelProperty("附件Url")
    private String fileUrl;

}
