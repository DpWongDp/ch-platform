package com.sn.platform.module.risk.controller.admin.report.vo;

import com.sn.platform.module.risk.controller.admin.assesstask.vo.AssessTaskReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 风险评估报告创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ReportCreateReqVO extends ReportBaseVO {

    @Schema(description = "风险评估信息")
    @NotNull(message = "风险评估信息不能为空")
    private List<AssessTaskReqVO> assessTaskList;
}
