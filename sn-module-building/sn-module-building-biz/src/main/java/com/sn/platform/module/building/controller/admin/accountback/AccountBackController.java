package com.sn.platform.module.building.controller.admin.accountback;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.account.vo.AccountRespVO;
import com.sn.platform.module.building.controller.admin.accountback.vo.AccountBackPageReqVO;
import com.sn.platform.module.building.controller.admin.accountback.vo.AccountBackRespVO;
import com.sn.platform.module.building.controller.admin.accountback.vo.AccountBackSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.accountback.AccountBackDO;
import com.sn.platform.module.building.dal.mysql.account.AccountMapper;
import com.sn.platform.module.building.service.accountback.AccountBackService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 资产归还")
@RestController
@RequestMapping("/building/account-back")
@Validated
public class AccountBackController {

    @Resource
    private AccountBackService accountBackService;

    @Autowired
    private AccountMapper accountMapper;

    @PostMapping("/create")
    @Operation(summary = "创建资产归还")
    public CommonResult<String> createAccountBack(@Valid @RequestBody AccountBackSaveReqVO createReqVO) {
        return success(accountBackService.createAccountBack(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产归还")
    public CommonResult<Boolean> updateAccountBack(@Valid @RequestBody AccountBackSaveReqVO updateReqVO) {
        accountBackService.updateAccountBack(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产归还")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteAccountBack(@RequestParam("id") String id) {
        accountBackService.deleteAccountBack(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产归还")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<AccountBackRespVO> getAccountBack(@RequestParam("id") String id) {
        AccountBackDO accountBack = accountBackService.getAccountBack(id);
        AccountBackRespVO result = BeanUtils.toBean(accountBack, AccountBackRespVO.class);
        Optional.ofNullable(result.getCode())
                .filter(StrUtil::isNotBlank)
                .ifPresent(code -> {
                    List<AccountRespVO> accountRespVOList = accountMapper.selectByUseNumber(code);
                    result.setAccountList(accountRespVOList);
                });
        return success(result);
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部资产归还列表")
    public CommonResult<List<AccountBackRespVO>> getAllAccountBackList(@Valid AccountBackPageReqVO pageReqVO) {
        List<AccountBackDO> result = accountBackService.getAllAccountBackList(pageReqVO);
        List<AccountBackRespVO> dataList = BeanUtils.toBean(result, AccountBackRespVO.class);
        if (CollectionUtil.isNotEmpty(dataList)) {
            dataList.forEach(res -> {
                List<AccountRespVO> accountRespVOList = accountBackService.getAccountListByLendId(res.getLendId());
                res.setAccountList(accountRespVOList);
            });
        }
        return success(dataList);
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产归还分页")
    public CommonResult<PageResult<AccountBackRespVO>> getAccountBackPage(@Valid AccountBackPageReqVO pageReqVO) {
        PageResult<AccountBackDO> pageResult = accountBackService.getAccountBackPage(pageReqVO);
        PageResult<AccountBackRespVO> result = BeanUtils.toBean(pageResult, AccountBackRespVO.class);
        if (CollectionUtil.isNotEmpty(result.getList())) {
            result.getList().forEach(res -> {
                List<AccountRespVO> accountRespVOList = accountBackService.getAccountListByLendId(res.getId());
                res.setAccountList(accountRespVOList);
            });
        }
        return success(result);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产归还 Excel")
    public void exportAccountBackExcel(@Valid AccountBackPageReqVO pageReqVO,
                                       HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AccountBackDO> list = accountBackService.getAccountBackPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "资产归还.xls", "数据", AccountBackRespVO.class,
                BeanUtils.toBean(list, AccountBackRespVO.class));
    }

}