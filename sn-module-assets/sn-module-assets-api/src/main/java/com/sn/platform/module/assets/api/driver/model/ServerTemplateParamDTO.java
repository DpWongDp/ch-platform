package com.sn.platform.module.assets.api.driver.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author ZHH
 * @description 服务
 * @date 2023/11/21 20:47
 */
@Data
public class ServerTemplateParamDTO {

    @Schema(name = "服务名称")
    private String serviceName;

    @Schema(name = "服务编码")
    private String serviceCode;

    @Schema(name = "是否异步")
    private String isAsync;

    @Schema(name = "输入参数")
    private String inputParam;

    @Schema(name = "输出参数")
    private String outputParam;

    @Schema(name = "备注")
    private String remark;

    @Schema(name = "数据描述")
    private String dataDescribe;

    @Schema(name = "是否自有属性(默认0,1是自有可修改删除)")
    private String itsOwn;
}
