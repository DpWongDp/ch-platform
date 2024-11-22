package com.sn.platform.module.cockpit.controller.admin.integrative.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 综合驾驶舱(集团侧)-土地空间 Response VO
 * @date 2024/11/22
 */
@Data
@Builder
@Schema(description = "综合驾驶舱(集团侧)-土地空间 Response VO")
public class IntegrativeGroupLandRespVO {

    @Schema(description = "土地分类名称")
    private String landName;

    @Schema(description = "地块数")
    private Integer count;

    @Schema(description = "面积数")
    private BigDecimal area;

}
