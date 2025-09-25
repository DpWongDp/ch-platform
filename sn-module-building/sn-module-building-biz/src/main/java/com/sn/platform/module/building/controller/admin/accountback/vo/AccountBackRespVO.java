package com.sn.platform.module.building.controller.admin.accountback.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.module.building.controller.admin.account.vo.AccountRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 资产归还 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AccountBackRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "7282")
    @ExcelProperty("主键ID")
    private String id;

    @Schema(description = "归还编码")
    @ExcelProperty("归还编码")
    private String code;

    @Schema(description = "关联借调单ID", example = "5098")
    @ExcelProperty("关联借调单ID")
    private String lendId;

    @Schema(description = "关联借调单号", example = "5098")
    @ExcelProperty("关联借调单号")
    private String lendCode;

    @Schema(description = "资产数量")
    @ExcelProperty("资产数量")
    private Long total;

    @Schema(description = "登记人ID")
    @ExcelProperty("登记人ID")
    private Long registrant;

    @Schema(description = "登记人", example = "张三")
    @ExcelProperty("登记人")
    private String registrantName;

    @Schema(description = "登记时间")
    @ExcelProperty("登记时间")
    private LocalDateTime registrationTime;

    @Schema(description = "接收人ID")
    @ExcelProperty("接收人ID")
    private Long recipient;

    @Schema(description = "接收人", example = "李四")
    @ExcelProperty("接收人")
    private String recipientName;

    @Schema(description = "情况说明")
    @ExcelProperty("情况说明")
    private String remarks;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "资产列表")
    List<AccountRespVO> accountList;
}