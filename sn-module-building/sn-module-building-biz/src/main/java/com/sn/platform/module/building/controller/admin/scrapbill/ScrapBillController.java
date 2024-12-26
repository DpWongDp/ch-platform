package com.sn.platform.module.building.controller.admin.scrapbill;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.scrapbill.vo.*;
import com.sn.platform.module.building.controller.admin.usebill.vo.UseBillHandleReqVO;
import com.sn.platform.module.building.dal.dataobject.scrapbill.ScrapBillDO;
import com.sn.platform.module.building.enums.DictTypeConstants;
import com.sn.platform.module.building.service.scrapbill.ScrapBillService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static com.sn.platform.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 资产报废报丢转移管理")
@RestController
@RequestMapping("/building/property/scrap-bill")
@Validated
public class ScrapBillController {

    @Resource
    private ScrapBillService scrapBillService;

    @PostMapping("/create")
    @Operation(summary = "创建资产报废报丢转移管理")
    @PreAuthorize("@ss.hasPermission('property:scrap-bill:create')")
    public CommonResult<Long> createScrapBill(@Valid @RequestBody ScrapBillSaveReqVO createReqVO) {
        return success(scrapBillService.createCurrencyScrapBill(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产报废报丢转移管理")
    @PreAuthorize("@ss.hasPermission('property:scrap-bill:update')")
    public CommonResult<Boolean> updateScrapBill(@Valid @RequestBody ScrapBillSaveReqVO updateReqVO) {
        scrapBillService.updateScrapBill(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产报废报丢转移管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('property:scrap-bill:delete')")
    public CommonResult<Boolean> deleteScrapBill(@RequestParam("id") Long id) {
        scrapBillService.deleteScrapBill(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产报废报丢转移管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:scrap-bill:query')")
    public CommonResult<ScrapBillRespVO> getScrapBill(@RequestParam("id") Long id) {
        ScrapBillDO scrapBill = scrapBillService.getScrapBill(id);
        return success(BeanUtils.toBean(scrapBill, ScrapBillRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产报废报丢转移管理分页")
    @PreAuthorize("@ss.hasPermission('property:scrap-bill:query')")
    public CommonResult<PageResult<ScrapBillRespVO>> getScrapBillPage(@Valid ScrapBillPageReqVO pageReqVO) {
        PageResult<ScrapBillDO> pageResult = scrapBillService.getScrapBillPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ScrapBillRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产报废报丢转移管理 Excel")
    @PreAuthorize("@ss.hasPermission('property:scrap-bill:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportScrapBillExcel(@Valid ScrapBillPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ScrapBillDO> list = scrapBillService.getScrapBillList(pageReqVO);
        if (ObjectUtil.isNotEmpty(pageReqVO.getType())&& DictTypeConstants.ZY_STATUS.toString().equals(pageReqVO.getType().toString())){
            //导出转移
            // 导出 Excel
            ExcelUtils.write(response, "转移管理.xls", "数据", ScrapBillTransferRespVO.class,
                    BeanUtils.toBean(list, ScrapBillTransferRespVO.class));
        }else{
            // 导出 Excel
            ExcelUtils.write(response, "报废报丢管理.xls", "数据", ScrapBillOrderRespVO.class,
                    BeanUtils.toBean(list, ScrapBillOrderRespVO.class));
        }

    }
    @GetMapping("/process-order")
    @Operation(summary = "处理报废报丢接口-审核")
    public CommonResult<Boolean> handleProcessOrder(@Valid UseBillHandleReqVO pageReqVO) {
        Boolean result = scrapBillService.handleProcessOrder(pageReqVO);
        return success(result);
    }
}