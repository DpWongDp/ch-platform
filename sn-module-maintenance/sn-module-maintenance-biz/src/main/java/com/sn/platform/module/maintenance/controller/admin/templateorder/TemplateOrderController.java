package com.sn.platform.module.maintenance.controller.admin.templateorder;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.bpm.api.task.BpmInstanceBizApi;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.*;
import com.sn.platform.module.maintenance.controller.admin.templateorderdevice.vo.TemplateOrderDevicePageReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdevice.vo.TemplateOrderDeviceRespVO;
import com.sn.platform.module.maintenance.convert.templateorder.TemplateOrderConvert;
import com.sn.platform.module.maintenance.convert.templateorderdevice.TemplateOrderDeviceConvert;
import com.sn.platform.module.maintenance.dal.dataobject.templateorder.TemplateOrderDO;
import com.sn.platform.module.maintenance.dal.dataobject.templateorderdeitems.TemplateOrderDeitemsDO;
import com.sn.platform.module.maintenance.dal.dataobject.templateorderdevice.TemplateOrderDeviceDO;
import com.sn.platform.module.maintenance.dal.mysql.templateorderdevice.TemplateOrderDeviceMapper;
import com.sn.platform.module.maintenance.service.templateorder.TemplateOrderService;
import com.sn.platform.module.maintenance.service.templateorderdevice.TemplateOrderDeviceService;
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
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台  -保养管理 -工单记录管理")
@RestController
@RequestMapping("/maintenance/template-order")
@Validated
public class TemplateOrderController {

    @Resource
    private TemplateOrderService templateOrderService;
    @Resource
    private BpmInstanceBizApi bmpInstanceBizApi;
    @Resource
    private TemplateOrderDeviceService templateOrderDeviceService;
    @Resource
    private TemplateOrderDeviceMapper templateOrderDeviceMapper;
    @PostMapping("/create")
    @Operation(summary = "创建工单记录管理")
    @PreAuthorize("@ss.hasPermission('maintenance:template-order:create')")
    public CommonResult<Long> createTemplateOrder(@Valid @RequestBody TemplateOrderCreateReqVO createReqVO) {
        return success(templateOrderService.createTemplateOrder(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新工单记录管理")
    @PreAuthorize("@ss.hasPermission('maintenance:template-order:update')")
    public CommonResult<Boolean> updateTemplateOrder(@Valid @RequestBody TemplateOrderUpdateReqVO updateReqVO) {
        templateOrderService.updateTemplateOrder(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除工单记录管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('maintenance:template-order:delete')")
    public CommonResult<Boolean> deleteTemplateOrder(@RequestParam("id") Long id) {
        templateOrderService.deleteTemplateOrder(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量工单记录管理")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('maintenance:template-order:delete')")
    public CommonResult<Boolean> deleteBatchTemplateOrder(@RequestParam("ids") Set<Long> ids) {
        templateOrderService.deleteBatchTemplateOrder(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得工单记录管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('maintenance:template-order:query')")
    public CommonResult<TemplateOrderRespVO> getTemplateOrder(@RequestParam("id") Long id) {
        return success(templateOrderService.getTemplateOrder(id));
    }

    @GetMapping("/list")
    @Operation(summary = "获得工单记录管理列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('maintenance:template-order:query')")
    public CommonResult<List<TemplateOrderRespVO>> getTemplateOrderList(@RequestParam("ids") Collection<Long> ids) {
        List<TemplateOrderDO> list = templateOrderService.getTemplateOrderList(ids);
        return success(TemplateOrderConvert.INSTANCE.convertList(list));
    }
    @GetMapping("/page")
    @Operation(summary = "获得工单记录管理分页")
    @PreAuthorize("@ss.hasPermission('maintenance:template-order:query')")
    public CommonResult<PageResult<TemplateOrderRespVO>> getTemplateOrderPage(@Valid TemplateOrderPageReqVO pageVO) {
        PageResult<TemplateOrderDO> pageResult = templateOrderService.getTemplateOrderPage(pageVO);
        return success(TemplateOrderConvert.INSTANCE.convertPage(pageResult));
    }
    @GetMapping("/pageDevide")
    @Operation(summary = "获得工单关联设备管理分页")
    @PreAuthorize("@ss.hasPermission('maintenance:template-order:query')")
    public CommonResult<PageResult<TemplateOrderDeviceRespVO>> getTemplateOrderDevicePage(@Valid TemplateOrderDevicePageReqVO pageVO) {
        PageResult<TemplateOrderDeviceDO> pageResult = templateOrderDeviceService.getTemplateOrderDevicePage(pageVO);
        return success(TemplateOrderDeviceConvert.INSTANCE.convertPage(pageResult));
    }
    @GetMapping("/export-excel")
    @Operation(summary = "导出工单记录管理 Excel")
    @PreAuthorize("@ss.hasPermission('maintenance:template-order:export')")
    @OperateLog(type = EXPORT)
    public void exportTemplateOrderExcel(@Valid TemplateOrderExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<TemplateOrderDO> list = templateOrderService.getTemplateOrderList(exportReqVO);
        // 导出 Excel
        List<TemplateOrderExcelVO> datas = TemplateOrderConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "工单记录管理.xls", "数据", TemplateOrderExcelVO.class, datas);
    }
    @GetMapping("/get-template-devide-items")
    @Operation(summary = "获得工单关联设备中的项目列表")
    @PreAuthorize("@ss.hasPermission('maintenance:template-order:query')")
    public CommonResult<List<TemplateOrderDeitemsDO>> getDevideItems(@Valid Integer id) {
        List<TemplateOrderDeitemsDO> templateItemsDOList = templateOrderDeviceService.getDevideItems(id);
        return success(templateItemsDOList);
    }
}
