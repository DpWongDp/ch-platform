package com.sn.platform.module.security.controller.admin.personnelaccess.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 人员通行记录变化趋势Response VO
 * @date 2024/11/8
 */
@Data
@Builder
@Schema(description = "人员通行记录变化趋势响应对象")
public class PersonnelAccessTrendRespVO {

    @Schema(description = "时间节点")
    private String time;

    @Schema(description = "进园数")
    private Integer enter;

    @Schema(description = "出园数")
    private Integer exit;

    @Schema(description = "进出园总数")
    private Integer parkTotal;

    @Schema(description = "人员通行记录总数")
    private Integer total;

    public static PersonnelAccessTrendRespVO of(String time){
        return PersonnelAccessTrendRespVO.builder()
                .time(time)
                .enter(0)
                .exit(0)
                .parkTotal(0)
                .total(0).build();
    }

}
