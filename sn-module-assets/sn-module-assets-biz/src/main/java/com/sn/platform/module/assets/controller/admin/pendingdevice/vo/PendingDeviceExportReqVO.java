package com.sn.platform.module.assets.controller.admin.pendingdevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 运行时长待定设备 Excel 导出 Request VO，参数和 PendingDevicePageReqVO 是一致的")
@Data
public class PendingDeviceExportReqVO {

    @Schema(description = "类型,1 60t半龙门桥式起重机 2 100t双梁桥式起重机 3 350t双梁桥式起重机 4 数控切割机 5 三辊卷板机 6 焊接设备 7 滚轮架 8 打砂设备 9 喷涂设备", example = "1")
    private Integer type;

    @Schema(description = "设备code")
    private String deviceCode;

}
