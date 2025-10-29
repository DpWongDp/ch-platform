package com.sn.platform.module.security.api.parking;

import cn.hutool.core.bean.BeanUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.security.api.parking.dto.req.CountParkIntervalReqDTO;
import com.sn.platform.module.security.api.parking.dto.req.ParkingRecordPageReqDTO;
import com.sn.platform.module.security.api.parking.dto.resp.*;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoIntervalRespDTO;
import com.sn.platform.module.security.controller.admin.parkinginfo.vo.req.ParkingInfoPageReqVO;
import com.sn.platform.module.security.controller.admin.parkinginfo.vo.resp.ParkingSpaceRespVO;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.req.ParkingRecordPageReqVO;
import com.sn.platform.module.security.dal.dataobject.parkinginfo.ParkingInfoDO;
import com.sn.platform.module.security.dal.dataobject.parkingrecord.ParkingRecordDO;
import com.sn.platform.module.security.service.parkinginfo.ParkingInfoService;
import com.sn.platform.module.security.service.parkingrecord.ParkingRecordReportService;
import com.sn.platform.module.security.service.parkingrecord.ParkingRecordService;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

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

    @Resource
    private ParkingRecordService parkingRecordService;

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

    @Override
    @TenantIgnore
    public CommonResult<List<ComeGoIntervalRespDTO>> countParkInterval(CountParkIntervalReqDTO reqDTO) {
        return success(parkingRecordReportService.countParkInterval(reqDTO));
    }

    @Override
    @TenantIgnore
    public CommonResult<PageResult<ParkingRecordPageRespDTO>> getParkingRecordPage(ParkingRecordPageReqDTO reqDTO) {
        //请求参数准备
        ParkingRecordPageReqVO pageReqVO = new ParkingRecordPageReqVO();
        Optional.ofNullable(reqDTO.getCarNumber()).ifPresent(pageReqVO::setCarNumber);
        Optional.ofNullable(reqDTO.getCarType()).ifPresent(pageReqVO::setCarType);
        Optional.ofNullable(reqDTO.getChannelNumber()).ifPresent(pageReqVO::setChannelNumber);
        Optional.ofNullable(reqDTO.getPageNo()).ifPresent(pageReqVO::setPageNo);
        Optional.ofNullable(reqDTO.getPageSize()).ifPresent(pageReqVO::setPageSize);
        PageResult<ParkingRecordDO> parkingRecordPage = parkingRecordService.getParkingRecordPage(pageReqVO);
        return success(BeanUtils.toBean(parkingRecordPage, ParkingRecordPageRespDTO.class));
    }

    @Override
    @TenantIgnore
    public CommonResult<List<ParkingInfoListRespDTO>> getParkingInfoList() {
        ParkingInfoPageReqVO reqVO = new ParkingInfoPageReqVO();
        List<ParkingInfoDO> resultList = parkingInfoService.getAllCarportStateList(reqVO);
        return success(BeanUtils.toBean(resultList, ParkingInfoListRespDTO.class));
    }

    @Override
    @TenantIgnore
    public CommonResult<VehicleCountRespDTO> vehicleCount() {
        VehicleCountRespDTO vehicleCountsAndComparisons = parkingRecordReportService.getVehicleCountsAndComparisons();
        return success(vehicleCountsAndComparisons);
    }
}
