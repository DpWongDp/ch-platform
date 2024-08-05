package com.sn.platform.module.knowl.controller.admin.trainuserbind.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.Map;

@Schema(description = "管理后台 - 培训用户绑定分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TrainUserBindPageReqVO extends PageParam {

    @Schema(description = "培训计划id", example = "23324")
    private Long trainInfoId;

    @Schema(description = "用户id", example = "26640")
    private Long userId;

    @Schema(description = "用户名称", example = "26640")
    private String userName;

    @Schema(description = "完成情况，0未完成 1已完成")
    private Integer finished;

    @Schema(description = "培训内容，json字符串存储")
    private Map<String, Object> trainContent;

    @Schema(description = "培训计划名称")
    private String trainInfoName;

    private Long loginUserId;

    @Schema(description = "id")
    private Long id;
}
