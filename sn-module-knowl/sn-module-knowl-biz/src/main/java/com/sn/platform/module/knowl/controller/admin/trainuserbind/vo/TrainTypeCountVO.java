package com.sn.platform.module.knowl.controller.admin.trainuserbind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author LLD
 * @date 2023/12/7
 */
@Schema(description = "管理后台 - 培训类型数统计VO")
@Data
public class TrainTypeCountVO {

    @Schema(description = "已培训课程总数")
    private Long total;

    @Schema(description = "培训类型数值列表")
    private List<TrainTypeInfoVO> list;

}
