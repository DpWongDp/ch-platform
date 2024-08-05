package com.sn.platform.module.security.controller.admin.carrecord;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.security.controller.admin.carrecord.vo.*;
import com.sn.platform.module.security.convert.carrecord.CarRecordConvert;
import com.sn.platform.module.security.dal.dataobject.carrecord.CarRecordDO;
import com.sn.platform.module.security.service.carrecord.CarRecordService;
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

@Tag(name = "管理后台 - 车辆通行记录")
@RestController
@RequestMapping("/security/car-record")
@Validated
public class CarRecordController {

    @Resource
    private CarRecordService carRecordService;

    @PostMapping("/create")
    @Operation(summary = "创建车辆通行记录")
    @PreAuthorize("@ss.hasPermission('security:car-record:create')")
    public CommonResult<Long> createCarRecord(@Valid @RequestBody CarRecordCreateReqVO createReqVO) {
        return success(carRecordService.createCarRecord(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新车辆通行记录")
    @PreAuthorize("@ss.hasPermission('security:car-record:update')")
    public CommonResult<Boolean> updateCarRecord(@Valid @RequestBody CarRecordUpdateReqVO updateReqVO) {
        carRecordService.updateCarRecord(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除车辆通行记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:car-record:delete')")
    public CommonResult<Boolean> deleteCarRecord(@RequestParam("id") Long id) {
        carRecordService.deleteCarRecord(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量车辆通行记录")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:car-record:delete')")
    public CommonResult<Boolean> deleteBatchCarRecord(@RequestParam("ids") Set<Long> ids) {
        carRecordService.deleteBatchCarRecord(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得车辆通行记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('security:car-record:query')")
    public CommonResult<CarRecordRespVO> getCarRecord(@RequestParam("id") Long id) {
        CarRecordDO carRecord = carRecordService.getCarRecord(id);
        return success(CarRecordConvert.INSTANCE.convert(carRecord));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有车辆通行记录")
    @PreAuthorize("@ss.hasPermission('security:car-record:query')")
    public CommonResult<List<CarRecordRespVO>> getAllCarRecord() {
        List<CarRecordDO> list = carRecordService.getAllCarRecordList();
        return success(CarRecordConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得车辆通行记录列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('security:car-record:query')")
    public CommonResult<List<CarRecordRespVO>> getCarRecordList(@RequestParam("ids") Collection<Long> ids) {
        List<CarRecordDO> list = carRecordService.getCarRecordList(ids);
        return success(CarRecordConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得车辆通行记录分页")
    @PreAuthorize("@ss.hasPermission('security:car-record:query')")
    public CommonResult<PageResult<CarRecordRespVO>> getCarRecordPage(@Valid CarRecordPageReqVO pageVO) {
        PageResult<CarRecordDO> pageResult = carRecordService.getCarRecordPage(pageVO);
        return success(CarRecordConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出车辆通行记录 Excel")
    @PreAuthorize("@ss.hasPermission('security:car-record:export')")
    @OperateLog(type = EXPORT)
    public void exportCarRecordExcel(@Valid CarRecordExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<CarRecordDO> list = carRecordService.getCarRecordList(exportReqVO);
        // 导出 Excel
        List<CarRecordExcelVO> datas = CarRecordConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "车辆通行记录.xls", "数据", CarRecordExcelVO.class, datas);
    }

}
