package com.sn.platform.module.building.controller.admin.account.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.module.building.dal.dataobject.rcategoryconfig.RcategoryConfigDO;
import com.sn.platform.module.building.dal.dataobject.rfidconfig.RfidConfigDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 资产台账管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AccountRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "21045")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "资产编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("资产编号")
    private String propertyCode;

    @Schema(description = "资产品类", requiredMode = Schema.RequiredMode.REQUIRED, example = "9462")
    @ExcelProperty("资产品类")
    private Long propertyTypeId;

    @Schema(description = "资产品类", requiredMode = Schema.RequiredMode.REQUIRED, example = "9462")
    @ExcelProperty("资产品类")
    private String propertyTypeName;

    @Schema(description = "资产名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("资产名称")
    private String propertyName;

    @Schema(description = "是否入库(0:否,1:是)", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("是否入库(0:否,1:是)")
    private Integer storeStatus;

    @Schema(description = "资产使用状态(0:已登记,1:闲置中,2:在用中,3:维修中,4:已报废,5:已报丢)", example = "2")
    @ExcelProperty("资产使用状态(0:已登记,1:闲置中,2:在用中,3:维修中,4:已报废,5:已报丢)")
    private Integer status;

    @Schema(description = "字典(property_current_process_status)", example = "2")
    @ExcelProperty("字典(property_current_process_status)")
    private Integer executeStatus;

    @Schema(description = "位置id", requiredMode = Schema.RequiredMode.REQUIRED, example = "25761")
    @ExcelProperty("位置id")
    private Long spaceId;

    @Schema(description = "位置", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("位置")
    private String spaceName;

    @Schema(description = "仓库id")
    @ExcelProperty("仓库id")
    private Long storehouseId;

    @Schema(description = "仓库名称")
    @ExcelProperty("仓库名称")
    private String storehouseName;

    @Schema(description = "配置", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("配置")
    private String configName;

    @Schema(description = "原值", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("原值")
    private String originalValue;

    @Schema(description = "采购日期")
    @ExcelProperty("采购日期")
    private LocalDateTime purchaseTime;

    @Schema(description = "保修期(月)")
    @ExcelProperty("保修期(月)")
    private Integer warrantyTime;

    @Schema(description = "最小残值(保留两位小数)")
    @ExcelProperty("最小残值")
    private BigDecimal lowerSalvageValue;

    @Schema(description = "摊销时间(月)")
    @ExcelProperty("摊销时间(月)")
    private Integer amortizationTime;

    @Schema(description = "资产标签", requiredMode = Schema.RequiredMode.REQUIRED, example = "16461")
    @ExcelProperty("资产标签")
    private Long propertyLabelId;

    @Schema(description = "资产照片", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("资产照片")
    private String propertyPicture;

    @Schema(description = "选件描述")
    @ExcelProperty("选件描述")
    private String remarks;

    @Schema(description = "挂账人", requiredMode = Schema.RequiredMode.REQUIRED, example = "25221")
    @ExcelProperty("挂账人")
    private Long userId;

    @Schema(description = "RFID编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "7525")
    @ExcelProperty("RFID编号")
    private Long rfidId;

    @Schema(description = "摄像头id(多选)", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("摄像头id(多选)")
    private String cameraIds;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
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
    private RcategoryConfigDO rcategoryConfigDO;
    /**
     * RFID编号信息
     */
    @Schema(description = "RFID编号信息", requiredMode = Schema.RequiredMode.REQUIRED, example = "25221")
    private RfidConfigDO rfidConfigDO;
    /**
     * 摄像头信息
     */
    @Schema(description = "摄像头信息", requiredMode = Schema.RequiredMode.REQUIRED, example = "25221")
    private List<RfidConfigDO> assetsList;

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

    /**
     * 新的位置id
     */
    @Schema(description = "新的位置id")
    private String newSpaceId;
    /**
     * 新的位置
     */
    @Schema(description = "新的位置")
    private String newSpaceName;
}