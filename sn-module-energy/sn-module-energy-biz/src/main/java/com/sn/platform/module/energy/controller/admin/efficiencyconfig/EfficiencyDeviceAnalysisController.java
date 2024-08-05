package com.sn.platform.module.energy.controller.admin.efficiencyconfig;

import com.alibaba.cloud.commons.lang.StringUtils;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.efficiencyconfig.vo.EfficiencyConfigPageReqVO;
import com.sn.platform.module.energy.controller.admin.efficiencyconfig.vo.EfficiencyDeviceAnalysisExcelVO;
import com.sn.platform.module.energy.controller.admin.efficiencyconfig.vo.EfficiencyDeviceAnalysisRespVO;
import com.sn.platform.module.energy.controller.admin.efficiencyconfig.vo.EfficiencyEnergyDeviceExcelVO;
import com.sn.platform.module.energy.convert.efficiencyconfig.EfficiencyConfigConvert;
import com.sn.platform.module.energy.enums.DataTypeConstants;
import com.sn.platform.module.energy.service.efficiencyconfig.EfficiencyConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 设备能耗管理")
@RestController
@RequestMapping("/energy/efficiency-device")
@Validated
public class EfficiencyDeviceAnalysisController {

    @Resource
    private EfficiencyConfigService efficiencyConfigService;

    @GetMapping("/page")
    @Operation(summary = "获得设备能耗分页")
    @PreAuthorize("@ss.hasPermission('energy:efficiency-config:query')")
    public CommonResult<PageResult<EfficiencyDeviceAnalysisRespVO>> getEfficiencyAnalysisPage(@Valid EfficiencyConfigPageReqVO pageVO) {
        PageResult<EfficiencyDeviceAnalysisRespVO> pageResult = efficiencyConfigService.getEfficiencyDeviceAnalysisPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出设备能耗管理 Excel")
    @PreAuthorize("@ss.hasPermission('energy:efficiency-config:export')")
    @OperateLog(type = EXPORT)
    public void exportEfficiencyConfigExcel(@Valid EfficiencyConfigPageReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<EfficiencyDeviceAnalysisRespVO> list = efficiencyConfigService.getEfficiencyDeviceAnalysisList(exportReqVO);
        // 导出 Excel
        if (StringUtils.isNotEmpty(exportReqVO.getSwitchType())){
            if(DataTypeConstants.ENERGY_CONSUMPTION_TYPE.equals(exportReqVO.getSwitchType())) {
                List<EfficiencyDeviceAnalysisExcelVO> datas = EfficiencyConfigConvert.INSTANCE.convertDeviceList02(list);
                ExcelUtils.write(response, "设备能耗.xls", "数据", EfficiencyDeviceAnalysisExcelVO.class, datas);
            }else{
                List<EfficiencyEnergyDeviceExcelVO> datas = EfficiencyConfigConvert.INSTANCE.convertDeviceList01(list);
                ExcelUtils.write(response, "设备能效.xls", "数据", EfficiencyEnergyDeviceExcelVO.class, datas);
            }
        }
    }

}
