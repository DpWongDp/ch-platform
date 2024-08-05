package com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * 碳数据配置关联 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 * @author lg
 */
@Data
public class CarbonDataConfigurationBaseVO {

    @Schema(description = "适用时间")
    @JSONField(format = "yyyy-MM")
    @JsonFormat(pattern = "yyyy-MM", timezone = "GMT")
    @DateTimeFormat(pattern = "yyyy-MM")
    private Date appliyTime;

    @Schema(description = "能源名称", example = "赵六")
    private String name;

    @Schema(description = "拆标准煤")
    private String standardCoal;

    @Schema(description = "碳排因子（二氧化碳）")
    private String carbonDioxide;

    @Schema(description = "碳排系数")
    private String carbonCoefficient;

    @Schema(description = "启停状态(0关闭,1启动)", example = "1")
    private Integer status;

    @Schema(description = "能源类型(1水表,2电表)", example = "2")
    private Integer type;

}
