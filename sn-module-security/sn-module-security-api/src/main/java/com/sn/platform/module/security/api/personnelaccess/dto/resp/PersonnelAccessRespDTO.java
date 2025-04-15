package com.sn.platform.module.security.api.personnelaccess.dto.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonnelAccessRespDTO {

    @Schema(description = "人员姓名")
    private String personnelName;

    @Schema(description = "人员类型(0:内部人员;1:访客)")
    private Integer personnelType;

    @Schema(description = "设备名称")
    private String deviceName;

    @Schema(description = "通行时间(时间戳)")
    private Long accessTime;

    @Schema(description = "通行类型")
    private Integer accessType;
}
