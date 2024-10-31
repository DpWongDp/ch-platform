package com.sn.platform.module.security.controller.admin.alarmorder.vo;

import com.sn.platform.module.bpm.api.task.dto.BpmTaskHandleReqDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author LLD
 * @date 2024/10/16
 */
@Schema(description = "管理后台 - 告警工单处理 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AlarmOrderHandleReqVO extends BpmTaskHandleReqDTO {

    @Schema(description = "附件url", example = "https://www.iocoder.cn")
    private String fileUrl;

    @Schema(description = "是否解决，0 未解决 1已解决")
    private Integer solve;

}
