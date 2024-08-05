package com.sn.platform.module.energy.controller.admin.metering.vo;

import lombok.Data;

import java.util.List;

/**
 * 能源流向  Resp VO
 *
 * @author 广西文船
 */
@Data
public class MeteringEnergyGenerationRespVO {
    /**
     * 光伏
     */
    private List<MeteringDeviceRespVO> photovoltaicList;
    /**
     * 充电桩
     */
    private List<MeteringDeviceRespVO> chargingStationList;
}
