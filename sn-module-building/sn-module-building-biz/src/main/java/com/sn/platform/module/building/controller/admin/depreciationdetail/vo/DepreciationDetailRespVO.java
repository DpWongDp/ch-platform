package com.sn.platform.module.building.controller.admin.depreciationdetail.vo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 资产折旧明细记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DepreciationDetailRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25376")
    @ExcelProperty("主键ID")
    @ExcelIgnore
    private String id;

    @Schema(description = "资产处置编号")
    @ExcelProperty("资产处置编号")
    @ExcelIgnore
    private String code;

    @Schema(description = "资产ID", example = "8237")
    @ExcelProperty("资产ID")
    @ExcelIgnore
    private Long accountId;

    @Schema(description = "资产编号")
    @ExcelProperty("资产编号")
    private String accountCode;

    @Schema(description = "资产名称", example = "芋艿")
    @ExcelProperty("资产名称")
    private String accountName;

    @Schema(description = "资产品类ID", example = "20555")
    @ExcelProperty("资产品类ID")
    @ExcelIgnore
    private Long accountCategoryId;

    @Schema(description = "资产品类名称", example = "王五")
    @ExcelProperty("资产品类")
    private String accountCategoryName;

    @Schema(description = "部门ID", example = "25622")
    @ExcelProperty("部门ID")
    @ExcelIgnore
    private String deptId;

    @Schema(description = "部门名称", example = "王五")
    @ExcelProperty("所属部门")
    private String deptName;

    @Schema(description = "折旧类型(0每月折旧，1处置折旧)", example = "1")
    @ExcelProperty("折旧类型(0每月折旧，1处置折旧)")
    private Integer type;

    @Schema(description = "位置ID", example = "1634")
    @ExcelProperty("位置ID")
    @ExcelIgnore
    private Long spaceId;

    @Schema(description = "位置", example = "张三")
    @ExcelProperty("位置")
    @ExcelIgnore
    private String spaceName;

    @Schema(description = "品牌")
    @ExcelProperty("品牌")
    @ExcelIgnore
    private String brand;

    @Schema(description = "规格型号")
    @ExcelProperty("规格型号")
    @ExcelIgnore
    private String specificationModel;

    @Schema(description = "最低残值")
    @ExcelProperty("最低残值")
    private BigDecimal lowerValue;

    @Schema(description = "折旧额")
    @ExcelProperty("折旧额")
    private BigDecimal depreciationValue;

    @Schema(description = "月折旧率")
    @ExcelProperty("月折旧率(%)")
    private BigDecimal rate;

    @Schema(description = "残值")
    @ExcelProperty("残值")
    private BigDecimal residualValue;

    @Schema(description = "已使用时长(月)")
    @ExcelProperty("已使用月份")
    private Integer usageMonth;

    @Schema(description = "折旧时间")
    @ExcelProperty("折旧时间")
    private LocalDateTime depreciationTime;

    @Schema(description = "原总值")
    @ExcelProperty("原值")
    private BigDecimal originalValue;

    @Schema(description = "上次残值")
    @ExcelProperty("上次残值")
    private BigDecimal latestValue;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @ExcelIgnore
    private LocalDateTime createTime;

    @Schema(description = "剩余使用时长(月)")
    @ExcelProperty("剩余使用月份")
    private Integer remainingMonths;

}