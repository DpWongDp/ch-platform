package com.sn.platform.module.building.controller.admin.accountmaintenance;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.accountmaintenance.vo.AccountMaintenancePageReqVO;
import com.sn.platform.module.building.controller.admin.accountmaintenance.vo.AccountMaintenanceRespVO;
import com.sn.platform.module.building.controller.admin.accountmaintenance.vo.AccountMaintenanceSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.accountmaintenance.AccountMaintenanceDO;
import com.sn.platform.module.building.service.accountmaintenance.AccountMaintenanceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 资产维保")
@RestController
@RequestMapping("/building/account-maintenance")
@Validated
public class AccountMaintenanceController {

    @Resource
    private AccountMaintenanceService accountMaintenanceService;

    @PostMapping("/create")
    @Operation(summary = "创建资产维保")
    public CommonResult<String> createAccountMaintenance(@Valid @RequestBody AccountMaintenanceSaveReqVO createReqVO) {
        return success(accountMaintenanceService.createAccountMaintenance(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产维保")
    public CommonResult<Boolean> updateAccountMaintenance(@Valid @RequestBody AccountMaintenanceSaveReqVO updateReqVO) {
        accountMaintenanceService.updateAccountMaintenance(updateReqVO);
        return success(true);
    }

    @PutMapping("/dispatch")
    @Operation(summary = "派单资产维保")
    public CommonResult<Boolean> dispatchAccountMaintenance(@Valid @RequestBody AccountMaintenanceSaveReqVO updateReqVO) {
        accountMaintenanceService.dispatchAccountMaintenance(updateReqVO);
        return success(true);
    }

    @PutMapping("/dispose")
    @Operation(summary = "处理资产维保")
    public CommonResult<Boolean> disposeAccountMaintenance(@Valid @RequestBody AccountMaintenanceSaveReqVO updateReqVO) {
        accountMaintenanceService.disposeAccountMaintenance(updateReqVO);
        return success(true);
    }

    @PutMapping("/approve")
    @Operation(summary = "审批资产维保")
    public CommonResult<Boolean> approveAccountMaintenance(@Valid @RequestBody AccountMaintenanceSaveReqVO updateReqVO) {
        accountMaintenanceService.approveAccountMaintenance(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产维保")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteAccountMaintenance(@RequestParam("id") String id) {
        accountMaintenanceService.deleteAccountMaintenance(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产维保")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<AccountMaintenanceRespVO> getAccountMaintenance(@RequestParam("id") String id) {
        AccountMaintenanceDO accountMaintenance = accountMaintenanceService.getAccountMaintenance(id);
        return success(BeanUtils.toBean(accountMaintenance, AccountMaintenanceRespVO.class));
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部资产维保列表")
    public CommonResult<List<AccountMaintenanceRespVO>> getAllAccountMaintenanceList(@Valid AccountMaintenancePageReqVO pageReqVO) {
    List<AccountMaintenanceDO> result = accountMaintenanceService.getAllAccountMaintenanceList(pageReqVO);
        return success(BeanUtils.toBean(result, AccountMaintenanceRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产维保分页")
    public CommonResult<PageResult<AccountMaintenanceRespVO>> getAccountMaintenancePage(@Valid AccountMaintenancePageReqVO pageReqVO) {
        PageResult<AccountMaintenanceDO> pageResult = accountMaintenanceService.getAccountMaintenancePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AccountMaintenanceRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产维保 Excel")
    public void exportAccountMaintenanceExcel(@Valid AccountMaintenancePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AccountMaintenanceDO> list = accountMaintenanceService.getAccountMaintenancePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "资产维保.xls", "数据", AccountMaintenanceRespVO.class,
                        BeanUtils.toBean(list, AccountMaintenanceRespVO.class));
    }

}