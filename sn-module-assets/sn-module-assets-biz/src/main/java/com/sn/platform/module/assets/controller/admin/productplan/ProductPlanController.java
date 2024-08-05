package com.sn.platform.module.assets.controller.admin.productplan;

import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.DateStrUtil;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.assets.controller.admin.device.vo.DeviceExportReqVO;
import com.sn.platform.module.assets.controller.admin.productplan.vo.*;
import com.sn.platform.module.assets.convert.productplan.ProductPlanConvert;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.productplan.ProductPlanDO;
import com.sn.platform.module.assets.dal.dataobject.quantitytype.QuantityTypeDO;
import com.sn.platform.module.assets.service.device.DeviceService;
import com.sn.platform.module.assets.service.productplan.ProductPlanService;
import com.sn.platform.module.assets.service.quantitytype.QuantityTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 生产计划")
@RestController
@RequestMapping("/assets/product-plan")
@Validated
public class ProductPlanController {

    @Resource
    private ProductPlanService productPlanService;

    @Resource
    private QuantityTypeService quantityTypeService;

    @Resource
    private DeviceService deviceService;

    @PostMapping("/create")
    @Operation(summary = "创建生产计划")
    @PermitAll
    public CommonResult<Long> createProductPlan(@Valid @RequestBody ProductPlanCreateReqVO createReqVO) {
        return success(productPlanService.createProductPlan(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新生产计划")
    @PermitAll
    public CommonResult<Boolean> updateProductPlan(@Valid @RequestBody ProductPlanUpdateReqVO updateReqVO) {
        productPlanService.updateProductPlan(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除生产计划")
    @Parameter(name = "id", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteProductPlan(@RequestParam("id") Long id) {
        productPlanService.deleteProductPlan(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量生产计划")
    @Parameter(name = "ids", description = "编号", required = true)
    @PermitAll
    public CommonResult<Boolean> deleteBatchProductPlan(@RequestParam("ids") Set<Long> ids) {
        productPlanService.deleteBatchProductPlan(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得生产计划")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<ProductPlanRespVO> getProductPlan(@RequestParam("id") Long id) {
        ProductPlanDO productPlan = productPlanService.getProductPlan(id);
        return success(ProductPlanConvert.INSTANCE.convert(productPlan));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有生产计划")
    @PermitAll
    public CommonResult<List<ProductPlanRespVO>> getAllProductPlan() {
        List<ProductPlanDO> list = productPlanService.getAllProductPlanList(new ProductPlanExportReqVO().setIsMacro(false));
        return success(ProductPlanConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得生产计划列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PermitAll
    public CommonResult<List<ProductPlanRespVO>> getProductPlanList(@RequestParam("ids") Collection<Long> ids) {
        List<ProductPlanDO> list = productPlanService.getProductPlanList(ids);
        return success(ProductPlanConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得生产计划分页")
    @PermitAll
    public CommonResult<PageResult<ProductPlanRespVO>> getProductPlanPage(@Valid ProductPlanPageReqVO pageVO) {
        PageResult<ProductPlanDO> pageResult = productPlanService.getProductPlanPage(pageVO);
        return success(ProductPlanConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出生产计划 Excel")
    @PermitAll
    @OperateLog(type = EXPORT)
    public void exportProductPlanExcel(@Valid ProductPlanExportReqVO exportReqVO,
                                       HttpServletResponse response) throws IOException {
        List<ProductPlanDO> list = productPlanService.getProductPlanList(exportReqVO);
        // 导出 Excel
        List<ProductPlanExcelVO> datas = ProductPlanConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "生产计划.xls", "数据", ProductPlanExcelVO.class, datas);
    }

    @GetMapping("/production-dispatch")
    @Operation(summary = "生产派工")
    @PermitAll
    public CommonResult<ProductPlanCountRespVO> productionDispatch(@RequestParam Integer processType){
        return success(productPlanService.productionDispatch(processType, false));
    }

    @GetMapping("/production-dispatch-six")
    @Operation(summary = "近6月计划统计")
    @PermitAll
    public CommonResult<List<ProductPlanCountRespVO>> productionDispatchSix(@RequestParam Integer processType){
        return success(productPlanService.productionDispatchSix(processType, false));
    }

    @GetMapping("/monitor-list")
    @Operation(summary = "大屏-生产计划列表")
    @PermitAll
    public CommonResult<List<ProductPlanRespVO>> monitorLIst(ProductPlanExportReqVO exportReqVO){
        exportReqVO.setIsMacro(false);
        LocalDateTime[] time = new LocalDateTime[2];
        time[0] = DateUtil.parse(DateStrUtil.beginOfThisWeek()).toLocalDateTime();
        time[1] = DateUtil.parse(DateStrUtil.endOfThisWeek()).toLocalDateTime();
        exportReqVO.setPlanCycleBeginTime(time);
        List<ProductPlanDO> list = productPlanService.getProductPlanList(exportReqVO);
        List<ProductPlanRespVO> result = ProductPlanConvert.INSTANCE.convertList(list);
        if (result.size() > 0) {
            for (ProductPlanRespVO productPlanRespVO : result) {
                String deviceNames = null;
                QuantityTypeDO quantityType = quantityTypeService.getQuantityType(Long.valueOf(productPlanRespVO.getQuantityType()));
                if (quantityType != null) {
                    productPlanRespVO.setQuantityTypeName(quantityType.getVolumeType());
                    productPlanRespVO.setQuantityTypeUnit(quantityType.getVolumeUnit());
                }
                //构造返回关联设备名称
                String[] deviceCodes = productPlanRespVO.getDeviceCodes().split(",");
                if (deviceCodes.length > 0) {
                    for (String deviceCode : deviceCodes) {
                        List<DeviceDO> deviceList = deviceService.getDeviceList(new DeviceExportReqVO().setDeviceCode(deviceCode));
                        if (deviceList.size() > 0) {
                            deviceNames = StringUtils.isNotBlank(deviceNames)?deviceNames.concat(",").concat(deviceList.get(0).getDeviceName()):deviceList.get(0).getDeviceName();
                        }
                    }
                    productPlanRespVO.setDeviceNames(deviceNames);
                }
            }
        }
        return success(result);
    }

}
