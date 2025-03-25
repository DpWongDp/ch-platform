package com.sn.platform.module.building.controller.admin.account.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 资产台账导出管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AccountExcelRespVO {

    @Schema(description = "资产编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("资产编号")
    private String propertyCode;

    @Schema(description = "资产名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("资产名称")
    private String propertyName;

    @Schema(description = "资产类型名字", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("资产类型名字")
    private String typeName;

    @Schema(description = "位置", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("位置")
    private String spaceName;

    @Schema(description = "仓库名称")
    @ExcelProperty("仓库")
    private String storehouseName;

    @Schema(description = "品牌", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("品牌")
    private String brand;

    @Schema(description = "规格型号", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("规格型号")
    private String specificationModel;

    @Schema(description = "挂账人所属部门名字", requiredMode = Schema.RequiredMode.REQUIRED, example = "25221")
    @ExcelProperty("所属部门")
    private String userDeptName;

    @Schema(description = "挂账人名字", requiredMode = Schema.RequiredMode.REQUIRED, example = "25221")
    @ExcelProperty("挂账人名字")
    private String nickname;

    @Schema(description = "挂账人账号", requiredMode = Schema.RequiredMode.REQUIRED, example = "25221")
    @ExcelProperty("挂账人账号")
    private String userName;

    @Schema(description = "资产状态")
    @ExcelProperty("资产状态")
    private String statusName;
}