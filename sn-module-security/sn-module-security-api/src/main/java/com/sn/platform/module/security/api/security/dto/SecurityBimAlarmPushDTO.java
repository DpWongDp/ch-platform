package com.sn.platform.module.security.api.security.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Data
@ToString(callSuper = true)
public class SecurityBimAlarmPushDTO {

    @Schema(description = "孪生体ID/CI Code 两个参数，二选一即可\n")
    private String twinCode;

    @Schema(description = "孪生体ID/CI Code 两个参数，二选一即可\n")
    private String twinID;

    @Schema(description = "告警等级")
    private Integer severity;

    @Schema(description = "告警状态：1表示开启，2表示关闭，11表示已处理\n")
    private Integer status;

    @Schema(description = "指标名称")
    private String sourceAlertKey;

    @Schema(description = "告警信息")
    private String summary;

    @Schema(description = "事件源的唯一标识")
    private String sourceIdentifier;

    @Schema(description = "告警最后一次发生时间，例子：2020-07-29 09:33:06\n")
    private String lastOccurrence;


}
