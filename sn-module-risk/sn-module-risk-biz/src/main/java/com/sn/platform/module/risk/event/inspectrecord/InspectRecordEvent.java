package com.sn.platform.module.risk.event.inspectrecord;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * <h1>安全检查记录事件</h1>
 * @author laona
 * @since 2023/12/13
 */
@Getter
@Setter
public class InspectRecordEvent extends ApplicationEvent {
    public InspectRecordEvent(Object source) {
        super(source);
    }
    
    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28233")
    private Long id;
    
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
    
    @Schema(description = "整改负责人ID", example = "9870")
    private Long reformId;
    
    @Schema(description = "整改负责人姓名", example = "王五")
    private String reformName;
    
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
    
    @Schema(description = "整改结果")
    private String reformResult;
    /**
     * 责任整改期限
     */
    @Schema(description = "责任整改期限")
    private Date reformDate;
    
    @Schema(description = "验收结果")
    private String acceptorResult;
    
    @Schema(description = "复查整改负责人ID", example = "10276")
    private Long reviewReformId;
    
    @Schema(description = "复查整改负责人姓名", example = "张三")
    private String reviewReformName;
    
    @Schema(description = "复查整改结果")
    private String reviewReformResult;
    
    @Schema(description = "复查验收负责人ID", example = "6295")
    private Long reviewAcceptorId;
    
    @Schema(description = "复查验收负责人姓名", example = "赵六")
    private String reviewAcceptorName;
    
    @Schema(description = "复查验收结果")
    private String reviewAcceptorResult;
    
    @Schema(description = "检查日期")
    private Date inspectDate;
    
    @Schema(description = "流程状态(0:审核中;1:无隐患;2:待整改;3:待验收;4:已整改;5:再次待整改;6:复查后待验收;)")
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
    
    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    
    @Schema(description = "是否逾期(0否,1是)")
    private Integer expired;
    
    public static InspectRecordEvent of(Object object) {
        return new InspectRecordEvent(object);
    }
}
