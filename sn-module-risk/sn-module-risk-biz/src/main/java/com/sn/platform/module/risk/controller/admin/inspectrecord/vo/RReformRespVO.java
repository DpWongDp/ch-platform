package com.sn.platform.module.risk.controller.admin.inspectrecord.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * <h1>整改情况 VO</h1>
 * @author laona
 * @since 2023/12/8
 */
@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
public class RReformRespVO implements Serializable {
    private static final long serialVersionUID = -1964331333767886211L;
    /**
     * 总数
     */
    private Long total;
    /**
     * 带派单
     */
    private Long waitingCount;
    /**
     * 待审核
     */
    private Long judgingCount;
    /**
     * 已整改
     */
    private Long finishedCount;
    
    public static RReformRespVO defaultRReformRespVO() {
        return RReformRespVO.of(0L,0L,0L,0L);
    }
}
