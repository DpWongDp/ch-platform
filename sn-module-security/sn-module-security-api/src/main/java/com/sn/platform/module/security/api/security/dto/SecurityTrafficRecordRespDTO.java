package com.sn.platform.module.security.api.security.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString(callSuper = true)
public class SecurityTrafficRecordRespDTO {

    @Schema(description = "结果")
    private List<SecurityTrafficRecordDataRespDTO> data;

}
