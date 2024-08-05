package com.sn.platform.module.risk.controller.admin.inspectsignin;

import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.risk.controller.admin.inspectsignin.vo.*;
import com.sn.platform.module.risk.convert.inspectsignin.InspectSignInConvert;
import com.sn.platform.module.risk.dal.dataobject.inspectsignin.InspectSignInDO;
import com.sn.platform.module.risk.service.inspectsignin.InspectSignInService;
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

import static com.sn.platform.framework.common.pojo.CommonResult.error;
import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 检查人员签到")
@RestController
@RequestMapping("/risk/inspect-sign-in")
@Validated
public class InspectSignInController {
    
    @Resource
    private InspectSignInService inspectSignInService;
    
    @PostMapping("/create")
    @Operation(summary = "创建检查人员签到")
    public CommonResult<Long> createInspectSignIn(@Valid @RequestBody InspectSignInCreateReqVO createReqVO) {
        return success(inspectSignInService.createInspectSignIn(createReqVO));
    }
    
    @PutMapping("/update")
    @Operation(summary = "更新检查人员签到")
    public CommonResult<Boolean> updateInspectSignIn(@Valid @RequestBody InspectSignInUpdateReqVO updateReqVO) {
        try {
            inspectSignInService.updateInspectSignIn(updateReqVO);
        } catch (Exception e) {
            return error(ServiceExceptionUtil.exception(e.getLocalizedMessage()));
        }
        return success(true);
    }
    
    @DeleteMapping("/delete")
    @Operation(summary = "删除检查人员签到")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteInspectSignIn(@RequestParam("id") Long id) {
        inspectSignInService.deleteInspectSignIn(id);
        return success(true);
    }
    
    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量检查人员签到")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchInspectSignIn(@RequestParam("ids") Set<Long> ids) {
        inspectSignInService.deleteBatchInspectSignIn(ids);
        return success(true);
    }
    
    @GetMapping("/get")
    @Operation(summary = "获得检查人员签到")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<InspectSignInRespVO> getInspectSignIn(@RequestParam("id") Long id) {
        InspectSignInDO inspectSignIn = inspectSignInService.getInspectSignIn(id);
        return success(InspectSignInConvert.INSTANCE.convert(inspectSignIn));
    }
    
    @GetMapping("/get-all")
    @Operation(summary = "获得所有检查人员签到")
    public CommonResult<List<InspectSignInRespVO>> getAllInspectSignIn() {
        List<InspectSignInDO> list = inspectSignInService.getAllInspectSignInList();
        return success(InspectSignInConvert.INSTANCE.convertList(list));
    }
    
    @GetMapping("/get-by-record/{recordId}")
    @Operation(summary = "获得所有检查人员签到")
    @Parameter(name = "recordId", description = "编号", required = true, example = "1024")
    public CommonResult<List<InspectSignInRespVO>> getAllInspectSignIn(@PathVariable("recordId") Long recordId) {
        List<InspectSignInDO> list = inspectSignInService.getInspectSignInListByRecordId(recordId);
        return success(InspectSignInConvert.INSTANCE.convertList(list));
    }
    
    @GetMapping("/list")
    @Operation(summary = "获得检查人员签到列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<InspectSignInRespVO>> getInspectSignInList(@RequestParam("ids") Collection<Long> ids) {
        List<InspectSignInDO> list = inspectSignInService.getInspectSignInList(ids);
        return success(InspectSignInConvert.INSTANCE.convertList(list));
    }
    
    @GetMapping("/page")
    @Operation(summary = "获得检查人员签到分页")
    public CommonResult<PageResult<InspectSignInRespVO>> getInspectSignInPage(@Valid InspectSignInPageReqVO pageVO) {
        PageResult<InspectSignInDO> pageResult = inspectSignInService.getInspectSignInPage(pageVO);
        return success(InspectSignInConvert.INSTANCE.convertPage(pageResult));
    }
    
    @GetMapping("/export-excel")
    @Operation(summary = "导出检查人员签到 Excel")
    @OperateLog(type = EXPORT)
    public void exportInspectSignInExcel(@Valid InspectSignInExportReqVO exportReqVO,
                                         HttpServletResponse response) throws IOException {
        List<InspectSignInDO> list = inspectSignInService.getInspectSignInList(exportReqVO);
        // 导出 Excel
        List<InspectSignInExcelVO> datas = InspectSignInConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "检查人员签到.xls", "数据", InspectSignInExcelVO.class, datas);
    }
    
}
