package com.sn.platform.module.building.controller.admin.account.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 资产台账管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AccountPageReqVO extends PageParam {

    @Schema(description = "资产编号")
    private String propertyCode;

    @Schema(description = "资产品类", example = "9462")
    private Long propertyTypeId;

    @Schema(description = "资产名称", example = "王五")
    private String propertyName;

    @Schema(description = "是否入库(0:否,1:是)", example = "2")
    private Integer storeStatus;

    @Schema(description = "资产使用状态(0:已登记,1:闲置中,2:在用中,3:维修中,4:已报废,5:已报丢);支持多选,如果有多个状态，则使用逗号隔开",
            example = "1,2")
    private String status;

    @Schema(description = "字典 property_current_process_status", example = "2")
    private Integer executeStatus;

    @Schema(description = "位置id", example = "25761")
    private Long spaceId;

    @Schema(description = "位置", example = "李四")
    private String spaceName;

    @Schema(description = "配置", example = "张三")
    private String configName;

    @Schema(description = "原值")
    private String originalValue;

    @Schema(description = "采购日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] purchaseTime;

    @Schema(description = "保修期(月)")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Integer warrantyTime;

    @Schema(description = "最小残值(保留两位小数)")
    private BigDecimal lowerSalvageValue;

    @Schema(description = "摊销时间(月)")
    private Integer amortizationTime;

    @Schema(description = "资产标签", example = "16461")
    private Long propertyLabelId;

    @Schema(description = "资产照片")
    private String propertyPicture;

    @Schema(description = "选件描述")
    private String remarks;

    @Schema(description = "挂账人", example = "25221")
    private Long userId;

    @Schema(description = "RFID编号", example = "7525")
    private Long rfidId;

    @Schema(description = "摄像头id(多选)")
    private String cameraIds;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "挂账人账号", requiredMode = Schema.RequiredMode.REQUIRED, example = "25221")
    private String userName;

    @Schema(description = "挂账人名字", requiredMode = Schema.RequiredMode.REQUIRED, example = "25221")
    private String nickname;

    @Schema(description = "挂账人所属部门名字", requiredMode = Schema.RequiredMode.REQUIRED, example = "25221")
    private String userDeptName;

    @Schema(description = "挂账人所属部门id", requiredMode = Schema.RequiredMode.REQUIRED, example = "25221")
    private Long userDeptId;

    @Schema(description = "资产分类code集合(如果有多个，用逗号隔开)", example = "9462")
    private String propertyTypeCodeList;

    @Schema(description = "资产品类id列表", example = "9462")
    private List<Long> categoryIdList;

    @Schema(description = "是否绑定摄像头资产", example = "9462")
    private Boolean isBoundCamera;

    @Schema(description = "是否绑定rfid资产", example = "9462")
    private Boolean isBoundRfid;

    @Schema(description = "是否报废", example = "9462")
    private Boolean isScrap;

    @Schema(description = "是否报丢", example = "9462")
    private Boolean isReportLoss;

    @Schema(description = "是否转移", example = "9462")
    private Boolean isTransfer;

    @Schema(description = "是否是盘点待选资产")
    private Boolean isCheck;

    @Schema(description = "资产分类ID")
    private Long typeId;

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

    @Schema(description = "所在仓库名称")
    private String storehouseName;
}