package com.sn.platform.module.building.controller.admin.usebill;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.account.vo.AccountRespVO;
import com.sn.platform.module.building.controller.admin.usebill.vo.*;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.usebill.UseBillDO;
import com.sn.platform.module.building.enums.DictTypeConstants;
import com.sn.platform.module.building.service.usebill.UseBillService;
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

import static com.sn.platform.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 资产领用退库管理")
@RestController
@RequestMapping("/building/property/use-bill")
@Validated
public class UseBillController {

    @Resource
    private UseBillService useBillService;

    @PostMapping("/create")
    @Operation(summary = "创建资产领用退库管理")
    public CommonResult<Long> createUseBill(@Valid @RequestBody UseBillSaveReqVO createReqVO) {
        return success(useBillService.createUseBill(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产领用退库管理")
    public CommonResult<Boolean> updateUseBill(@Valid @RequestBody UseBillSaveReqVO updateReqVO) {
        useBillService.updateUseBill(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产领用退库管理")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteUseBill(@RequestParam("id") Long id) {
        useBillService.deleteUseBill(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产领用退库管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<UseBillRespVO> getUseBill(@RequestParam("id") Long id) {
        UseBillDO useBill = useBillService.getUseBill(id);
        return success(BeanUtils.toBean(useBill, UseBillRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产领用退库管理分页")
    public CommonResult<PageResult<UseBillRespVO>> getUseBillPage(@Valid UseBillPageReqVO pageReqVO) {
        PageResult<UseBillDO> pageResult = useBillService.getUseBillPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, UseBillRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产领用退库管理 Excel")
    @ApiAccessLog(operateType = EXPORT)
    public void exportUseBillExcel(@Valid UseBillPageReqVO pageReqVO,
                                   HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<UseBillDO> list = useBillService.getUseBillList(pageReqVO);
        if (DictTypeConstants.LY_STATUS.toString().equals(pageReqVO.getType().toString())) {
            // 导出 Excel
            ExcelUtils.write(response, "资产领用管理.xls", "数据", UseBillCollectExcelRespVO.class,
                    BeanUtils.toBean(list, UseBillCollectExcelRespVO.class));
        } else {
            // 导出 Excel
            ExcelUtils.write(response, "资产退库管理.xls", "数据", UseBillUnCollectExcelRespVO.class,
                    BeanUtils.toBean(list, UseBillUnCollectExcelRespVO.class));
        }

    }

    @PostMapping("/process-order")
    @Operation(summary = "处理领用退库接口-审核")
    public CommonResult<Boolean> handleProcessOrder(@Valid @RequestBody UseBillApproveReqVO useBillSaveReqVO) {
        Boolean result = useBillService.handleProcessOrder(useBillSaveReqVO);
        return success(result);
    }

    @GetMapping("/get-account-list")
    @Operation(summary = "获取领用单有效资产(过滤掉已退库、维修中、已报废、已报丢及在流程中的资产)")
    public CommonResult<List<AccountRespVO>> getAccountList(@RequestParam("orderCode") String orderCode) {
        List<AccountDO> accountList = useBillService.getAccountList(orderCode);
        List<AccountRespVO> resultList = accountList.stream()
                .map(accountDO -> BeanUtils.toBean(accountDO, AccountRespVO.class))
                .toList();
        return success(resultList);
    }
}