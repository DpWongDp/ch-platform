package com.sn.platform.module.assets.api.driver;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * 优诺零代码平台推送数据model
 * @author zouguowei
 * @date 2023/3/11 17:24
 */
@Data
@AllArgsConstructor
public class ZeroPlatFormPost {
    @Schema(name = "设备编码")
    private String twinID;
    @Schema(name = "设备属性")
    private String metric;
    @Schema(name = "设备属性值")
    private String val;
}
