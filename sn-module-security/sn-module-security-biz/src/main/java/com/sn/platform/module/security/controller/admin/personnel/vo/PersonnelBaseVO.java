package com.sn.platform.module.security.controller.admin.personnel.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 人员信息 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class PersonnelBaseVO {

    @Schema(description = "第三方系统/公司名字缩写", example = "赵六")
    private String thirdPartyName;

    @Schema(description = "第三方系统唯一标识", example = "23812")
    private String thirdPartyUniqueId;

    @Schema(description = "姓名", example = "张三")
    @NotNull(message = "姓名不能为空")
    private String name;

    @Schema(description = "性别")
    @NotNull(message = "性别不能为空")
    private String gender;

    @Schema(description = "人员类型 1 普通 2 来宾 3 黑名单 4 管理员 5 访客 0 未知", example = "2")
    private String type;

    @Schema(description = "工号")
    private String jobNumber;

    @Schema(description = "联系电话")
    private String phone;

    @Schema(description = "证件类型", example = "2")
    private String certificateType;

    @Schema(description = "证件号码")
    private String certificateNumber;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "部门")
    private String department;

    @Schema(description = "状态", example = "1")
    private String status;

    @Schema(description = "照片URL", example = "https://www.iocoder.cn")
    @NotNull(message = "人脸照片URL不能为空")
    private String pictureUrl;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "工位号")
    private String tagNumber;

    @Schema(description = "对侧系统人脸唯一标识")
    private String indexCode;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "岗位")
    private String post;

}
