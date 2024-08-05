package com.sn.platform.module.risk.controller.admin.inspectrecord.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 安全检查记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InspectRecordPageReqVO extends PageParam {

    @Schema(description = "检查计划ID(risk_inspect_plan.id)", example = "15395")
    private Long planId;

    @Schema(description = "检查计划名称", example = "张三")
    private String inspectName;

    @Schema(description = "流程实例的编号", example = "12956")
    private String processInstanceId;

    @Schema(description = "检查类型ID(risk_check_type.id)", example = "8590")
    private Long checkTypeId;

    @Schema(description = "检查类型名称(risk_check_type.name)", example = "王五")
    private String checkTypeName;

    @Schema(description = "发起人ID", example = "8070")
    private Long initiatorId;

    @Schema(description = "发起人姓名", example = "赵六")
    private String initiatorName;

    @Schema(description = "发起人部门ID", example = "20125")
    private Long initiatorDeptId;

    @Schema(description = "发起人部门名称", example = "芋艿")
    private String initiatorDeptName;

    @Schema(description = "组长ID", example = "31017")
    private Long leaderId;

    @Schema(description = "组长姓名", example = "王五")
    private String leaderName;

    @Schema(description = "检查人员ID", example = "31005")
    private String inspectorId;

    @Schema(description = "检查人员姓名", example = "赵六")
    private String inspectorName;

    @Schema(description = "集合地点")
    private String assemblingPlace;
    
    @Schema(description = "检查状态(0未检查,1已检查)")
    private Byte inspectState;

    @Schema(description = "检查结果")
    private String result;

    @Schema(description = "验收负责人ID", example = "29678")
    private Long acceptorId;

    @Schema(description = "验收负责人姓名", example = "王五")
    private String acceptorName;

    @Schema(description = "签发负责人ID", example = "11849")
    private Long assessmentId;

    @Schema(description = "签发负责人姓名", example = "赵六")
    private String assessmentName;

    @Schema(description = "签发人签名图片")
    private String assessmentPic;
    
    @Schema(description = "签发时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime assessmentTime;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "整改结果")
    private String reformResult;

    @Schema(description = "验收结果")
    private String acceptorResult;

    @Schema(description = "复查整改结果")
    private String reviewReformResult;

    @Schema(description = "复查验收负责人ID", example = "6295")
    private Long reviewAcceptorId;

    @Schema(description = "复查验收负责人姓名", example = "赵六")
    private String reviewAcceptorName;

    @Schema(description = "复查验收结果")
    private String reviewAcceptorResult;

    @Schema(description = "检查日期")
    private LocalDateTime[] inspectDate;

    @Schema(description = "流程状态")
    private Integer state;
    
    @Schema(description = "创建人")
    private Long creator;
    
    @Schema(description = "更新人")
    private Long updater;
    
    /**
     * 备注描述
     */
    @Schema(description = "备注描述")
    private String description;
    /**
     * 责任整改期限
     */
    @Schema(description = "责任整改期限")
    private LocalDateTime reformDate;

    @Schema(description = "id")
    private Long id;
    
    /**
     * 是否显示所有，false 为显示所有，true 是根据当前用户权限显示数据，默认为 false 显示所有，其中 null 也是显示所有
     * <p>
     * false为安全检查记录，true为我的检查记录
     */
    @Schema(description = "显示所有(false为安全检查记录，true为我的检查记录)")
    @NotNull(message = "显示所有不能为空")
    private Boolean showAll;
    
    /**
     * 被检部门ID
     */
    @Schema(description = "被检部门ID")
    private Long inspectDeptId;
    /**
     * 被检部门名称
     */
    @Schema(description = "被检部门名称")
    private String inspectDeptName;
}
