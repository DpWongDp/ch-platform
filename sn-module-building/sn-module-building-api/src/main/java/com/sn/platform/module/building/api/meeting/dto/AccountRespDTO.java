package com.sn.platform.module.building.api.meeting.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class AccountRespDTO {
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "21045")
    private Long id;

    @Schema(description = "资产编号", requiredMode = Schema.RequiredMode.REQUIRED)
    private String propertyCode;

    @Schema(description = "资产品类", requiredMode = Schema.RequiredMode.REQUIRED, example = "9462")
    private Long propertyTypeId;

    @Schema(description = "资产品类", requiredMode = Schema.RequiredMode.REQUIRED, example = "9462")
    private String propertyTypeName;

    @Schema(description = "资产名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    private String propertyName;

    @Schema(description = "是否入库(0:否,1:是)", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    private Integer storeStatus;

    @Schema(description = "资产使用状态(0:已登记,1:闲置中,2:在用中,3:维修中,4:已报废,5:已报丢)", example = "2")
    private Integer status;

    @Schema(description = "字典(property_current_process_status)", example = "2")
    private Integer executeStatus;

    @Schema(description = "位置id", requiredMode = Schema.RequiredMode.REQUIRED, example = "25761")
    private Long spaceId;

    @Schema(description = "位置", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    private String spaceName;

    @Schema(description = "仓库id")
    private Long storehouseId;

    @Schema(description = "仓库名称")
    private String storehouseName;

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

    @Schema(description = "RFID编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "7525")
    private Long rfidId;

    @Schema(description = "摄像头id(多选)", requiredMode = Schema.RequiredMode.REQUIRED)
    private String cameraIds;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

    @Schema(description = "挂账人账号", requiredMode = Schema.RequiredMode.REQUIRED, example = "25221")
    private String userName;

    @Schema(description = "挂账人名字", requiredMode = Schema.RequiredMode.REQUIRED, example = "25221")
    private String nickname;

    @Schema(description = "挂账人所属部门名字", requiredMode = Schema.RequiredMode.REQUIRED, example = "25221")
    private String userDeptName;

    @Schema(description = "挂账人所属部门id", requiredMode = Schema.RequiredMode.REQUIRED, example = "25221")
    private Long userDeptId;

    /**
     * 品类信息
     */
    @Schema(description = "品类信息", requiredMode = Schema.RequiredMode.REQUIRED, example = "25221")
    private RcategoryConfigDTO rcategoryConfigDTO;
}
