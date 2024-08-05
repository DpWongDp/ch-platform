package com.sn.platform.module.security.controller.admin.personnel.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "安全管理 - 人员信息 Excel 导出 Request VO，参数和 PersonnelPageReqVO 是一致的")
@Data
public class PersonnelExportReqVO {

    @Schema(description = "第三方系统/公司名字缩写", example = "赵六")
    private String thirdPartyName;

    @Schema(description = "第三方系统唯一标识", example = "23812")
    private String thirdPartyUniqueId;

    @Schema(description = "姓名", example = "张三")
    private String name;

    @Schema(description = "性别")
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
    private String pictureUrl;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "工位号")
    private String tagNumber;

    @Schema(description = "对侧系统人脸唯一标识")
    private String indexCode;

}
