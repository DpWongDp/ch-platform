package com.sn.platform.module.maintenance.controller.admin.overtimeremindconfig;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.maintenance.controller.admin.overtimeremindconfig.vo.OvertimeRemindConfigPageReqVO;
import com.sn.platform.module.maintenance.controller.admin.overtimeremindconfig.vo.OvertimeRemindConfigRespVO;
import com.sn.platform.module.maintenance.controller.admin.overtimeremindconfig.vo.OvertimeRemindConfigSaveReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.overtimeremindconfig.OvertimeRemindConfigDO;
import com.sn.platform.module.maintenance.service.overtimeremindconfig.OvertimeRemindConfigService;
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



@Tag(name = "管理后台 - 工单超时配置")
@RestController
@RequestMapping("/order/overtime-remind-config")
@Validated
public class OvertimeRemindConfigController {

    @Resource
    private OvertimeRemindConfigService overtimeRemindConfigService;

    @PostMapping("/create")
    @Operation(summary = "创建工单超时配置")
    @PreAuthorize("@ss.hasPermission('order:overtime-remind-config:create')")
    public CommonResult<Long> createOvertimeRemindConfig(@Valid @RequestBody OvertimeRemindConfigSaveReqVO createReqVO) {
        return success(overtimeRemindConfigService.createOvertimeRemindConfig(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新工单超时配置")
    @PreAuthorize("@ss.hasPermission('order:overtime-remind-config:update')")
    public CommonResult<Boolean> updateOvertimeRemindConfig(@Valid @RequestBody OvertimeRemindConfigSaveReqVO updateReqVO) {
        overtimeRemindConfigService.updateOvertimeRemindConfig(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除工单超时配置")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('order:overtime-remind-config:delete')")
    public CommonResult<Boolean> deleteOvertimeRemindConfig(@RequestParam("id") Long id) {
        overtimeRemindConfigService.deleteOvertimeRemindConfig(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得工单超时配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('order:overtime-remind-config:query')")
    public CommonResult<OvertimeRemindConfigRespVO> getOvertimeRemindConfig(@RequestParam("id") Long id) {
        OvertimeRemindConfigDO overtimeRemindConfig = overtimeRemindConfigService.getOvertimeRemindConfig(id);
        return success(BeanUtils.toBean(overtimeRemindConfig, OvertimeRemindConfigRespVO.class));
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部工单超时配置列表")
    @PreAuthorize("@ss.hasPermission('order:overtime-remind-config:query')")
    public CommonResult<List<OvertimeRemindConfigRespVO>> getAllOvertimeRemindConfigList(@Valid OvertimeRemindConfigPageReqVO pageReqVO) {
    List<OvertimeRemindConfigDO> result = overtimeRemindConfigService.getAllOvertimeRemindConfigList(pageReqVO);
        return success(BeanUtils.toBean(result, OvertimeRemindConfigRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得工单超时配置分页")
    @PreAuthorize("@ss.hasPermission('order:overtime-remind-config:query')")
    public CommonResult<PageResult<OvertimeRemindConfigRespVO>> getOvertimeRemindConfigPage(@Valid OvertimeRemindConfigPageReqVO pageReqVO) {
        PageResult<OvertimeRemindConfigDO> pageResult = overtimeRemindConfigService.getOvertimeRemindConfigPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, OvertimeRemindConfigRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出工单超时配置 Excel")
    @PreAuthorize("@ss.hasPermission('order:overtime-remind-config:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportOvertimeRemindConfigExcel(@Valid OvertimeRemindConfigPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<OvertimeRemindConfigDO> list = overtimeRemindConfigService.getOvertimeRemindConfigPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "工单超时配置.xls", "数据", OvertimeRemindConfigRespVO.class,
                        BeanUtils.toBean(list, OvertimeRemindConfigRespVO.class));
    }

}