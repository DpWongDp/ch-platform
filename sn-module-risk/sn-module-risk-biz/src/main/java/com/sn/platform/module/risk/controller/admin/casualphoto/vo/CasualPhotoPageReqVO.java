package com.sn.platform.module.risk.controller.admin.casualphoto.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 随手拍分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CasualPhotoPageReqVO extends PageParam {

    @Schema(description = "隐患问题描述", example = "芋艿")
    private String name;

    @Schema(description = "流程实例的编号", example = "2807")
    private String processInstanceId;

    @Schema(description = "隐患类型ID(vulnerability_type.id)", example = "23706")
    private Long vulnerabilityTypeId;

    @Schema(description = "隐患类型名称", example = "李四")
    private String vulnerabilityTypeName;

    @Schema(description = "隐患级别(0一般隐患 1严重隐患)")
    private String vulnerabilityLevel;

    @Schema(description = "隐患时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] occurTime;

    @Schema(description = "发生区域")
    private String occurLocation;

    @Schema(description = "关联设备IDS(逗号分割)")
    private String deviceIds;

    @Schema(description = "关联设备名称(逗号分割)")
    private String deviceNames;

    @Schema(description = "隐患审核人ID", example = "10445")
    private Long judgeId;

    @Schema(description = "隐患审核人姓名", example = "王五")
    private String judgeName;

    @Schema(description = "抄送人IDS")
    private String copierForIds;

    @Schema(description = "抄送人姓名", example = "张三")
    private String copierForName;

    @Schema(description = "备注")
    private String description;

    @Schema(description = "附件")
    private String attach;

    @Schema(description = "整改部门ID", example = "17340")
    private Long deptId;

    @Schema(description = "整改部门名称", example = "李四")
    private String deptName;

    @Schema(description = "限制整改日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] limitTime;

    @Schema(description = "实际整改日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] actualTime;

    @Schema(description = "随后拍状态(0审核中,1无隐患,2待整改,3待验收,4验收不合格,5已整改)")
    private Integer state;

    /**
     * 整改人ID
     */
    @Schema(description = "整改人ID")
    private Long reformId;
    /**
     * 整改人姓名
     */
    @Schema(description = "整改人ID")
    private String reformName;
    /**
     * 整改结果(图片URL)
     */
    @Schema(description = "整改结果(图片URL)")
    private String reformResult;
    /**
     * 整改意见
     */
    @Schema(description = "整改意见")
    private String reformRemark;
    /**
     * 验收人ID
     */
    @Schema(description = "验收人ID")
    private Long reviewId;
    /**
     * 验收人姓名
     */
    @Schema(description = "验收人姓名")
    private String reviewName;
    /**
     * 验收结果(图片URL)
     */
    @Schema(description = "验收结果(图片URL)")
    private String reviewResult;
    /**
     * 验收意见
     */
    @Schema(description = "验收意见")
    private String reviewRemark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    
    @Schema(description = "整改时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] reformTime;
    
    @Schema(description = "验收时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] reviewTime;

    @Schema(description = "id")
    private Long id;
    
    @Schema(description = "创建人")
    private Long creator;
    /**
     * 是否逾期(0否,1是)
     */
    @Schema(description = "是否逾期(0否,1是)")
    private Integer expired;
}
