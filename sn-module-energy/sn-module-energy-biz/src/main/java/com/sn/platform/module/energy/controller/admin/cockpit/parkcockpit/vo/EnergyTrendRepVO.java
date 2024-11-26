package com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo;

import com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit.vo.EnergyGroupCountReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;

@Schema(name = "用水用电趋势 全局入参继承类")
@Data
public class EnergyTrendRepVO extends EnergyGroupCountReqVO {

    @Serial
    private static final long serialVersionUID = 4975342967864622824L;

    @Schema(description = "统计指标类型 - 1:使用量 2:使用费用 ")
    private Integer metricType;
}
