package com.sn.platform.module.security.controller.admin.personnel.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "安全管理 - 人员信息创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PersonnelCreateReqVO extends PersonnelBaseVO {

    @Schema(description = "组Id", example = "12323")
    @NotNull(message = "组Id不能为空")
    private String groupId;

}
