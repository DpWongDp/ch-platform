package com.sn.platform.module.emergency.controller.admin.proposal;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.emergency.controller.admin.proposal.vo.*;
import com.sn.platform.module.emergency.convert.proposal.ProposalConvert;
import com.sn.platform.module.emergency.dal.dataobject.proposal.ProposalDO;
import com.sn.platform.module.emergency.service.proposal.ProposalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Collection;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 应急预案管理")
@RestController
@RequestMapping("/emergency/proposal")
@Validated
public class ProposalController {

    @Resource
    private ProposalService proposalService;

    @PostMapping("/create")
    @Operation(summary = "创建应急预案管理")
    @PreAuthorize("@ss.hasPermission('emergency:proposal:create')")
    public CommonResult<Long> createProposal(@Valid @RequestBody ProposalCreateReqVO createReqVO) {
        return success(proposalService.createProposal(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新应急预案管理")
    @PreAuthorize("@ss.hasPermission('emergency:proposal:update')")
    public CommonResult<Boolean> updateProposal(@Valid @RequestBody ProposalUpdateReqVO updateReqVO) {
        proposalService.updateProposal(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除应急预案管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('emergency:proposal:delete')")
    public CommonResult<Boolean> deleteProposal(@RequestParam("id") Long id) {
        proposalService.deleteProposal(id);
        return success(true);
    }
    @DeleteMapping("/deleteByBatchIds")
    @Operation(summary = "批量删除应急预案管理")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('emergency:proposal:delete')")
    public CommonResult<Boolean> deleteByBatchIds(@RequestParam("ids") String ids) {
        proposalService.deleteTeamByBatchIds(ids);
        return success(true);
    }
    @GetMapping("/get")
    @Operation(summary = "获得应急预案管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('emergency:proposal:query')")
    public CommonResult<ProposalRespVO> getProposal(@RequestParam("id") Long id) {
        return success(proposalService.getProposalByRespVO(id));
    }

    @GetMapping("/list")
    @Operation(summary = "获得应急预案管理列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('emergency:proposal:query')")
    public CommonResult<List<ProposalRespVO>> getProposalList(@RequestParam("ids") Collection<Long> ids) {
        List<ProposalDO> list = proposalService.getProposalList(ids);
        return success(ProposalConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得应急预案管理分页")
    @PreAuthorize("@ss.hasPermission('emergency:proposal:query')")
    public CommonResult<PageResult<ProposalRespVO>> getProposalPage(@Valid ProposalPageReqVO pageVO) {
        PageResult<ProposalDO> pageResult = proposalService.getProposalPage(pageVO);
        return success(ProposalConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/getDetailsByType")
    @Operation(summary = "根据字典类型获得应急预案关联的队伍列表或者物资列表")
    @PreAuthorize("@ss.hasPermission('emergency:proposal:query')")
    public CommonResult getTeamByProposalId(@Valid ProposalDetailsPageReqVO pageReqVO) {
        return proposalService.getDeByProposalId(pageReqVO);
    }
    @GetMapping("/exportExcel")
    @Operation(summary = "导出应急预案管理Excel")
    @PreAuthorize("@ss.hasPermission('emergency:proposal:export')")
    @OperateLog(type = EXPORT)
    public void exportExcel(@Valid ProposalExportReqVO exportReqVO,
                                    HttpServletResponse response) throws IOException {
         proposalService.exportExcel(exportReqVO,response);

    }
}
