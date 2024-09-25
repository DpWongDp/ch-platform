package com.sn.platform.module.assets.controller.admin.device.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author lg
 */
@Schema(description = "管理后台-低碳工厂 - 报修信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RepairDevicePageReqVO extends PageParam {

    @Schema(description = "品类编码")
    private String categoryCode;


    @Schema(description = "查询类型")
    private Integer type;
    @Schema(description = "设备名字")
    private String deviceName;
}
