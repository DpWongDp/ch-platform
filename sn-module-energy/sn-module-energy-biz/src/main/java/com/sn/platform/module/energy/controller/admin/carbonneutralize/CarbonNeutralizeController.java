package com.sn.platform.module.energy.controller.admin.carbonneutralize;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.carbonletout.vo.*;
import com.sn.platform.module.energy.controller.admin.carbonneutralize.vo.*;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo.CarbonReduceQuantityCountVO;
import com.sn.platform.module.energy.convert.carbonneutralize.CarbonNeutralizeConvert;
import com.sn.platform.module.energy.dal.dataobject.carbonneutralize.CarbonNeutralizeDO;
import com.sn.platform.module.energy.service.carbonneutralize.CarbonNeutralizeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 碳中和")
@RestController
@RequestMapping("/energy/carbon-neutralize")
@Validated
public class CarbonNeutralizeController {

    @Resource
    private CarbonNeutralizeService carbonNeutralizeService;

    @PostMapping("/create")
    @Operation(summary = "创建碳中和")
    public CommonResult<Long> createCarbonNeutralize(@Valid @RequestBody CarbonNeutralizeCreateReqVO createReqVO) {
        return success(carbonNeutralizeService.createCarbonNeutralize(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新碳中和")
    public CommonResult<Boolean> updateCarbonNeutralize(@Valid @RequestBody CarbonNeutralizeUpdateReqVO updateReqVO) {
        carbonNeutralizeService.updateCarbonNeutralize(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除碳中和")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteCarbonNeutralize(@RequestParam("id") Long id) {
        carbonNeutralizeService.deleteCarbonNeutralize(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量碳中和")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchCarbonNeutralize(@RequestParam("ids") Set<Long> ids) {
        carbonNeutralizeService.deleteBatchCarbonNeutralize(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得碳中和")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<CarbonNeutralizeRespVO> getCarbonNeutralize(@RequestParam("id") Long id) {
        CarbonNeutralizeDO carbonNeutralize = carbonNeutralizeService.getCarbonNeutralize(id);
        return success(CarbonNeutralizeConvert.INSTANCE.convert(carbonNeutralize));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有碳中和")
    public CommonResult<List<CarbonNeutralizeRespVO>> getAllCarbonNeutralize() {
        List<CarbonNeutralizeDO> list = carbonNeutralizeService.getAllCarbonNeutralizeList();
        return success(CarbonNeutralizeConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得碳中和列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<CarbonNeutralizeRespVO>> getCarbonNeutralizeList(@RequestParam("ids") Collection<Long> ids) {
        List<CarbonNeutralizeDO> list = carbonNeutralizeService.getCarbonNeutralizeList(ids);
        return success(CarbonNeutralizeConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得碳中和分页")
    public CommonResult<PageResult<CarbonNeutralizeRespVO>> getCarbonNeutralizePage(@Valid CarbonNeutralizePageReqVO pageVO) {
        PageResult<CarbonNeutralizeDO> pageResult = carbonNeutralizeService.getCarbonNeutralizePage(pageVO);
        return success(CarbonNeutralizeConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出碳中和 Excel")
    @OperateLog(type = EXPORT)
    public void exportCarbonNeutralizeExcel(@Valid CarbonNeutralizeExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<CarbonNeutralizeDO> list = carbonNeutralizeService.getCarbonNeutralizeList(exportReqVO);
        // 导出 Excel
        List<CarbonNeutralizeExcelVO> datas = CarbonNeutralizeConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "碳中和.xls", "数据", CarbonNeutralizeExcelVO.class, datas);
    }

    @GetMapping("/count/carbon-path")
    @Operation(summary = "报表-碳中和实现路径")
    public CommonResult<List<CountDeviceTypeCompareVO>> countCarbonPath(){
        return success(carbonNeutralizeService.countCarbonPath());
    }

    @GetMapping("/count/carbon-account")
    @Operation(summary = "报表-碳账户")
    public CommonResult<CarbonAccountVO> countCarbonAccount(){
        return success(carbonNeutralizeService.countCarbonAccount());
    }

    @GetMapping("/count/carbon-assets")
    @Operation(summary = "报表-碳资产")
    public CommonResult<CarbonAssetsVO> countCarbonAssets(){
        return success(carbonNeutralizeService.countCarbonAssets());
    }

    @GetMapping("/count/carbon-tendency")
    @Operation(summary = "报表-碳交易趋势")
    @Parameter(name = "buyType", description = "买卖类型(1购入 2售出),不传则返回两个合并值", example = "1")
    public CommonResult<CarbonTendencyCountVO> countCarbonTendency(@RequestParam(value = "buyType", required = false)
                                                                               Integer buyType){
        return success(carbonNeutralizeService.countCarbonTendency(buyType));
    }

    @GetMapping("/count/carbon-manage")
    @Operation(summary = "报表-碳管理")
    public CommonResult<CarbonManageCountVO> countCarbonManage(){
        return success(carbonNeutralizeService.countCarbonManage());
    }

    @GetMapping("/count/carbon-coal-tree")
    @Operation(summary = "报表-本月碳折标煤、等效树统计")
    public CommonResult<CarbonMonthOutReduceVO> countCarbonMonthOutReduce(){
        return success(carbonNeutralizeService.countCarbonMonthOutReduce());
    }

    @GetMapping("/count/carbon-letout-quantity")
    @Operation(summary = "报表-碳排放量")
    public CommonResult<CarbonLetOutQuantityCountVO> countCarbonLetOutQuantity(){
        return success(carbonNeutralizeService.countCarbonLetOutQuantity());
    }

    @GetMapping("/count/carbon-reduce-quantity")
    @Operation(summary = "报表-碳减排量")
    public CommonResult<CarbonReduceQuantityCountVO> countReduceQuantity(){
        return success(carbonNeutralizeService.countReduceQuantity());
    }

    @GetMapping("/count/carbon-reduce-distribute")
    @Operation(summary = "报表-碳减排分布")
    public CommonResult<CarbonLetOutDistributeVO> countReduceDistribute(CarbonLetOutCountVO vo){
        return success(carbonNeutralizeService.countReduceDistribute(vo));
    }

    @GetMapping("/count/carbon-reduce-tendency")
    @Operation(summary = "报表-碳减排趋势")
    public CommonResult<CarbonReduceTendencyCountVO> countReduceTendency(CarbonReduceTendencyReqVO reqVo){
        return success(carbonNeutralizeService.countReduceTendency(reqVo));
    }

    @GetMapping("/count/carbon-letout-tendency")
    @Operation(summary = "报表-碳排放趋势")
    public CommonResult<CarbonReduceTendencyCountVO> countLetOutTendency(CarbonLetOutCountVO vo){
        return success(carbonNeutralizeService.countLetOutTendency(vo));
    }

}
