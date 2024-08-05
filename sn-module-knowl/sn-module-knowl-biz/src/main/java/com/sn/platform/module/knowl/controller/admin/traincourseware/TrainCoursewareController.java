package com.sn.platform.module.knowl.controller.admin.traincourseware;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.knowl.controller.admin.traincourseware.vo.*;
import com.sn.platform.module.knowl.convert.traincourseware.TrainCoursewareConvert;
import com.sn.platform.module.knowl.dal.dataobject.traincourseware.TrainCoursewareDO;
import com.sn.platform.module.knowl.service.traincourseware.TrainCoursewareService;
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

@Tag(name = "管理后台 - 培训课件")
@RestController
@RequestMapping("/knowl/train-courseware")
@Validated
public class TrainCoursewareController {

    @Resource
    private TrainCoursewareService trainCoursewareService;

    @PostMapping("/create")
    @Operation(summary = "创建培训课件")
    @PreAuthorize("@ss.hasPermission('knowl:train-courseware:create')")
    public CommonResult<Long> createTrainCourseware(@Valid @RequestBody TrainCoursewareCreateReqVO createReqVO) {
        return success(trainCoursewareService.createTrainCourseware(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新培训课件")
    @PreAuthorize("@ss.hasPermission('knowl:train-courseware:update')")
    public CommonResult<Boolean> updateTrainCourseware(@Valid @RequestBody TrainCoursewareUpdateReqVO updateReqVO) {
        trainCoursewareService.updateTrainCourseware(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除培训课件")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('knowl:train-courseware:delete')")
    public CommonResult<Boolean> deleteTrainCourseware(@RequestParam("id") Long id) {
        trainCoursewareService.deleteTrainCourseware(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量培训课件")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('knowl:train-courseware:delete')")
    public CommonResult<Boolean> deleteBatchTrainCourseware(@RequestParam("ids") Set<Long> ids) {
        trainCoursewareService.deleteBatchTrainCourseware(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得培训课件")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('knowl:train-courseware:query')")
    public CommonResult<TrainCoursewareRespVO> getTrainCourseware(@RequestParam("id") Long id) {
        TrainCoursewareDO trainCourseware = trainCoursewareService.getTrainCourseware(id);
        return success(TrainCoursewareConvert.INSTANCE.convert(trainCourseware));
    }

    @GetMapping("/list")
    @Operation(summary = "获得培训课件列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('knowl:train-courseware:query')")
    public CommonResult<List<TrainCoursewareRespVO>> getTrainCoursewareList(@RequestParam("ids") Collection<Long> ids) {
        List<TrainCoursewareDO> list = trainCoursewareService.getTrainCoursewareList(ids);
        return success(TrainCoursewareConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得培训课件分页")
    @PreAuthorize("@ss.hasPermission('knowl:train-courseware:query')")
    public CommonResult<PageResult<TrainCoursewareRespVO>> getTrainCoursewarePage(@Valid TrainCoursewarePageReqVO pageVO) {
        PageResult<TrainCoursewareDO> pageResult = trainCoursewareService.getTrainCoursewarePage(pageVO);
        return success(TrainCoursewareConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出培训课件 Excel")
    @PreAuthorize("@ss.hasPermission('knowl:train-courseware:export')")
    @OperateLog(type = EXPORT)
    public void exportTrainCoursewareExcel(@Valid TrainCoursewareExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<TrainCoursewareDO> list = trainCoursewareService.getTrainCoursewareList(exportReqVO);
        // 导出 Excel
        List<TrainCoursewareExcelVO> datas = TrainCoursewareConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "培训课件.xls", "数据", TrainCoursewareExcelVO.class, datas);
    }

}
