package com.sn.platform.module.system.controller.admin.auth.flyrise.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author LLD
 * @date 2024/9/23
 **/
@Data
public class FlyRiseEntEntityVO implements Serializable {

    @Serial
    private static final long serialVersionUID = -8587545841560799609L;

    @Schema(description = "id")
    private String id;

    @Schema(description = "名称")
    private String name;

    @Schema(description = "运营企业集团id")
    private String opEntGroupId;

    @Schema(description = "园区Id")
    private String parkId;

    @Schema(description = "园区名称")
    private String parkName;

    @Schema(description = "类型")
    private String type;
}
