package com.sn.platform.module.security.controller.admin.blacklistwhitelist;

import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo.*;
import com.sn.platform.module.security.convert.blacklistwhitelist.BlacklistWhitelistConvert;
import com.sn.platform.module.security.dal.dataobject.blacklistwhitelist.BlacklistWhitelistDO;
import com.sn.platform.module.security.service.blacklistwhitelist.BlacklistWhitelistService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 黑白名单管理")
@RestController
@RequestMapping("/security/blacklist-whitelist")
@Validated
public class BlacklistWhitelistController {
    
    @Resource
    private BlacklistWhitelistService blacklistWhitelistService;
    
    @PostMapping("/create-by-group")
    @Operation(summary = "通过告警记录创建")
    public CommonResult<Set<Long>> createBlacklistWhitelistByEventAlarmIds(
            @NotNull(message = "不能为空") @RequestBody BlacklistWhitelistByGroupCreateReqVO createReqVO) {
        String[] ids = createReqVO.getEventAlarmIds().split(StrUtil.COMMA);
        if (ids.length == 0) {
            throw ServiceExceptionUtil.exception("EventAlarm Id不能为空");
        }
        Set<String> eventAlarmIdList = Arrays.stream(ids).collect(Collectors.toSet());
        return success(blacklistWhitelistService
                .createBlacklistWhitelistByEventAlarmIds(createReqVO.getGroupName(), eventAlarmIdList));
    }
    
    
    @PostMapping("/create")
    @Operation(summary = "创建黑白名单管理")
    public CommonResult<Long> createBlacklistWhitelist(@Valid @RequestBody BlacklistWhitelistCreateReqVO createReqVO) {
        return success(blacklistWhitelistService.createBlacklistWhitelist(createReqVO));
    }
    
    @PutMapping("/update")
    @Operation(summary = "更新黑白名单管理")
    public CommonResult<Boolean> updateBlacklistWhitelist(@Valid @RequestBody BlacklistWhitelistUpdateReqVO updateReqVO) {
        blacklistWhitelistService.updateBlacklistWhitelist(updateReqVO);
        return success(true);
    }
    
    @DeleteMapping("/delete")
    @Operation(summary = "删除黑白名单管理")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteBlacklistWhitelist(@RequestParam("id") Long id) {
        blacklistWhitelistService.deleteBlacklistWhitelist(id);
        return success(true);
    }
    
    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量黑白名单管理")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchBlacklistWhitelist(@RequestParam("ids") Set<Long> ids) {
        blacklistWhitelistService.deleteBatchBlacklistWhitelist(ids);
        return success(true);
    }
    
    @GetMapping("/get")
    @Operation(summary = "获得黑白名单管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<BlacklistWhitelistRespVO> getBlacklistWhitelist(@RequestParam("id") Long id) {
        BlacklistWhitelistDO blacklistWhitelist = blacklistWhitelistService.getBlacklistWhitelist(id);
        return success(BlacklistWhitelistConvert.INSTANCE.convert(blacklistWhitelist));
    }
    
    @GetMapping("/get-all")
    @Operation(summary = "获得所有黑白名单管理")
    public CommonResult<List<BlacklistWhitelistRespVO>> getAllBlacklistWhitelist() {
        List<BlacklistWhitelistDO> list = blacklistWhitelistService.getAllBlacklistWhitelistList();
        return success(BlacklistWhitelistConvert.INSTANCE.convertList(list));
    }
    
    @GetMapping("/list")
    @Operation(summary = "获得黑白名单管理列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<BlacklistWhitelistRespVO>> getBlacklistWhitelistList(@RequestParam("ids") Collection<Long> ids) {
        List<BlacklistWhitelistDO> list = blacklistWhitelistService.getBlacklistWhitelistList(ids);
        return success(BlacklistWhitelistConvert.INSTANCE.convertList(list));
    }
    
    @GetMapping("/page")
    @Operation(summary = "获得黑白名单管理分页")
    public CommonResult<PageResult<BlacklistWhitelistRespVO>> getBlacklistWhitelistPage(@Valid BlacklistWhitelistPageReqVO pageVO) {
        PageResult<BlacklistWhitelistDO> pageResult = blacklistWhitelistService.getBlacklistWhitelistPage(pageVO);
        return success(BlacklistWhitelistConvert.INSTANCE.convertPage(pageResult));
    }
    
    @GetMapping("/export-excel")
    @Operation(summary = "导出黑白名单管理 Excel")
    @OperateLog(type = EXPORT)
    public void exportBlacklistWhitelistExcel(@Valid BlacklistWhitelistExportReqVO exportReqVO,
                                              HttpServletResponse response) throws IOException {
        List<BlacklistWhitelistDO> list = blacklistWhitelistService.getBlacklistWhitelistList(exportReqVO);
        // 导出 Excel
        List<BlacklistWhitelistExcelVO> datas = BlacklistWhitelistConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "黑白名单管理.xls", "数据", BlacklistWhitelistExcelVO.class, datas);
    }
    
}
