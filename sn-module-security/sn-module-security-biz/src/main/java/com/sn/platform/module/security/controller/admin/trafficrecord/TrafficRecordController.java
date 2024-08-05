package com.sn.platform.module.security.controller.admin.trafficrecord;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.security.api.common.ESScrollPageResult;
import com.sn.platform.module.security.controller.admin.trafficrecord.vo.*;
import com.sn.platform.module.security.convert.trafficrecord.TrafficRecordConvert;
import com.sn.platform.module.security.dal.dataobject.trafficrecord.TrafficRecordDO;
import com.sn.platform.module.security.service.trafficrecord.TrafficRecordService;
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

@Tag(name = "安全管理 - 通行记录")
@RestController
@RequestMapping("/security/traffic-record")
@Validated
public class TrafficRecordController {

    @Resource
    private TrafficRecordService trafficRecordService;

    @PostMapping("/create")
    @Operation(summary = "创建通行记录")
    @PreAuthorize("@ss.hasPermission('security:traffic-record:create')")
    public CommonResult<String> createTrafficRecord(@Valid @RequestBody TrafficRecordCreateReqVO createReqVO) {
        return success(trafficRecordService.createTrafficRecord(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新通行记录")
    @PreAuthorize("@ss.hasPermission('security:traffic-record:update')")
    public CommonResult<Boolean> updateTrafficRecord(@Valid @RequestBody TrafficRecordUpdateReqVO updateReqVO) {
        trafficRecordService.updateTrafficRecord(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除通行记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:traffic-record:delete')")
    public CommonResult<Boolean> deleteTrafficRecord(@RequestParam("id") String id) {
        trafficRecordService.deleteTrafficRecord(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得通行记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('security:traffic-record:query')")
    public CommonResult<TrafficRecordRespVO> getTrafficRecord(@RequestParam("id") String id) {
        TrafficRecordDO trafficRecord = trafficRecordService.getTrafficRecord(id);
        return success(TrafficRecordConvert.INSTANCE.convert(trafficRecord));
    }

    @GetMapping("/list")
    @Operation(summary = "获得通行记录列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('security:traffic-record:query')")
    public CommonResult<List<TrafficRecordRespVO>> getTrafficRecordList(@RequestParam("ids") Collection<String> ids) {
        List<TrafficRecordDO> list = trafficRecordService.getTrafficRecordList(ids);
        return success(TrafficRecordConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得通行记录分页")
    @PreAuthorize("@ss.hasPermission('security:traffic-record:query')")
    public CommonResult<ESScrollPageResult<TrafficRecordDO>> getTrafficRecordPage(@Valid TrafficRecordPageReqVO pageVO) {
        ESScrollPageResult<TrafficRecordDO> pageResult = trafficRecordService.getTrafficRecordPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出通行记录 Excel")
    @PreAuthorize("@ss.hasPermission('security:traffic-record:export')")
    @OperateLog(type = EXPORT)
    public void exportTrafficRecordExcel(@Valid TrafficRecordExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<TrafficRecordDO> list = trafficRecordService.getTrafficRecordList(exportReqVO);
        // 导出 Excel
        List<TrafficRecordExcelVO> datas = TrafficRecordConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "通行记录.xlsx", "数据", TrafficRecordExcelVO.class, datas);
    }

}
