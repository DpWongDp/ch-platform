package com.sn.platform.module.assets.controller.admin.pendingdevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 运行时长待定设备 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class PendingDeviceBaseVO {

    @Schema(description = "类型,1 60t半龙门桥式起重机 2 100t双梁桥式起重机 3 350t双梁桥式起重机 4 数控切割机 5 三辊卷板机 6 焊接设备 7 滚轮架 8 打砂设备 9 喷涂设备", example = "1")
    private Integer type;

    @Schema(description = "设备code")
    private String deviceCode;

}
