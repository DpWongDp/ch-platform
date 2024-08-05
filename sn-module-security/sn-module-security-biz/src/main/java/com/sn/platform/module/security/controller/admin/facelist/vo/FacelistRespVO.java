package com.sn.platform.module.security.controller.admin.facelist.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "安全管理 - 人脸列 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class FacelistRespVO extends FacelistBaseVO {

    @Schema(description = "主键id")
    private String id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "所属人脸分组")
    private String groupName;

    @Schema(description = "抓拍点")
    private String deviceName;

}
