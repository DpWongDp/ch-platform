package com.sn.platform.module.risk.api.casualphoto.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <h1>随手拍 Resp DTO</h1>
 * @author laona
 * @since 2023/10/27
 */
@Schema(description = "RPC 服务 - 今日随手拍 Response DTO")
@Data
public class CasualPhotoCntRespDTO implements Serializable {
    private static final long serialVersionUID = -7415272724830174583L;
    
    /**
     * 总数
     */
    @Schema(description = "总数")
    private Integer total;
    /**
     * 处理中
     */
    @Schema(description = "处理中")
    private Integer handing;
    /**
     * 处理中数量日环比(4位小数)
     * 环比增长率 =（本期数－上期数）／上期数 ×100%
     */
    @Schema(description = "日环比")
    private BigDecimal dayRingRate;
    /**
     * 完成率(2位小数)
     */
    @Schema(description = "完成率")
    private BigDecimal finishedRate;
    
    /**
     * 默认返回对象
     */
    public static CasualPhotoCntRespDTO defaultCasualPhotoRespDTO() {
        CasualPhotoCntRespDTO respDTO = new CasualPhotoCntRespDTO();
        respDTO.setHanding(0);
        respDTO.setTotal(0);
        respDTO.setDayRingRate(BigDecimal.ZERO);
        respDTO.setFinishedRate(BigDecimal.ZERO);
        return respDTO;
    }
}
