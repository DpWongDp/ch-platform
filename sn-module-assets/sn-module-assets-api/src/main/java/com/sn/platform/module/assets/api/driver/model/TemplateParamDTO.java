package com.sn.platform.module.assets.api.driver.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author ZHH
 * @description 属性
 * @date 2023/11/21 20:47
 */
@Data
public class TemplateParamDTO {

    @Schema(name = "服务")
    private List<ServerTemplateParamDTO> service;

    @Schema(name = "事件")
    private List<EventTemplateParamDTO> event;

    @Schema(name = "属性")
    private List<PropertyTemplateParamDTO> property;
}
