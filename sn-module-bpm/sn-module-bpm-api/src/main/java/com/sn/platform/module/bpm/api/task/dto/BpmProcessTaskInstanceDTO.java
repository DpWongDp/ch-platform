package com.sn.platform.module.bpm.api.task.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "RPC 服务 - 流程实例的 Response DTO")
@Data
@Builder
public class BpmProcessTaskInstanceDTO {

    @Schema(description = "流程实例的编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private String id;

    @Schema(description = "流程名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋道")
    private String name;

    @Schema(description = "处理人", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private String assignee;

    @Schema(description = "流程实例的状态-参见 bpm_process_instance_status", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer status;

    @Schema(description = "流程实例ID" , requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    private String instanceId;

    @Schema(description = "开始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime startTime;

}
