package com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 根据区域编码统计前台放行与预约来访的人数 Response VO
 * @date 2025/1/6
 */
@Data
@Builder
public class CountByPassTypeRespVO {

    @Schema(description = "预约来访人数")
    private Long apply;

    @Schema(description = "前台放行人数")
    private Long release;

    public static CountByPassTypeRespVO of(){
        return CountByPassTypeRespVO.builder()
                .apply(0L)
                .release(0L).build();
    }

}
