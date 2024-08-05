package com.sn.platform.module.knowl.controller.admin.trainuserbind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author LLD
 * @date 2023/12/7
 */
@Data
public class TrainTypeInfoVO {

    @Schema(description = "培训类型字典Key")
    private String trainKey;

    @Schema(description = "培训类型名称")
    private String trainName;

    @Schema(description = "培训课程数")
    private Long value;
}
