package com.sn.platform.module.energy.controller.admin.productdevicerelation;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.energy.controller.admin.productdevicerelation.vo.ProductDeviceBannerRespVO;
import com.sn.platform.module.energy.controller.admin.productdevicerelation.vo.ProductDeviceReportDataExcelVO;
import com.sn.platform.module.energy.controller.admin.productdevicerelation.vo.ProductDeviceReportReqVO;
import com.sn.platform.module.energy.controller.admin.productdevicerelation.vo.ProductDeviceReportRespVO;
import com.sn.platform.module.energy.service.productdevicerelation.ProductDeviceRelationReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * <h1>设备用能报表相关</h1>
 * @author laona
 * @since 2024-05-21
 */
@Tag(name = "管理后台 - 设备用能报表相关")
@RestController
@RequestMapping("/energy/product-device/report")
@Validated
public class ProductDeviceReportController {
    
    @Resource
    private ProductDeviceRelationReportService reportService;

    @PostMapping("/banner")
    @Operation(summary = "固定统计 Banner")
    public CommonResult<ProductDeviceBannerRespVO> getBanner(@RequestBody ProductDeviceReportReqVO reportReqVO) {
        return success(reportService.getFixedBanner(reportReqVO));
    }

    @PostMapping("/list")
    @Operation(summary = "获取数据列表")
    public CommonResult<ProductDeviceReportRespVO> getDataList(
            @RequestBody ProductDeviceReportReqVO reportReqVO) {
        return success(reportService.getDataList(reportReqVO));
    }
    
    @GetMapping("/export-excel")
    @Operation(summary = "导出数据 Excel")
    public void exportDeviceModelHisExcel(@Valid ProductDeviceReportReqVO reportReqVO,
                                          HttpServletResponse response) throws IOException {
        ProductDeviceReportRespVO datas = reportService.getDataList(reportReqVO);
        List<ProductDeviceReportDataExcelVO> exportDataList = new ArrayList<>();
        if (ObjectUtil.isNotEmpty(datas) && CollectionUtil.isNotEmpty(datas.getList())){
            //若没有数据，则导出只有表头的excel
            exportDataList = datas.getList().stream()
                    .map(d -> BeanUtil.copyProperties(d, ProductDeviceReportDataExcelVO.class))
                    .collect(Collectors.toList());
        }
        // 导出 Excel
        ExcelUtils.write(response, "设备用能数据.xls", "数据", ProductDeviceReportDataExcelVO.class, exportDataList);
    }
}
