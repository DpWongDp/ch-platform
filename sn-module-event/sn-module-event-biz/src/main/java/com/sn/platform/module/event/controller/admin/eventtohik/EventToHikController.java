package com.sn.platform.module.event.controller.admin.eventtohik;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.event.controller.admin.eventtohik.vo.*;
import com.sn.platform.module.event.convert.eventtohik.EventToHikConvert;
import com.sn.platform.module.event.dal.dataobject.eventtohik.EventToHikDO;
import com.sn.platform.module.event.service.eventtohik.EventToHikService;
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

@Tag(name = "管理后台 - 事件类型-海康事件编码映射")
@RestController
@RequestMapping("/event/to-hik")
@Validated
public class EventToHikController {

    @Resource
    private EventToHikService toHikService;

    @PostMapping("/create")
    @Operation(summary = "创建事件类型-海康事件编码映射")
    @PreAuthorize("@ss.hasPermission('event:to-hik:create')")
    public CommonResult<String> createToHik(@Valid @RequestBody EventToHikCreateReqVO createReqVO) {
        return success(toHikService.createToHik(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新事件类型-海康事件编码映射")
    @PreAuthorize("@ss.hasPermission('event:to-hik:update')")
    public CommonResult<Boolean> updateToHik(@Valid @RequestBody EventToHikUpdateReqVO updateReqVO) {
        toHikService.updateToHik(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除事件类型-海康事件编码映射")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('event:to-hik:delete')")
    public CommonResult<Boolean> deleteToHik(@RequestParam("id") String id) {
        toHikService.deleteToHik(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量事件类型-海康事件编码映射")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('event:to-hik:delete')")
    public CommonResult<Boolean> deleteBatchToHik(@RequestParam("ids") Set<String> ids) {
        toHikService.deleteBatchToHik(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得事件类型-海康事件编码映射")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('event:to-hik:query')")
    public CommonResult<EventToHikRespVO> getToHik(@RequestParam("id") String id) {
        EventToHikDO toHik = toHikService.getToHik(id);
        return success(EventToHikConvert.INSTANCE.convert(toHik));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有事件类型-海康事件编码映射")
    @PreAuthorize("@ss.hasPermission('event:to-hik:query')")
    public CommonResult<List<EventToHikRespVO>> getAllToHik() {
        List<EventToHikDO> list = toHikService.getAllToHikList();
        return success(EventToHikConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得事件类型-海康事件编码映射列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('event:to-hik:query')")
    public CommonResult<List<EventToHikRespVO>> getToHikList(@RequestParam("ids") Collection<String> ids) {
        List<EventToHikDO> list = toHikService.getToHikList(ids);
        return success(EventToHikConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得事件类型-海康事件编码映射分页")
    @PreAuthorize("@ss.hasPermission('event:to-hik:query')")
    public CommonResult<PageResult<EventToHikRespVO>> getToHikPage(@Valid EventToHikPageReqVO pageVO) {
        PageResult<EventToHikDO> pageResult = toHikService.getToHikPage(pageVO);
        return success(EventToHikConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出事件类型-海康事件编码映射 Excel")
    @PreAuthorize("@ss.hasPermission('event:to-hik:export')")
    @OperateLog(type = EXPORT)
    public void exportToHikExcel(@Valid EventToHikExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<EventToHikDO> list = toHikService.getToHikList(exportReqVO);
        // 导出 Excel
        List<EventToHikExcelVO> datas = EventToHikConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "事件类型-海康事件编码映射.xls", "数据", EventToHikExcelVO.class, datas);
    }

}
