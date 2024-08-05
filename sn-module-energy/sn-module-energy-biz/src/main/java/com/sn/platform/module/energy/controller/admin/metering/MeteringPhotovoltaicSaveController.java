 package com.sn.platform.module.energy.controller.admin.metering;

 import com.sn.platform.framework.common.pojo.CommonResult;
 import com.sn.platform.framework.common.util.page.EnergyPageResult;
 import com.sn.platform.framework.excel.core.util.ExcelUtils;
 import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
 import com.sn.platform.module.energy.controller.admin.metering.vo.MeteringEnergyPageReqVO;
 import com.sn.platform.module.energy.controller.admin.metering.vo.MeteringPowerBenefitStaticHourVO;
 import com.sn.platform.module.energy.controller.admin.metering.vo.MeteringPowerBenefitStaticVO;
 import com.sn.platform.module.energy.controller.admin.metering.vo.MeteringPowerStaticVO;
 import com.sn.platform.module.energy.service.metering.MeteringPhotovoltaicService;
 import io.swagger.v3.oas.annotations.Operation;
 import io.swagger.v3.oas.annotations.tags.Tag;
 import jakarta.servlet.http.HttpServletResponse;
 import jakarta.validation.Valid;
 import org.springframework.beans.BeanUtils;
 import org.springframework.security.access.prepost.PreAuthorize;
 import org.springframework.validation.annotation.Validated;
 import org.springframework.web.bind.annotation.GetMapping;
 import org.springframework.web.bind.annotation.RequestMapping;
 import org.springframework.web.bind.annotation.RestController;

 import jakarta.annotation.Resource;
 import java.io.IOException;
 import java.util.ArrayList;
 import java.util.List;

 import static com.sn.platform.framework.common.pojo.CommonResult.success;
 import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

 @Tag(name = "管理后台 - 光伏系统-发电统计、效益统计")
 @RestController
 @RequestMapping("/energy/metering/photovoltaic/overview/elect")
 @Validated
 public class MeteringPhotovoltaicSaveController {

     @Resource
     private MeteringPhotovoltaicService meteringPhotovoltaicService;

     @GetMapping("/power/generation/statistics")
     @Operation(summary = "发电统计")
     @PreAuthorize("@ss.hasPermission('energy:enegy-power:query')")
     public CommonResult<EnergyPageResult<MeteringPowerStaticVO>> generationStatistics(@Valid MeteringEnergyPageReqVO pageVO) {
         return success(meteringPhotovoltaicService.generationStatistics(pageVO));
     }

     @GetMapping("/power/generation/export-excel")
     @Operation(summary = "发电统计导出 Excel")
     @PreAuthorize("@ss.hasPermission('energy:enegy-power:export')")
     @OperateLog(type = EXPORT)
     public void generationStatisticsExport(MeteringEnergyPageReqVO exportReqVO,
                                      HttpServletResponse response) throws IOException {
         List<MeteringPowerStaticVO> data = meteringPhotovoltaicService.generationStatisticsExport(exportReqVO);
         ExcelUtils.write(response, "发电统计导出.xls", "数据", MeteringPowerStaticVO.class, data);
     }

     @GetMapping("/power/generation/statistics/overview")
     @Operation(summary = "发电统计汇总")
     @PreAuthorize("@ss.hasPermission('energy:enegy-power:query')")
     public CommonResult<MeteringPowerStaticVO> generationStatisticsOverview(@Valid MeteringEnergyPageReqVO pageVO) {
         return success(meteringPhotovoltaicService.generationStatisticsOverview(pageVO));
     }

     @GetMapping("/benefit/statistics")
     @Operation(summary = "效益统计")
     @PreAuthorize("@ss.hasPermission('energy:benefit-statistics:query')")
     public CommonResult<EnergyPageResult<MeteringPowerBenefitStaticVO>> electBenefitStatic(@Valid MeteringEnergyPageReqVO pageVO) {
         return success(meteringPhotovoltaicService.electBenefitStatic(pageVO));
     }


     @GetMapping("/benefit/statistics/overview")
     @Operation(summary = "效益统计汇总")
     @PreAuthorize("@ss.hasPermission('energy:benefit-statistics:query')")
     public CommonResult<MeteringPowerBenefitStaticVO> electBenefitStaticOverview(@Valid MeteringEnergyPageReqVO pageVO) {
         return success(meteringPhotovoltaicService.electBenefitStaticOverview(pageVO));
     }

     @GetMapping("/benefit/statistics/export-excel")
     @Operation(summary = "效益统计导出 Excel")
     @PreAuthorize("@ss.hasPermission('energy:benefit-statistics:export')")
     @OperateLog(type = EXPORT)
     public void electBenefitStaticExport(MeteringEnergyPageReqVO exportReqVO,
                                      HttpServletResponse response) throws IOException {
         List<MeteringPowerBenefitStaticVO> data = meteringPhotovoltaicService.electBenefitStaticExport(exportReqVO);
         if (exportReqVO.getDateType().equals("hour")) {
             ExcelUtils.write(response, "效益统计导出.xls", "数据", MeteringPowerBenefitStaticVO.class, data);
         }else {
             List<MeteringPowerBenefitStaticHourVO> noHour = new ArrayList<>();
             if (data.size() > 0) {
                 data.forEach(da->{
                     MeteringPowerBenefitStaticHourVO te = new MeteringPowerBenefitStaticHourVO();
                     BeanUtils.copyProperties(da, te);
                     noHour.add(te);
                 });
             }
             ExcelUtils.write(response, "效益统计导出.xls", "数据", MeteringPowerBenefitStaticHourVO.class, noHour);

         }
     }

 }
