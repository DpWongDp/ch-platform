package com.sn.platform.module.rule.controller.admin.ruleinfo;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleInfoPageReqVO;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleInfoRespVO;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleInfoSaveReqVO;
import com.sn.platform.module.rule.dal.dataobject.ruleinfo.RuleInfoDO;
import com.sn.platform.module.rule.service.ruleinfo.RuleInfoService;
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

@Tag(name = "管理后台 - 规则")
@RestController
@RequestMapping("/rule/info")
@Validated
public class RuleInfoController {

    @Resource
    private RuleInfoService infoService;

    @PostMapping("/create")
    @Operation(summary = "创建规则")
    @PreAuthorize("@ss.hasPermission('rule:info:create')")
    public CommonResult<String> createInfo(@Valid @RequestBody RuleInfoSaveReqVO createReqVO) {
        return success(infoService.createInfo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新规则")
    @PreAuthorize("@ss.hasPermission('rule:info:update')")
    public CommonResult<Boolean> updateInfo(@Valid @RequestBody RuleInfoSaveReqVO updateReqVO) {
        infoService.updateInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除规则")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('rule:info:delete')")
    public CommonResult<Boolean> deleteInfo(@RequestParam("id") String id) {
        infoService.deleteInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得规则")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('rule:info:query')")
    public CommonResult<RuleInfoRespVO> getInfo(@RequestParam("id") String id) {
        RuleInfoDO info = infoService.getInfo(id);
        return success(BeanUtils.toBean(info, RuleInfoRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得规则分页")
    @PreAuthorize("@ss.hasPermission('rule:info:query')")
    public CommonResult<PageResult<RuleInfoRespVO>> getInfoPage(@Valid RuleInfoPageReqVO pageReqVO) {
        PageResult<RuleInfoDO> pageResult = infoService.getInfoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RuleInfoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出规则 Excel")
    @PreAuthorize("@ss.hasPermission('rule:info:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportInfoExcel(@Valid RuleInfoPageReqVO pageReqVO, HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RuleInfoDO> list = infoService.getInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "规则.xls", "数据", RuleInfoRespVO.class,
                        BeanUtils.toBean(list, RuleInfoRespVO.class));
    }
    
    @GetMapping("/list")
    @Operation(summary = "获得规则列表")
    @PreAuthorize("@ss.hasPermission('rule:info:query')")
    public CommonResult<List<RuleInfoRespVO>> getInfoList(@Valid RuleInfoPageReqVO pageReqVO) {
        List<RuleInfoDO> listResult = infoService.getInfoList(pageReqVO);
        return success(BeanUtils.toBean(listResult, RuleInfoRespVO.class));
    }
}