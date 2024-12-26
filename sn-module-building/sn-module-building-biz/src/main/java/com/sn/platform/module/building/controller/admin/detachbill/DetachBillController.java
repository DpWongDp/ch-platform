package com.sn.platform.module.building.controller.admin.detachbill;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.detachbill.vo.*;
import com.sn.platform.module.building.dal.dataobject.detachbill.DetachBillDO;
import com.sn.platform.module.building.enums.DictTypeConstants;
import com.sn.platform.module.building.service.detachbill.DetachBillService;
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

@Tag(name = "管理后台 - 资产安装拆卸管理")
@RestController
@RequestMapping("/building/property/detach-bill")
@Validated
public class DetachBillController {

    @Resource
    private DetachBillService detachBillService;

    @PostMapping("/create")
    @Operation(summary = "创建资产安装拆卸管理")
    @PreAuthorize("@ss.hasPermission('property:detach-bill:create')")
    public CommonResult<Long> createDetachBill(@Valid @RequestBody DetachBillSaveReqVO createReqVO) {
        return success(detachBillService.createDetachBill(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产安装拆卸管理")
    @PreAuthorize("@ss.hasPermission('property:detach-bill:update')")
    public CommonResult<Boolean> updateDetachBill(@Valid @RequestBody DetachBillSaveReqVO updateReqVO) {
        detachBillService.updateDetachBill(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产安装拆卸管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('property:detach-bill:delete')")
    public CommonResult<Boolean> deleteDetachBill(@RequestParam("id") Long id) {
        detachBillService.deleteDetachBill(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产安装拆卸管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:detach-bill:query')")
    public CommonResult<DetachBillRespVO> getDetachBill(@RequestParam("id") Long id) {
        DetachBillDO detachBill = detachBillService.getDetachBill(id);
        return success(BeanUtils.toBean(detachBill, DetachBillRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产安装拆卸管理分页")
    @PreAuthorize("@ss.hasPermission('property:detach-bill:query')")
    public CommonResult<PageResult<DetachBillRespVO>> getDetachBillPage(@Valid DetachBillPageReqVO pageReqVO) {
        PageResult<DetachBillDO> pageResult = detachBillService.getDetachBillPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, DetachBillRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产安装拆卸管理 Excel")
    @PreAuthorize("@ss.hasPermission('property:detach-bill:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDetachBillExcel(@Valid DetachBillPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DetachBillDO> list = detachBillService.getDetachBillList(pageReqVO);
        if (DictTypeConstants.AZ_STATUS.longValue() == pageReqVO.getType()){
            // 导出 Excel
            ExcelUtils.write(response, "资产安装拆卸管理.xls", "数据", DetachBillInstallExcelRespVO.class,
                    BeanUtils.toBean(list, DetachBillInstallExcelRespVO.class));
        }else{
            // 导出 Excel
            ExcelUtils.write(response, "资产安装拆卸管理.xls", "数据", DetachBillUnInstallExcelRespVO.class,
                    BeanUtils.toBean(list, DetachBillUnInstallExcelRespVO.class));
        }

    }

}