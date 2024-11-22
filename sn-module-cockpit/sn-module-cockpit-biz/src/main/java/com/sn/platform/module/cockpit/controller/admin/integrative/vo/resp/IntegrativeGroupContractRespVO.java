package com.sn.platform.module.cockpit.controller.admin.integrative.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 综合驾驶舱-签约指标 Response VO
 * @date 2024/11/21
 */
@Data
@Builder
@Schema(description = "综合驾驶舱(集团侧)-签约指标响应类")
public class IntegrativeGroupContractRespVO {

    /**
     * 已完成数
     */
    private Integer completed;

    /**
     * 未完成数
     */
    private Integer uncompleted;

    /**
     * 总数
     */
    private Integer total;

    /**
     * 趋势数据
     */
    private List<Integer> data;

    public static IntegrativeGroupContractRespVO of(){
        return IntegrativeGroupContractRespVO.builder()
                .completed(0)
                .uncompleted(0)
                .total(0)
                .data(new ArrayList<>()).build();
    }

}
