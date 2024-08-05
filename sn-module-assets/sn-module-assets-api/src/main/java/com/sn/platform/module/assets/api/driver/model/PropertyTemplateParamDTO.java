package com.sn.platform.module.assets.api.driver.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author ZHH
 * @description 属性
 * @date 2023/11/21 20:47
 */
@Data
public class PropertyTemplateParamDTO {

    @Schema(name = "属性名称")
    private String propertyName;

    @Schema(name = "属性标识符")
    private String propertyCode;

    @Schema(name = "数据类型")
    private String dataType;

    @Schema(name = "单位")
    private String unit;

    @Schema(name = "默认值")
    private String defaultValue;

    @Schema(name = "备注")
    private String remark;

    @Schema(name = "数据模型参数值")
    private String moduleValue;

    @Schema(name = "数据模型参数描述")
    private String moduleRemark;

    @Schema(name = "是否自有属性(默认0,1是自有可修改删除)")
    private String itsOwn;

    @Schema(name = "枚举类参数")
    private String specs;


}
