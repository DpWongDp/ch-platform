package com.sn.platform.module.knowl.controller.admin.others.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 安全知识其他库 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class OthersBaseVO {

    @Schema(description = "附件编号")
    private String attachCode;

    @Schema(description = "附件名称", example = "赵六")
    private String attachName;

    @Schema(description = "状态(knowl_efficacy_state)，0 失效 1生效")
    private Integer state;

    @Schema(description = "附件Url", example = "https://www.iocoder.cn")
    private String fileUrl;

}
