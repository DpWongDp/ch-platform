package com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo;

import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

@Schema(description = "管理后台 - 分项用能配置聚合 Resp VO")
@Data
@ToString(callSuper = true)
public class SubitemDeviceRelationAggsRespVO implements Serializable {
    
    private List<SubitemDeviceReportRespVO> list;
    
    private BigDecimal total;
    
    private String statisticTime;
    
    private List<Dimension> lastYearTrend;
    
    public static SubitemDeviceRelationAggsRespVO of() {
        SubitemDeviceRelationAggsRespVO respVO = new SubitemDeviceRelationAggsRespVO();
        respVO.setList(Collections.emptyList());
        respVO.setStatisticTime(StrUtil.EMPTY);
        respVO.setTotal(BigDecimal.ZERO);
        return respVO;
    }
    
    @Data
    @AllArgsConstructor(staticName = "of")
    @NoArgsConstructor
    public static class Dimension {
        String key;
        BigDecimal val;
    }

}
