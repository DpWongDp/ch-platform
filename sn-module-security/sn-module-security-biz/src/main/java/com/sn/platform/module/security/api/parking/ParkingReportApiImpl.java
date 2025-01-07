package com.sn.platform.module.security.api.parking;

import cn.hutool.core.bean.BeanUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.security.api.parking.dto.resp.ParkingRecordTypeStatisticsRespDTO;
import com.sn.platform.module.security.api.parking.dto.resp.ParkingSpaceRespDTO;
import com.sn.platform.module.security.controller.admin.parkinginfo.vo.resp.ParkingSpaceRespVO;
import com.sn.platform.module.security.service.parkinginfo.ParkingInfoService;
import com.sn.platform.module.security.service.parkingrecord.ParkingRecordReportService;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 停车场报表api实现类
 * @date 2025/1/7
 */
@RestController
@Validated
public class ParkingReportApiImpl implements ParkingReportApi {

    @Resource
    private ParkingInfoService parkingInfoService;

    @Resource
    private ParkingRecordReportService parkingRecordReportService;

    @Override
    @TenantIgnore
    public CommonResult<ParkingSpaceRespDTO> getParkInfo() {
        ParkingSpaceRespVO parkingSpace = parkingInfoService.getParkingSpace();
        ParkingSpaceRespDTO respVO = BeanUtil.toBean(parkingSpace, ParkingSpaceRespDTO.class);
        return success(respVO);
    }

    @Override
    @TenantIgnore
    public CommonResult<ParkingRecordTypeStatisticsRespDTO> countRecordByType() {
        return success(parkingRecordReportService.countRecordByType());
    }
}
