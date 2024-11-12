package com.sn.platform.module.security.controller.admin.personnelaccess.vo.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.framework.excel.core.annotations.DictFormat;
import com.sn.platform.framework.excel.core.convert.DictConvert;
import com.sn.platform.module.security.enums.DictTypeConstants;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 人员通行记录excel导出对象
 * @date 2024/11/11
 */
@Data
@Builder
@Schema(description = "人员通行记录excel导出对象")
public class PersonnelAccessExcelVO {

    @Schema(description = "人员姓名")
    @ExcelProperty("人员姓名")
    private String personnelName;

    @Schema(description = "人员类型(0:内部人员;1:访客)")
    @ExcelProperty(value = "人员类型",converter = DictConvert.class)
    @DictFormat(DictTypeConstants.PERSONNEL_ACCESS_PERSONNEL_TYPE)
    private Integer personnelType;

    @Schema(description = "所属部门")
    @ExcelProperty("所属部门")
    private String organizationName;

    @Schema(description = "门禁点名称")
    @ExcelProperty("门禁点名称")
    private String deviceName;

    @Schema(description = "通行时间(时间戳)")
    @ExcelProperty("通行时间")
    private String accessTime;

    @Schema(description = "通行位置")
    @ExcelProperty("通行位置")
    private String accessLocation;

    @Schema(description = "抓拍照片")
    @ExcelProperty("抓拍照片")
    private String pictureUrl;

    @Schema(description = "进出类型(0:出;1:进)")
    @ExcelProperty(value = "进出类型", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.PERSONNEL_ACCESS_ACCESS_TYPE)
    private Integer accessType;

}
