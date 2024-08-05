package com.sn.platform.module.assets.controller.admin.device;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.device.vo.*;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmPointRunCountRespVO;
import com.sn.platform.module.assets.controller.admin.productplan.vo.ProcessTypeRespVO;
import com.sn.platform.module.assets.controller.admin.space.vo.SpacePageReqVO;
import com.sn.platform.module.assets.controller.admin.space.vo.SpaceRespVO;
import com.sn.platform.module.assets.service.device.DeviceService;
import com.sn.platform.module.assets.service.productplan.ProductPlanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import java.util.List;

import static com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 -低碳工厂-环境监测")
@RestController
@RequestMapping("/assets/device/carbon")
@Validated
@Slf4j
public class DeviceLowCarbonController {

    @Resource
    private DeviceService deviceService;

    @Resource
    private ProductPlanService productPlanService;

    @GetMapping("/point-room-alarm-statistics")
    @Operation(summary = "低碳工厂-环境监测-重点设备房-运行概览")
    @PermitAll
    public CommonResult<EventAlarmPointRunCountRespVO> pointRoomEventAlarmStatistics(DeviceRunOverviewVO vo) {
        try {
            EventAlarmPointRunCountRespVO result = deviceService.pointRoomDeviceRunStatistics(vo);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("低碳工厂-环境监测-重点设备房-运行概览统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }

    @GetMapping("/point-room-page")
    @Operation(summary = "低碳工厂-环境监测-重点设备房分页")
    @PermitAll
    public CommonResult<PageResult<DevicePointRoomRespVO>> pointRoomPage(@Valid  SpacePageReqVO devicePointRoomReqVO) {
        try {
            PageResult<DevicePointRoomRespVO> result = deviceService.pointRoomPage(devicePointRoomReqVO);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("低碳工厂-环境监测-重点设备房-运行概览统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }

    @GetMapping("/point-room-list")
    @Operation(summary = "低碳工厂-环境监测-重点设备房列表")
    @PermitAll
    public CommonResult<List<SpaceRespVO>> pointRoomList(@Valid String spaceCode) {
        try {
            List<SpaceRespVO> result = deviceService.pointRoomList(spaceCode);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("低碳工厂-环境监测-重点设备房-运行概览统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }

    @GetMapping("/page")
    @Operation(summary = "低碳工厂-生产工艺-获得设备信息分页")
    @PermitAll
    public CommonResult<PageResult<DeviceCarbonRespVO>> getDevicePage(@Valid DevicePageReqVO pageVO) {
        PageResult<DeviceCarbonRespVO> pageResult = deviceService.getDevicePageOnRate(pageVO);
        return success(pageResult);
    }

    @GetMapping("/get-list")
    @Operation(summary = "低碳工厂-生产工艺-获取设备列表")
    @PermitAll
    public CommonResult<List<DeviceCarbonRespVO>> getDeviceList(@Valid DeviceExportReqVO exportReqVO) {
        List<DeviceCarbonRespVO> list = deviceService.getDeviceListOnRate(exportReqVO);
        return success(list);
    }

    @GetMapping("/get-process-type")
    @Operation(summary = "低碳工厂-获取生产工艺")
    @PermitAll
    public CommonResult<List<ProcessTypeRespVO>> getProcessList() {
        List<ProcessTypeRespVO> list = productPlanService.getProcessTypeList();
        return success(list);
    }

}
