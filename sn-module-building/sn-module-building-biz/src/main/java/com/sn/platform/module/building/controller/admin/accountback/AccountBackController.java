package com.sn.platform.module.building.controller.admin.accountback;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.accountback.vo.AccountBackPageReqVO;
import com.sn.platform.module.building.controller.admin.accountback.vo.AccountBackRespVO;
import com.sn.platform.module.building.controller.admin.accountback.vo.AccountBackSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.accountback.AccountBackDO;
import com.sn.platform.module.building.service.accountback.AccountBackService;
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

@Tag(name = "管理后台 - 资产归还")
@RestController
@RequestMapping("/building/account-back")
@Validated
public class AccountBackController {

    @Resource
    private AccountBackService accountBackService;

    @PostMapping("/create")
    @Operation(summary = "创建资产归还")
    @PreAuthorize("@ss.hasPermission('building:account-back:create')")
    public CommonResult<String> createAccountBack(@Valid @RequestBody AccountBackSaveReqVO createReqVO) {
        return success(accountBackService.createAccountBack(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产归还")
    @PreAuthorize("@ss.hasPermission('building:account-back:update')")
    public CommonResult<Boolean> updateAccountBack(@Valid @RequestBody AccountBackSaveReqVO updateReqVO) {
        accountBackService.updateAccountBack(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产归还")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('building:account-back:delete')")
    public CommonResult<Boolean> deleteAccountBack(@RequestParam("id") String id) {
        accountBackService.deleteAccountBack(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产归还")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('building:account-back:query')")
    public CommonResult<AccountBackRespVO> getAccountBack(@RequestParam("id") String id) {
        AccountBackDO accountBack = accountBackService.getAccountBack(id);
        return success(BeanUtils.toBean(accountBack, AccountBackRespVO.class));
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部资产归还列表")
    @PreAuthorize("@ss.hasPermission('building:account-back:query')")
    public CommonResult<List<AccountBackRespVO>> getAllAccountBackList(@Valid AccountBackPageReqVO pageReqVO) {
    List<AccountBackDO> result = accountBackService.getAllAccountBackList(pageReqVO);
        return success(BeanUtils.toBean(result, AccountBackRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产归还分页")
    @PreAuthorize("@ss.hasPermission('building:account-back:query')")
    public CommonResult<PageResult<AccountBackRespVO>> getAccountBackPage(@Valid AccountBackPageReqVO pageReqVO) {
        PageResult<AccountBackDO> pageResult = accountBackService.getAccountBackPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AccountBackRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产归还 Excel")
    @PreAuthorize("@ss.hasPermission('building:account-back:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAccountBackExcel(@Valid AccountBackPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AccountBackDO> list = accountBackService.getAccountBackPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "资产归还.xls", "数据", AccountBackRespVO.class,
                        BeanUtils.toBean(list, AccountBackRespVO.class));
    }

}