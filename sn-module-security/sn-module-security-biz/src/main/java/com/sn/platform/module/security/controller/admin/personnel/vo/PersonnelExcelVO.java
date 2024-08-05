package com.sn.platform.module.security.controller.admin.personnel.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 人员信息 Excel VO
 *
 * @author ZhangHH
 */
@Data
public class PersonnelExcelVO {

    @ExcelProperty("主键ID")
    private String id;

    @ExcelProperty("第三方系统/公司名字缩写")
    private String thirdPartyName;

    @ExcelProperty("第三方系统唯一标识")
    private String thirdPartyUniqueId;

    @ExcelProperty("姓名")
    private String name;

    @ExcelProperty("性别")
    private String gender;

    @ExcelProperty("人员类型 1 普通 2 来宾 3 黑名单 4 管理员 5 访客 0 未知")
    private String type;

    @ExcelProperty("工号")
    private String jobNumber;

    @ExcelProperty("联系电话")
    private String phone;

    @ExcelProperty("证件类型")
    private String certificateType;

    @ExcelProperty("证件号码")
    private String certificateNumber;

    @ExcelProperty("邮箱")
    private String email;

    @ExcelProperty("部门")
    private String department;

    @ExcelProperty("状态")
    private String status;

    @ExcelProperty("照片URL")
    private String pictureUrl;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("备注")
    private String remarks;

    @ExcelProperty("工位号")
    private String tagNumber;

    @ExcelProperty("对侧系统人脸唯一标识")
    private String indexCode;

}
