package com.sn.platform.module.building.controller.admin.accountmaintenance.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 资产维保分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AccountMaintenancePageReqVO extends PageParam {

    @Schema(description = "工单编号")
    private String code;

    @Schema(description = "保修人ID", example = "19677")
    private Long reportId;

    @Schema(description = "报修人", example = "王五")
    private String reportName;

    @Schema(description = "联系电话")
    private String mobile;

    @Schema(description = "状态(0待派单,1处理中,2已处理,3审批通过,4审批驳回)", example = "1")
    private Integer status;

    @Schema(description = "保修描述")
    private String remarks;

    @Schema(description = "资产ID", example = "17939")
    private Long accountId;

    @Schema(description = "资产名称", example = "芋艿")
    private String accountName;

    @Schema(description = "资产编号")
    private String accountCode;

    @Schema(description = "资产位置id", example = "31213")
    private Long accountSpaceId;

    @Schema(description = "资产位置名称", example = "张三")
    private String accountSpaceName;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "规格编号")
    private String specificationModel;

    @Schema(description = "资产所属部门ID ", example = "4603")
    private Long accountDeptId;

    @Schema(description = "资产所属部门", example = "王五")
    private String accountDeptName;

    @Schema(description = "保修图片(最多3张,逗号分隔)")
    private String reqPics;

    @Schema(description = "维修人员ID", example = "6970")
    private Long maintainerId;

    @Schema(description = "维修人员", example = "芋艿")
    private String maintainerName;

    @Schema(description = "维修人员ID", example = "26491")
    private Long maintainerDeptId;

    @Schema(description = "维修人员部分", example = "芋艿")
    private String maintainerDeptName;

    @Schema(description = "维修人员手机")
    private String maintainerMobile;

    @Schema(description = "维修情况描述", example = "你说的对")
    private String resultDescription;

    @Schema(description = "维修图片(最多3张,逗号分隔)")
    private String resultPics;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    /**
     * 审批人ID
     */
    @Schema(description = "审批人ID")
    private Long approver;
    /**
     * 审批人
     */
    @Schema(description = "审批人")
    private String approverName;
    /**
     * 审批结果(0驳回,1通过)
     */
    @Schema(description = "审批结果(0驳回,1通过)")
    private Integer approveResult;
    /**
     * 审批意见(500字)
     */
    @Schema(description = "审批意见(500字)")
    private String approveRemarks;

    @Schema(description = "审批时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] approveTime;

    /**
     * 报修时间
     */
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @Schema(description = "报修时间")
    private LocalDateTime[] reportTime;

    @Schema(description = "资产品类ID", example = "3870")
    private Long accountConfigId;

    @Schema(description = "资产品类名称", example = "王五")
    private String accountConfigName;
}