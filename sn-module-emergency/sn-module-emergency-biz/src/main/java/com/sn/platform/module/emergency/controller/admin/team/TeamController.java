package com.sn.platform.module.emergency.controller.admin.team;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.emergency.controller.admin.team.vo.*;
import com.sn.platform.module.emergency.convert.team.TeamConvert;
import com.sn.platform.module.emergency.dal.dataobject.team.TeamDO;
import com.sn.platform.module.emergency.service.team.TeamService;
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

@Tag(name = "管理后台 - 应急队伍")
@RestController
@RequestMapping("/emergency/team")
@Validated
public class TeamController {

    @Resource
    private TeamService teamService;

    @PostMapping("/create")
    @Operation(summary = "创建应急队伍")
    @PreAuthorize("@ss.hasPermission('emergency:team:create')")
    public CommonResult<Long> createTeam(@Valid @RequestBody TeamCreateReqVO createReqVO) {
        return success(teamService.createTeam(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新应急队伍")
    @PreAuthorize("@ss.hasPermission('emergency:team:update')")
    public CommonResult<Boolean> updateTeam(@Valid @RequestBody TeamUpdateReqVO updateReqVO) {
        teamService.updateTeam(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除应急队伍")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('emergency:team:delete')")
    public CommonResult<Boolean> deleteTeam(@RequestParam("id") Long id) {
        teamService.deleteTeam(id);
        return success(true);
    }

    @DeleteMapping("/deleteByBatchIds")
    @Operation(summary = "批量删除应急队伍")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('emergency:team:delete')")
    public CommonResult<Boolean> deleteTeam(@RequestParam("ids") String ids) {
        teamService.deleteTeamByBatchIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得应急队伍")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('emergency:team:query')")
    public CommonResult<TeamRespVO> getTeam(@RequestParam("id") Long id) {
        TeamDO team = teamService.getTeam(id);
        return success(TeamConvert.INSTANCE.convert(team));
    }

    @GetMapping("/list")
    @Operation(summary = "获得应急队伍列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('emergency:team:query')")
    public CommonResult<List<TeamRespVO>> getTeamList(@RequestParam("ids") Collection<Long> ids) {
        List<TeamDO> list = teamService.getTeamList(ids);
        return success(TeamConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得应急队伍分页")
    @PreAuthorize("@ss.hasPermission('emergency:team:query')")
    public CommonResult<PageResult<TeamRespVO>> getTeamPage(@Valid TeamPageReqVO pageVO) {
        PageResult<TeamDO> pageResult = teamService.getTeamPage(pageVO);
        return success(TeamConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出应急队伍 Excel")
    @PreAuthorize("@ss.hasPermission('emergency:team:export')")
    @OperateLog(type = EXPORT)
    public void exportTeamExcel(@Valid TeamExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<TeamDO> list = teamService.getTeamList(exportReqVO);
        // 导出 Excel
        List<TeamExcelVO> datas = TeamConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "应急队伍.xls", "数据", TeamExcelVO.class, datas);
    }

}
