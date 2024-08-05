package com.sn.platform.module.rules.controller.admin.technique.vo;

import com.sn.platform.module.rules.controller.admin.techniquedevice.vo.TechniqueDeviceCreateReqVO;
import com.sn.platform.module.rules.controller.admin.techniquevolume.vo.TechniqueVolumeCreateReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 生产工艺创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TechniqueCreateReqVO extends TechniqueBaseVO {
    
    /**
     * 设备集合：一对多 一条计划多个设备
     */
    List<TechniqueDeviceCreateReqVO> deviceList;
    
    /**
     * 物量集合：一对多 一条计划多个物量
     */
    List<TechniqueVolumeCreateReqVO> volumeList;
}
