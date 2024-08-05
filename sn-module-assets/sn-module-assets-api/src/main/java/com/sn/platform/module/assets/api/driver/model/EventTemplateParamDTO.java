package com.sn.platform.module.assets.api.driver.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author ZHH
 * @description 事件
 * @date 2023/11/21 20:47
 */
@Data
public class EventTemplateParamDTO {

    @Schema(name = "事件标识")
    private String eventIdentify;

    @Schema(name = "事件名称")
    private String eventName;

    @Schema(name = "事件级别")
    private String eventLevel;

    @Schema(name = "输出参数")
    private String outputParam;

    @Schema(name = "配置参数")
    private String configParam;

    @Schema(name = "备注")
    private String remark;

    @Schema(name = "是否自有属性(默认0,1是自有可修改删除)")
    private String itsOwn;

    @Schema(name = "输入参数")
    private String inputParam;

}
