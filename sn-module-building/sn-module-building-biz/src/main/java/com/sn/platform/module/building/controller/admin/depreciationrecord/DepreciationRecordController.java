package com.sn.platform.module.building.controller.admin.depreciationrecord;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.building.controller.admin.depreciationrecord.vo.DepreciationRecordPageReqVO;
import com.sn.platform.module.building.controller.admin.depreciationrecord.vo.DepreciationRecordRespVO;
import com.sn.platform.module.building.controller.admin.depreciationrecord.vo.DepreciationRecordSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.depreciationrecord.DepreciationRecordDO;
import com.sn.platform.module.building.service.depreciationrecord.DepreciationRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 资产折旧处置记录")
@RestController
@RequestMapping("/building/depreciation-record")
@Validated
public class DepreciationRecordController {

    @Resource
    private DepreciationRecordService depreciationRecordService;

    @PostMapping("/create")
    @Operation(summary = "创建资产折旧处置记录")
    public CommonResult<String> createDepreciationRecord(@Valid @RequestBody DepreciationRecordSaveReqVO createReqVO) {
        return success(depreciationRecordService.createDepreciationRecord(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产折旧处置记录")
    public CommonResult<Boolean> updateDepreciationRecord(@Valid @RequestBody DepreciationRecordSaveReqVO updateReqVO) {
        depreciationRecordService.updateDepreciationRecord(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产折旧处置记录")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteDepreciationRecord(@RequestParam("id") String id) {
        depreciationRecordService.deleteDepreciationRecord(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产折旧处置记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<DepreciationRecordRespVO> getDepreciationRecord(@RequestParam("id") String id) {
        DepreciationRecordDO depreciationRecord = depreciationRecordService.getDepreciationRecord(id);
        DepreciationRecordRespVO recordRespVO = BeanUtils.toBean(depreciationRecord, DepreciationRecordRespVO.class);
        Optional.ofNullable(recordRespVO.getAccounts())
                .filter(StrUtil::isNotBlank)
                .map(depreciationRecordService::getAccountList)
                .filter(CollectionUtil::isNotEmpty)
                .ifPresent(recordRespVO::setAccountList);
        return success(recordRespVO);
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部资产折旧处置记录列表")
    public CommonResult<List<DepreciationRecordRespVO>> getAllDepreciationRecordList(@Valid DepreciationRecordPageReqVO pageReqVO) {
    List<DepreciationRecordDO> result = depreciationRecordService.getAllDepreciationRecordList(pageReqVO);
        return success(BeanUtils.toBean(result, DepreciationRecordRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产折旧处置记录分页")
    public CommonResult<PageResult<DepreciationRecordRespVO>> getDepreciationRecordPage(@Valid DepreciationRecordPageReqVO pageReqVO) {
        PageResult<DepreciationRecordDO> pageResult = depreciationRecordService.getDepreciationRecordPage(pageReqVO);
        PageResult<DepreciationRecordRespVO> result = new PageResult<>(pageResult.getTotal());
        List<DepreciationRecordRespVO> recordRespVOList = BeanUtils.toBean(pageResult.getList(), DepreciationRecordRespVO.class);
        if (CollectionUtil.isNotEmpty(recordRespVOList)) {
            List<DepreciationRecordRespVO> datas = new LinkedList<>();
            for (DepreciationRecordRespVO recordRespVO : recordRespVOList) {
                recordRespVO.setAccountList(depreciationRecordService.getAccountList(recordRespVO.getAccounts()));
                datas.add(recordRespVO);
            }
            result.setList(datas);
        }
        return success(result);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产折旧处置记录 Excel")
    public void exportDepreciationRecordExcel(@Valid DepreciationRecordPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DepreciationRecordDO> list = depreciationRecordService.getDepreciationRecordPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "资产折旧处置记录.xls", "数据", DepreciationRecordRespVO.class,
                        BeanUtils.toBean(list, DepreciationRecordRespVO.class));
    }

    @PostMapping("/approve")
    @Operation(summary = "审核资产折旧处置记录")
    public CommonResult<Boolean> approveDepreciationRecord(@Valid @RequestBody DepreciationRecordSaveReqVO createReqVO) {
        return success(depreciationRecordService.approveDepreciationRecord(createReqVO));
    }
}