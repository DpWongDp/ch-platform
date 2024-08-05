package com.sn.platform.module.security.controller.admin.weatherstation;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.security.controller.admin.weatherstation.vo.*;
import com.sn.platform.module.security.convert.weatherstation.WeatherStationConvert;
import com.sn.platform.module.security.dal.dataobject.weatherstation.WeatherStationDO;
import com.sn.platform.module.security.service.weatherstation.WeatherStationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 气象站属性记录")
@RestController
@RequestMapping("/security/weather-station")
@Validated
public class WeatherStationController {

    @Resource
    private WeatherStationService weatherStationService;

    @PostMapping("/create")
    @Operation(summary = "创建气象站属性记录")
    @PreAuthorize("@ss.hasPermission('security:weather-station:create')")
    public CommonResult<Long> createWeatherStation(@Valid @RequestBody WeatherStationCreateReqVO createReqVO) {
        return success(weatherStationService.createWeatherStation(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新气象站属性记录")
    @PreAuthorize("@ss.hasPermission('security:weather-station:update')")
    public CommonResult<Boolean> updateWeatherStation(@Valid @RequestBody WeatherStationUpdateReqVO updateReqVO) {
        weatherStationService.updateWeatherStation(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除气象站属性记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:weather-station:delete')")
    public CommonResult<Boolean> deleteWeatherStation(@RequestParam("id") Long id) {
        weatherStationService.deleteWeatherStation(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量气象站属性记录")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:weather-station:delete')")
    public CommonResult<Boolean> deleteBatchWeatherStation(@RequestParam("ids") Set<Long> ids) {
        weatherStationService.deleteBatchWeatherStation(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得气象站属性记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('security:weather-station:query')")
    public CommonResult<WeatherStationRespVO> getWeatherStation(@RequestParam("id") Long id) {
        WeatherStationDO weatherStation = weatherStationService.getWeatherStation(id);
        return success(WeatherStationConvert.INSTANCE.convert(weatherStation));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有气象站属性记录")
    @PreAuthorize("@ss.hasPermission('security:weather-station:query')")
    public CommonResult<List<WeatherStationRespVO>> getAllWeatherStation() {
        List<WeatherStationDO> list = weatherStationService.getAllWeatherStationList();
        return success(WeatherStationConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得气象站属性记录列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('security:weather-station:query')")
    public CommonResult<List<WeatherStationRespVO>> getWeatherStationList(@RequestParam("ids") Collection<Long> ids) {
        List<WeatherStationDO> list = weatherStationService.getWeatherStationList(ids);
        return success(WeatherStationConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得气象站属性记录分页")
    @PreAuthorize("@ss.hasPermission('security:weather-station:query')")
    public CommonResult<PageResult<WeatherStationRespVO>> getWeatherStationPage(@Valid WeatherStationPageReqVO pageVO) {
        PageResult<WeatherStationDO> pageResult = weatherStationService.getWeatherStationPage(pageVO);
        return success(WeatherStationConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出气象站属性记录 Excel")
    @PreAuthorize("@ss.hasPermission('security:weather-station:export')")
    @OperateLog(type = EXPORT)
    public void exportWeatherStationExcel(@Valid WeatherStationExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<WeatherStationDO> list = weatherStationService.getWeatherStationList(exportReqVO);
        // 导出 Excel
        List<WeatherStationExcelVO> datas = WeatherStationConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "气象站属性记录.xls", "数据", WeatherStationExcelVO.class, datas);
    }

}
