 package com.sn.platform.module.energy.controller.admin.metering;

 import com.sn.platform.framework.common.pojo.CommonResult;
 import com.sn.platform.module.energy.controller.admin.metering.vo.*;
 import com.sn.platform.module.energy.service.metering.MeteringPhotovoltaicService;
 import io.swagger.v3.oas.annotations.Operation;
 import io.swagger.v3.oas.annotations.Parameter;
 import io.swagger.v3.oas.annotations.tags.Tag;
 import org.springframework.validation.annotation.Validated;
 import org.springframework.web.bind.annotation.GetMapping;
 import org.springframework.web.bind.annotation.RequestMapping;
 import org.springframework.web.bind.annotation.RequestParam;
 import org.springframework.web.bind.annotation.RestController;

 import jakarta.annotation.Resource;

 import static com.sn.platform.framework.common.pojo.CommonResult.success;

 @Tag(name = "管理后台 - 光伏系统-运行概览")
 @RestController
 @RequestMapping("/energy/metering/photovoltaic/overview")
 @Validated
 public class MeteringPhotovoltaicController {

     @Resource
     private MeteringPhotovoltaicService meteringPhotovoltaicService;

     @GetMapping("/basic/information")
     @Operation(summary = "基础信息")
     public CommonResult<MeteringBaseInformationVO> basicInformation() {
         return success(meteringPhotovoltaicService.basicInformation());
     }

     @GetMapping("/elect/static")
     @Operation(summary = "发电量统计")
     public CommonResult<MeteringElectStaticVO> electStatic() {
         return success(meteringPhotovoltaicService.electStatic());
     }

     @GetMapping("/elect/generate/trend")
     @Operation(summary = "发电趋势")
     @Parameter(name = "dateType", description = "month/year", required = true, example = "month")
     public CommonResult<MeteringCommonProportionDataRespVO> electGenerateTrend(@RequestParam("dateType") String dateType) {
         return success(meteringPhotovoltaicService.electGenerateTrend(dateType));
     }

     @GetMapping("/inverter/status")
     @Operation(summary = "逆变器状态")
     @Parameter(name = "productCode", description = "逆变器产品模版code", required = true, example = "nbq")
     public CommonResult<MeteringInverterStatusVO> inverterStatus(@RequestParam("productCode") String productCode) {
         return success(meteringPhotovoltaicService.inverterStatus(productCode));
     }

     @GetMapping("/equivalent/elect/hour")
     @Operation(summary = "等效发电时长")
     @Parameter(name = "dateType", description = "month/year", required = true, example = "month")
     public CommonResult<MeteringCommonProportionDataRespVO> equivalentElectHour(@RequestParam("dateType") String dateType) {
         return success(meteringPhotovoltaicService.equivalentElectHour(dateType));
     }

     @GetMapping("/weather/inform")
     @Operation(summary = "气象信息")
     public CommonResult<MeteringWeatherStatusVO> weatherInform() {
         return success(meteringPhotovoltaicService.weatherInform());
     }


     @GetMapping("/power/generation/revenue")
     @Operation(summary = "发电收益")
     @Parameter(name = "dateType", description = "month/year", required = true, example = "month")
     public CommonResult<MeteringCommonProportionDataRespVO> powerGenerationRevenue(@RequestParam("dateType") String dateType) {
         return success(meteringPhotovoltaicService.powerGenerationRevenue(dateType));
     }
 }
