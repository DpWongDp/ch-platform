package com.sn.platform.module.assets.controller.admin.productplan.vo;

import com.sn.platform.module.assets.controller.admin.device.vo.DeviceBaseVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProcessTypeRespVO extends DeviceBaseVO {


    @Schema(description = "名称")
    private String name;

    @Schema(description = "值")
    private Integer value;

}
