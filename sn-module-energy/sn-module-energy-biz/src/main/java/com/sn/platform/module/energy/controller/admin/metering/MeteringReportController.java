package com.sn.platform.module.energy.controller.admin.metering;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.devicelevel.vo.DeviceLevelPageReqVO;
import com.sn.platform.module.energy.controller.admin.devicelevel.vo.DeviceLevelRespVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.DeviceReportHistoryReqVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.MeteringDeviceRegionReqVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.MeteringDeviceRegionRespVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.MeteringDeviceReqVO;
import com.sn.platform.module.energy.service.metering.MeteringService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

import static com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;

@Tag(name = "管理后台 - 能耗报表")
@RestController
@RequestMapping("/energy/metering-report")
@Validated
@Slf4j
public class MeteringReportController {
    @Resource
    private MeteringService meteringService;
    
    @PostMapping("/metering-device-report")
    @Operation(summary = "实时抄表")
    public CommonResult<PageResult<DeviceLevelRespVO>> meteringDeviceReport(@RequestBody DeviceLevelPageReqVO reqVO) {
        try {
            return CommonResult.success(meteringService.meteringDeviceReportFromRedis(reqVO));
        } catch (Exception e) {
            log.error("实时抄表统计异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(), e.getMessage());
        }
    }
    
    @GetMapping("/metering-device-exportExcel")
    @Operation(summary = "实时抄表-导出功能")
    public void meteringDeviceExport(@Valid DeviceLevelPageReqVO reqVO, HttpServletResponse response) throws IOException {
        try {
            meteringService.meteringDeviceExport(reqVO, response);
        } catch (Exception e) {
            log.error("实时抄表-导出功能异常", e);
        }
    }
    
    @PostMapping("/metering-device-report-history")
    @Operation(summary = "历史抄表")
    public CommonResult<List<DeviceLevelRespVO>> meteringDeviceReportHistory(@RequestBody DeviceReportHistoryReqVO reqVO) {
        try {
            return CommonResult.success(meteringService.meteringDeviceReportHistory(reqVO));
        } catch (Exception e) {
            log.error("统计历史抄表异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(), e.getMessage());
        }
    }

    /**
     * 历史抄表
     * 与上面历史抄表接口meteringDeviceReportHistory()的区别是用量统计的不同
     * @param reqVO
     * @return
     */
    @PostMapping("/metering-device-usage-report-history")
    @Operation(summary = "历史抄表")
    public CommonResult<List<DeviceLevelRespVO>> meteringDeviceUsageReportHistory(@RequestBody DeviceReportHistoryReqVO reqVO) {
        try {
            return CommonResult.success(meteringService.meteringDeviceUsageReportHistory(reqVO));
        } catch (Exception e) {
            log.error("统计历史抄表异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(), e.getMessage());
        }
    }

    @GetMapping("/metering-device-history-exportExcel")
    @Operation(summary = "历史抄表-导出功能")
    public void meteringHistoryExportExcel(@Valid DeviceReportHistoryReqVO reqVO, HttpServletResponse response) throws IOException {
        try {
            meteringService.meteringHistoryExportExcel(reqVO, response);
        } catch (Exception e) {
            log.error("历史抄表-导出功能异常", e);
        }
    }

    /**
     * 历史抄表-导出功能
     * 与上面历史抄表-导出功能接口meteringHistoryExportExcel()的区别是用量统计的不同
     * @param reqVO
     * @param response
     * @throws IOException
     */
    @GetMapping("/metering-device-history-usage-exportExcel")
    @Operation(summary = "历史抄表-导出功能")
    public void meteringHistoryUsageExportExcel(@Valid DeviceReportHistoryReqVO reqVO, HttpServletResponse response) throws IOException {
        try {
            meteringService.meteringHistoryUsageExportExcel(reqVO, response);
        } catch (Exception e) {
            log.error("历史抄表-导出功能异常", e);
        }
    }

    @PostMapping("/metering-device-importExcel")
    @Operation(summary = "历史抄表-导入功能")
    public CommonResult<Boolean> meteringHistoryImport(@RequestPart("file") MultipartFile file) throws Exception{
        meteringService.meteringHistoryImport(file);
        return CommonResult.success(true);
    }


    @GetMapping("/metering-device-importExcel-template")
    @Operation(summary = "历史抄表导入模板")
    public void downloadTemplate(HttpServletResponse response) throws IOException {
        meteringService.downloadTemplate(response);
    }
    
    @PostMapping("/metering-device-region")
    @Operation(summary = "区域用能")
    public CommonResult<MeteringDeviceRegionRespVO> meteringDeviceRegion(@RequestBody MeteringDeviceRegionReqVO reqVO) {
        try {
            MeteringDeviceRegionRespVO result = meteringService.meteringDeviceRegion(reqVO);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("统计区域用能异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(), e.getMessage());
        }
    }
    
    @GetMapping("/metering-device-region-exportExcel")
    @Operation(summary = "区域用能-导出功能")
    public void meteringDeviceRegionExportExcel(@Valid MeteringDeviceRegionReqVO reqVO, HttpServletResponse response) throws IOException {
        try {
            meteringService.meteringDeviceRegionExportExcel(reqVO, response);
        } catch (Exception e) {
            log.error("统计区域用能异常", e);
        }
    }
    
    @PostMapping("/metering-device-keynote")
    @Operation(summary = "重点设备用能")
    public CommonResult<MeteringDeviceRegionRespVO> meteringDeviceKeynote(@RequestBody MeteringDeviceReqVO reqVO) {
        try {
            MeteringDeviceRegionRespVO result = meteringService.meteringDeviceKeynote(reqVO);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("统计重点设备用能异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(), e.getMessage());
        }
    }
    
    @GetMapping("/metering-device-keynote-exportExcel")
    @Operation(summary = "重点设备用能-导出功能")
    public void meteringDeviceKeynoteExportExcel(@Valid MeteringDeviceReqVO reqVO, HttpServletResponse response) throws IOException {
        try {
            meteringService.meteringDeviceKeynoteExportExcel(reqVO, response);
        } catch (Exception e) {
            log.error("统计重点设备用能异常", e);
        }
    }
    
    @PostMapping("/metering-device-technology")
    @Operation(summary = "重点工艺用能")
    public CommonResult<MeteringDeviceRegionRespVO> meteringDeviceTechnology(@RequestBody MeteringDeviceReqVO reqVO) {
        try {
            MeteringDeviceRegionRespVO result = meteringService.meteringDeviceTechnology(reqVO);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("重点工艺用能异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(), e.getMessage());
        }
    }
    
    @GetMapping("/metering-device-technology-exportExcel")
    public void meteringDeviceTechnologyExportExcel(@Valid MeteringDeviceReqVO reqVO, HttpServletResponse response) throws IOException {
        try {
            meteringService.meteringDeviceTechnologyExportExcel(reqVO, response);
            
        } catch (Exception e) {
            log.error("统计重点设备用能异常", e);
        }
    }
}
