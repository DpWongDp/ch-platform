package com.sn.platform.module.security.controller.admin.facelist.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * @Author ZhangHH
 * @date 2023/1/6 14:07
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FaceGroupDeployPage extends PageParam {

    private static final long serialVersionUID = 4661035365105022195L;

    /**
     * 布控名称
     */
    @Schema(description = "布控名称")
    private String name;

    /**
     * 识别计划模式：黑名单/白名单
     */
    @Schema(description = "识别计划模式：黑名单/白名单   布控 黑名单组   人机 白名单")
    private Integer groupType;

    /**
     * 人脸组id
     */
    @Schema(description = "人脸组id")
    private String groupId;

    /**
     * 人脸组id
     */
    @Schema(description = "人脸组名称")
    private String groupName;


}
