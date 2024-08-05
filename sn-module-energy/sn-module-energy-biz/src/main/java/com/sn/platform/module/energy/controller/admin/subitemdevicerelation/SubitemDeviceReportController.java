package com.sn.platform.module.energy.controller.admin.subitemdevicerelation;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo.SubitemDeviceBannerRespVO;
import com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo.SubitemDeviceRelationAggsRespVO;
import com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo.SubitemDeviceReportDataExcelVO;
import com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo.SubitemDeviceReportReqVO;
import com.sn.platform.module.energy.service.subitemdevicerelation.SubitemDeviceReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * <h1>分项用能报表</h1>
 * @author laona
 * @since 2024-05-31
 */
@Tag(name = "管理后台 - 分项用能报表")
@RestController
@RequestMapping("/energy/subitem-device/report")
@Validated
public class SubitemDeviceReportController {
    
    @Resource
    private SubitemDeviceReportService reportService;
    
    @PostMapping("/banner")
    @Operation(summary = "固定统计 Banner")
    public CommonResult<SubitemDeviceBannerRespVO> fixedBanner(@RequestBody SubitemDeviceReportReqVO reportReqVO) {
        return success(reportService.getFixedBanner(reportReqVO));
    }
    
    @PostMapping("/list")
    @Operation(summary = "获取数据列表")
    public CommonResult<SubitemDeviceRelationAggsRespVO> getDataList(
            @RequestBody SubitemDeviceReportReqVO reportReqVO) {
        return success(reportService.getDataList(reportReqVO));
    }
    
    @GetMapping("/export-excel")
    @Operation(summary = "导出数据 Excel")
    public void exportDeviceModelHisExcel(@Valid SubitemDeviceReportReqVO reportReqVO,
                                          HttpServletResponse response) throws IOException {
        SubitemDeviceRelationAggsRespVO respVO = reportService.getDataList(reportReqVO);
        if (ObjectUtil.isNull(respVO) || CollectionUtil.isEmpty(respVO.getList())) {
            return;
        }
        List<SubitemDeviceReportDataExcelVO> exportDataList = respVO.getList()
                .stream()
                .map(d -> BeanUtil.copyProperties(d, SubitemDeviceReportDataExcelVO.class))
                .collect(Collectors.toList());
        // 导出 Excel
        ExcelUtils.write(response, "分项用能数据.xls", "数据", SubitemDeviceReportDataExcelVO.class, exportDataList);
    }
}
