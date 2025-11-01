package com.sn.platform.module.building.controller.admin.accountlend;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.account.vo.AccountRespVO;
import com.sn.platform.module.building.controller.admin.accountlend.vo.AccountLendPageReqVO;
import com.sn.platform.module.building.controller.admin.accountlend.vo.AccountLendRespVO;
import com.sn.platform.module.building.controller.admin.accountlend.vo.AccountLendSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.accountlend.AccountLendDO;
import com.sn.platform.module.building.dal.mysql.account.AccountMapper;
import com.sn.platform.module.building.enums.DictTypeConstants;
import com.sn.platform.module.building.service.accountback.AccountBackService;
import com.sn.platform.module.building.service.accountlend.AccountLendService;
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
import java.util.Objects;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 资产借调")
@RestController
@RequestMapping("/building/account-lend")
@Validated
public class AccountLendController {

    @Resource
    private AccountLendService accountLendService;
    @Resource
    private AccountBackService accountBackService;
    @Resource
    private AccountMapper accountMapper;

    @PostMapping("/create")
    @Operation(summary = "创建资产借调")
    public CommonResult<String> createAccountLend(@Valid @RequestBody AccountLendSaveReqVO createReqVO) {
        return success(accountLendService.createAccountLend(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产借调")
    public CommonResult<Boolean> updateAccountLend(@Valid @RequestBody AccountLendSaveReqVO updateReqVO) {
        accountLendService.updateAccountLend(updateReqVO);
        return success(true);
    }

    @PutMapping("/approve")
    @Operation(summary = "审批资产借调")
    public CommonResult<Boolean> approveAccountLend(@Valid @RequestBody AccountLendSaveReqVO updateReqVO) {
        accountLendService.approveAccountLend(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产借调")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteAccountLend(@RequestParam("id") String id) {
        accountLendService.deleteAccountLend(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产借调")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<AccountLendRespVO> getAccountLend(@RequestParam("id") String id) {
        AccountLendDO accountLend = accountLendService.getAccountLend(id);
        AccountLendRespVO respVO = BeanUtils.toBean(accountLend, AccountLendRespVO.class);
//        if (StrUtil.isNotBlank(respVO.getAccounts())) {
//            List<String> accountIds = StrUtil.split(respVO.getAccounts(), StrUtil.COMMA, true, true);
//            if (CollectionUtil.isEmpty(accountIds)) {
//                return success(respVO);
//            }
//            List<Long> ids = accountIds.stream().mapToLong(Long::parseLong).boxed().toList();
//            if (CollectionUtil.isEmpty(ids)) {
//                return success(respVO);
//            }
//            respVO.setAccountList(ids.stream().map(accountMapper::selectAccountRespVO).toList());
//        }
        if (StrUtil.isNotBlank(accountLend.getCode())) {
            respVO.setAccountList(accountMapper.selectByUseNumber(accountLend.getCode()));
        }
        return success(respVO);
    }

    @GetMapping("/get-account-list")
    @Operation(summary = "获得资产借调(过滤掉已退库、维修中、已报废、已报丢及在流程中的资产)")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<AccountLendRespVO> getAccountLendBack(@RequestParam("id") String id) {
        AccountLendDO accountLend = accountLendService.getAccountLend(id);
        AccountLendRespVO respVO = BeanUtils.toBean(accountLend, AccountLendRespVO.class);
        if (StrUtil.isNotBlank(respVO.getAccounts())) {
            List<String> accountIds = StrUtil.split(respVO.getAccounts(), StrUtil.COMMA, true, true);
            if (CollectionUtil.isEmpty(accountIds)) {
                return success(respVO);
            }
//            List<Long> ids = accountIds.stream().mapToLong(Long::parseLong).boxed().toList();
//            if (CollectionUtil.isEmpty(ids)) {
//                return success(respVO);
//            }
            List<Long> backIds = accountMapper.selectBackAccountByLend(id)
                    .stream().map(AccountDO::getId).toList();
            List<AccountRespVO> list = accountMapper.selectByUseNumber(accountLend.getCode())
                    .stream().filter(
                            accountDO -> Objects.nonNull(accountDO) && DictTypeConstants.PROPERTY_USE_INSTALL_STATUS.equals(accountDO.getStatus())
                                    && DictTypeConstants.CURRENT_PROCESS_STATUS_NULL.equals(accountDO.getExecuteStatus())
                                    && !backIds.contains(accountDO.getId())
                    ).toList();
            respVO.setAccountList(list);
        }
        return success(respVO);
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部资产借调列表")
    public CommonResult<List<AccountLendRespVO>> getAllAccountLendList(@Valid AccountLendPageReqVO pageReqVO) {
    List<AccountLendDO> result = accountLendService.getAllAccountLendList(pageReqVO);
        return success(BeanUtils.toBean(result, AccountLendRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产借调分页")
    public CommonResult<PageResult<AccountLendRespVO>> getAccountLendPage(@Valid AccountLendPageReqVO pageReqVO) {
        PageResult<AccountLendDO> pageResult = accountLendService.getAccountLendPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AccountLendRespVO.class));
    }

    @GetMapping("/pageWithoutBack")
    @Operation(summary = "查询资产已借调未归还的列表")
    public CommonResult<PageResult<AccountLendRespVO>> pageWithoutBack(@Valid AccountLendPageReqVO pageReqVO) {
        PageResult<AccountLendDO> pageResult = accountLendService.selectPageWithoutBack(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AccountLendRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产借调 Excel")
    public void exportAccountLendExcel(@Valid AccountLendPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AccountLendDO> list = accountLendService.getAccountLendPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "资产借调.xls", "数据", AccountLendRespVO.class,
                        BeanUtils.toBean(list, AccountLendRespVO.class));
    }

}