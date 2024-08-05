package com.sn.platform.module.knowl.controller.admin.traininfo.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.framework.excel.core.annotations.DictFormat;
import com.sn.platform.framework.excel.core.convert.DictConvert;
import com.sn.platform.module.knowl.enums.DictTypeConstants;
import lombok.Data;

/**
 * 培训计划 Excel VO
 *
 * @author 广西文船
 */
@Data
public class TrainInfoExcelVO {

    @ExcelProperty("培训名称")
    private String name;

    @ExcelProperty(value = "培训类型", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.TRAIN_INFO_TYPE)
    private Integer type;

    @ExcelProperty(value = "培训级别", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.TRAIN_INFO_LEVEL)
    private Integer level;

    @ExcelProperty("培训部门名称")
    private String deptName;

    @ExcelProperty("学习时长")
    private String learnTime;

    @ExcelProperty("培训介绍")
    private String introduce;

    @ExcelProperty(value = "培训形式", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.TRAIN_INFO_FORM)
    private Integer trainForm;

    @ExcelProperty("培训地址")
    private String trainAddr;

    @ExcelProperty("学员名称")
    private String userName;

    @ExcelProperty(value = "完成情况")
    private String finished;
}
