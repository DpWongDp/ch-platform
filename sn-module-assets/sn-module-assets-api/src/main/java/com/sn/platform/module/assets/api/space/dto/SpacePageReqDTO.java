package com.sn.platform.module.assets.api.space.dto;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
/**
 * @author lingui
 */
@Schema(description = "管理后台 - 空间信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SpacePageReqDTO  extends PageParam {
    @Schema(description = "父id", example = "0")
    private Long parentId;
    @Schema(description = "设备名字")
    private String spaceName;
}
