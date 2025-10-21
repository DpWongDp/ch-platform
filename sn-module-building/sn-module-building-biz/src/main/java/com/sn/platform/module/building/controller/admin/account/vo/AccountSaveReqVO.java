package com.sn.platform.module.building.controller.admin.account.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 资产台账管理新增/修改 Request VO")
@Data
public class AccountSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "21045")
    private Long id;

    @Schema(description = "资产编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "资产编号不能为空")
    private String propertyCode;

    @Schema(description = "资产品类", requiredMode = Schema.RequiredMode.REQUIRED, example = "9462")
    @NotNull(message = "资产品类不能为空")
    private Long propertyTypeId;

    @Schema(description = "资产名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "资产名称不能为空")
    private String propertyName;

    @Schema(description = "是否入库(0:否,1:是)", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    private Integer storeStatus;

    @Schema(description = "仓库ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long storehouseId;

    @Schema(description = "仓库名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "仓库A")
    private String storehouseName;

    @Schema(description = "资产使用状态(0:已登记,1:闲置中,2:在用中,3:维修中,4:已报废,5:已报丢)", example = "2")
    private Integer status;

    @Schema(description = "位置id", requiredMode = Schema.RequiredMode.REQUIRED, example = "25761")
    private Long spaceId;

    @Schema(description = "位置", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    private String spaceName;

    @Schema(description = "配置", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    private String configName;

    @Schema(description = "原值", requiredMode = Schema.RequiredMode.REQUIRED)
    private String originalValue;

    @Schema(description = "采购日期")
    private LocalDateTime purchaseTime;

    @Schema(description = "保修期(月)")
    private Integer warrantyTime;

    @Schema(description = "最小残值(保留两位小数)")
    private BigDecimal lowerSalvageValue;

    @Schema(description = "摊销时间(月)")
    private Integer amortizationTime;

    @Schema(description = "资产标签", requiredMode = Schema.RequiredMode.REQUIRED, example = "16461")
    private Long propertyLabelId;

    @Schema(description = "资产照片", requiredMode = Schema.RequiredMode.REQUIRED)
    private String propertyPicture;

    @Schema(description = "选件描述")
    private String remarks;

    @Schema(description = "挂账人", requiredMode = Schema.RequiredMode.REQUIRED, example = "25221")
    private Long userId;

    @Schema(description = "挂账人账号", requiredMode = Schema.RequiredMode.REQUIRED, example = "25221")
    private String userName;

    @Schema(description = "挂账人名字", requiredMode = Schema.RequiredMode.REQUIRED, example = "25221")
    private String nickname;

    @Schema(description = "挂账人所属部门名字", requiredMode = Schema.RequiredMode.REQUIRED, example = "25221")
    private String userDeptName;

    @Schema(description = "挂账人所属部门id", requiredMode = Schema.RequiredMode.REQUIRED, example = "25221")
    private Long userDeptId;

    @Schema(description = "RFID编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "7525")
    private Long rfidId;

    @Schema(description = "摄像头id(多选)", requiredMode = Schema.RequiredMode.REQUIRED)
    private String cameraIds;

    @Schema(description = "是否是原始资产(0:否;1:是)",requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer originalAccount;

    /**
     * 供应商
     */
    @Schema(description = "供应商")
    private String supplier;

    /**
     * 制造商
     */
    @Schema(description = "制造商")
    private String manufacturer;

    /**
     * 备件号
     */
    @Schema(description = "备件号")
    private String sparePartNumber;

}