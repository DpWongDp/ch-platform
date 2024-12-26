package com.sn.platform.module.assets.controller.admin.device;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.controller.admin.device.vo.DeviceStatusStatisticsRespVO;
import com.sn.platform.module.assets.controller.admin.device.vo.HomeDeviceCountBySpaceRespVO;
import com.sn.platform.module.assets.controller.admin.device.vo.HomeDeviceStatusCountRespVO;
import com.sn.platform.module.assets.service.device.DeviceReportService;
import com.sn.platform.module.assets.service.device.dto.DeviceStatisticsResultDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 设备报表控制类
 * @date 2024/10/31
 */
@Tag(name = "驾驶舱-设备报表")
@RestController
@RequestMapping("/assets/device/report")
@Validated
public class DeviceReportController {


    @Resource
    private DeviceReportService deviceReportService;

    @GetMapping("/count")
    @Operation(summary = "根据租户统计各产品分类下设备在线数和总数")
    public CommonResult<DeviceStatusStatisticsRespVO> countStatusTotal(Long tenantId){
        List<DeviceStatisticsResultDTO> statisticsList = deviceReportService.getStatusTotal(tenantId);
        DeviceStatusStatisticsRespVO result = DeviceStatusStatisticsRespVO.builder()
                .tenantId(tenantId)
                .statistics(statisticsList).build();
        return success(result);
    }

    @GetMapping("/home/count")
    @Operation(summary = "首页(驾驶舱)-统计设备状态数")
    public CommonResult<HomeDeviceStatusCountRespVO> countStatusTotalHome(){
        return success(deviceReportService.countStatusTotalHome());
    }

    @GetMapping("/home/count/space")
    @Operation(summary = "首页(驾驶舱)-根据区域分类统计设备数")
    public CommonResult<HomeDeviceCountBySpaceRespVO> countBySpace(){
        return success(deviceReportService.countBySpace());
    }

}
