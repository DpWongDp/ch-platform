package com.sn.platform.module.cockpit.api.cockpit;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;
import java.util.Map;

@Data
@ToString(callSuper = true)
public class CockpitBimParamPushDTO {

    @Schema(description = "推送孪生体数据的详细信息\n")
    private List<Map<String, Object>> cilist;

    @Schema(description = "孪生体分类名称\n")
    private String className;

    @Schema(description = "是否更新分类定义，当推送数据的属性未在分类中时，true则自动创建该属性，false则不更新分类定义")
    private Boolean updateClassDef;

    @Schema(description = "保存成功后是否返回孪生体ID，true则返回保存成功的孪生体ID，false则返回成功或失败数量的报告\n")
    private Boolean returnSucessPks;


}
