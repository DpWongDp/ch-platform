package com.sn.platform.module.security.controller.admin.parkingrecord;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.req.ParkingRecordPageReqVO;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.req.ParkingRecordSaveReqVO;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.req.ParkingRecordStandardPageReqVO;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.resp.ParkingRecordRespVO;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.resp.ParkingRecordStandardPageRespVO;
import com.sn.platform.module.security.dal.dataobject.parkingrecord.ParkingRecordDO;
import com.sn.platform.module.security.service.parkingrecord.ParkingRecordService;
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

@Tag(name = "管理后台 - 停车场过车记录")
@RestController
@RequestMapping("/security/parking-record")
@Validated
public class ParkingRecordController {

    @Resource
    private ParkingRecordService parkingRecordService;

    @PostMapping("/create")
    @Operation(summary = "创建停车场过车记录")
    @PreAuthorize("@ss.hasPermission('security:parking-record:create')")
    public CommonResult<String> createParkingRecord(@Valid @RequestBody ParkingRecordSaveReqVO createReqVO) {
        return success(parkingRecordService.createParkingRecord(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新停车场过车记录")
    @PreAuthorize("@ss.hasPermission('security:parking-record:update')")
    public CommonResult<Boolean> updateParkingRecord(@Valid @RequestBody ParkingRecordSaveReqVO updateReqVO) {
        parkingRecordService.updateParkingRecord(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除停车场过车记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:parking-record:delete')")
    public CommonResult<Boolean> deleteParkingRecord(@RequestParam("id") String id) {
        parkingRecordService.deleteParkingRecord(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得停车场过车记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('security:parking-record:query')")
    public CommonResult<ParkingRecordRespVO> getParkingRecord(@RequestParam("id") String id) {
        ParkingRecordDO parkingRecord = parkingRecordService.getParkingRecord(id);
        return success(BeanUtils.toBean(parkingRecord, ParkingRecordRespVO.class));
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部停车场过车记录列表")
    @PreAuthorize("@ss.hasPermission('security:parking-record:query')")
    public CommonResult<List<ParkingRecordRespVO>> getAllParkingRecordList(@Valid ParkingRecordPageReqVO pageReqVO) {
    List<ParkingRecordDO> result = parkingRecordService.getAllParkingRecordList(pageReqVO);
        return success(BeanUtils.toBean(result, ParkingRecordRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得停车场过车记录分页")
    @PreAuthorize("@ss.hasPermission('security:parking-record:query')")
    public CommonResult<PageResult<ParkingRecordRespVO>> getParkingRecordPage(@Valid ParkingRecordPageReqVO pageReqVO) {
        PageResult<ParkingRecordDO> pageResult = parkingRecordService.getParkingRecordPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ParkingRecordRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出停车场过车记录 Excel")
    @PreAuthorize("@ss.hasPermission('security:parking-record:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportParkingRecordExcel(@Valid ParkingRecordPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ParkingRecordDO> list = parkingRecordService.getParkingRecordPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "停车场过车记录.xls", "数据", ParkingRecordRespVO.class,
                        BeanUtils.toBean(list, ParkingRecordRespVO.class));
    }

    @GetMapping("/page/standard")
    @Operation(summary = "获得停车场标准过车记录分页")
    @PreAuthorize("@ss.hasPermission('security:parking-record:query')")
    public CommonResult<PageResult<ParkingRecordStandardPageRespVO>> getParkingRecordStandardPage(
            @Valid ParkingRecordStandardPageReqVO pageReqVO){
        return success(parkingRecordService.getParkingRecordStandardPage(pageReqVO));
    }

}