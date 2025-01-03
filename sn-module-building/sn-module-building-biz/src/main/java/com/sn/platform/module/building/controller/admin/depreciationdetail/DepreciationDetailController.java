package com.sn.platform.module.building.controller.admin.depreciationdetail;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.depreciationdetail.vo.DepreciationDetailPageReqVO;
import com.sn.platform.module.building.controller.admin.depreciationdetail.vo.DepreciationDetailRespVO;
import com.sn.platform.module.building.controller.admin.depreciationdetail.vo.DepreciationDetailSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.depreciationdetail.DepreciationDetailDO;
import com.sn.platform.module.building.service.depreciationdetail.DepreciationDetailService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 资产折旧明细记录")
@RestController
@RequestMapping("/building/depreciation-detail")
@Validated
public class DepreciationDetailController {

    @Resource
    private DepreciationDetailService depreciationDetailService;

    @PostMapping("/create")
    @Operation(summary = "创建资产折旧明细记录")
    public CommonResult<String> createDepreciationDetail(@Valid @RequestBody DepreciationDetailSaveReqVO createReqVO) {
        return success(depreciationDetailService.createDepreciationDetail(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产折旧明细记录")
    public CommonResult<Boolean> updateDepreciationDetail(@Valid @RequestBody DepreciationDetailSaveReqVO updateReqVO) {
        depreciationDetailService.updateDepreciationDetail(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产折旧明细记录")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteDepreciationDetail(@RequestParam("id") String id) {
        depreciationDetailService.deleteDepreciationDetail(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产折旧明细记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<DepreciationDetailRespVO> getDepreciationDetail(@RequestParam("id") String id) {
        DepreciationDetailDO depreciationDetail = depreciationDetailService.getDepreciationDetail(id);
        return success(BeanUtils.toBean(depreciationDetail, DepreciationDetailRespVO.class));
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部资产折旧明细记录列表")
    public CommonResult<List<DepreciationDetailRespVO>> getAllDepreciationDetailList(@Valid DepreciationDetailPageReqVO pageReqVO) {
    List<DepreciationDetailDO> result = depreciationDetailService.getAllDepreciationDetailList(pageReqVO);
        return success(BeanUtils.toBean(result, DepreciationDetailRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产折旧明细记录分页")
    public CommonResult<PageResult<DepreciationDetailRespVO>> getDepreciationDetailPage(@Valid DepreciationDetailPageReqVO pageReqVO) {
        PageResult<DepreciationDetailDO> pageResult = depreciationDetailService.getDepreciationDetailPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, DepreciationDetailRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产折旧明细记录 Excel")
    public void exportDepreciationDetailExcel(@Valid DepreciationDetailPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DepreciationDetailDO> list = depreciationDetailService.getDepreciationDetailPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "资产折旧明细记录.xls", "数据", DepreciationDetailRespVO.class,
                        BeanUtils.toBean(list, DepreciationDetailRespVO.class));
    }

}