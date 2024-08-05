package com.sn.platform.module.risk.controller.admin.casualphoto;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.risk.controller.admin.casualphoto.vo.*;
import com.sn.platform.module.risk.convert.casualphoto.CasualPhotoConvert;
import com.sn.platform.module.risk.dal.dataobject.casualphoto.CasualPhotoDO;
import com.sn.platform.module.risk.service.casualphoto.CasualPhotoService;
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

@Tag(name = "管理后台 - 随手拍")
@RestController
@RequestMapping("/risk/casual-photo")
@Validated
public class CasualPhotoController {

    @Resource
    private CasualPhotoService casualPhotoService;

    @PostMapping("/create")
    @Operation(summary = "创建随手拍")
    @PreAuthorize("@ss.hasPermission('risk:casual-photo:create')")
    public CommonResult<Long> createCasualPhoto(@Valid @RequestBody CasualPhotoCreateReqVO createReqVO) {
        return success(casualPhotoService.createCasualPhoto(createReqVO));
    }
    
    @PostMapping("/refute/{id}")
    @Operation(summary = "驳回随手拍(第一步)")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:casual-photo:update')")
    public CommonResult<Boolean> refuteCasualPhoto(@Valid @PathVariable("id") Long id) {
        return success(casualPhotoService.refuteCasualPhoto(id));
    }
    
    @PostMapping("/dispatcher")
    @Operation(summary = "派单随手拍(第一步)")
    @PreAuthorize("@ss.hasPermission('risk:casual-photo:update')")
    public CommonResult<Boolean> dispatcherCasualPhoto(@Valid @RequestBody CasualPhotoUpdateReqVO updateReqVO) {
        return success(casualPhotoService.dispatcherCasualPhoto(updateReqVO));
    }

    @PostMapping("/approve")
    @Operation(summary = "通过随手拍审核")
    @PreAuthorize("@ss.hasPermission('risk:casual-photo:update')")
    public CommonResult<Boolean> approveCasualPhoto(@Valid @RequestBody CasualPhotoUpdateReqVO updateReqVO) {
        return success(casualPhotoService.approveCasualPhoto(updateReqVO));
    }

    @PostMapping("/reject")
    @Operation(summary = "拒绝随手拍审核")
    @PreAuthorize("@ss.hasPermission('risk:casual-photo:update')")
    public CommonResult<Boolean> rejectCasualPhoto(@Valid @RequestBody CasualPhotoUpdateReqVO updateReqVO) {
        return success(casualPhotoService.rejectCasualPhoto(updateReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新随手拍")
    @PreAuthorize("@ss.hasPermission('risk:casual-photo:update')")
    public CommonResult<Boolean> updateCasualPhoto(@Valid @RequestBody CasualPhotoUpdateReqVO updateReqVO) {
        casualPhotoService.updateCasualPhoto(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除随手拍")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:casual-photo:delete')")
    public CommonResult<Boolean> deleteCasualPhoto(@RequestParam("id") Long id) {
        casualPhotoService.deleteCasualPhoto(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得随手拍")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('risk:casual-photo:query')")
    public CommonResult<CasualPhotoRespVO> getCasualPhoto(@RequestParam("id") Long id) {
        CasualPhotoDO casualPhoto = casualPhotoService.getCasualPhoto(id);
        return success(CasualPhotoConvert.INSTANCE.convert(casualPhoto));
    }

    @GetMapping("/list")
    @Operation(summary = "获得随手拍列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('risk:casual-photo:query')")
    public CommonResult<List<CasualPhotoRespVO>> getCasualPhotoList(@RequestParam("ids") Collection<Long> ids) {
        List<CasualPhotoDO> list = casualPhotoService.getCasualPhotoList(ids);
        return success(CasualPhotoConvert.INSTANCE.convertList(list));
    }

    @PostMapping("/page")
    @Operation(summary = "获得随手拍分页")
    @PreAuthorize("@ss.hasPermission('risk:casual-photo:query')")
    public CommonResult<PageResult<CasualPhotoRespVO>> getCasualPhotoPage(
            @RequestBody @Valid CasualPhotoPageReqVO pageVO) {
        PageResult<CasualPhotoDO> pageResult = casualPhotoService.getCasualPhotoPage(pageVO);
        return success(CasualPhotoConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出随手拍 Excel")
    @PreAuthorize("@ss.hasPermission('risk:casual-photo:export')")
    @OperateLog(type = EXPORT)
    public void exportCasualPhotoExcel(@Valid CasualPhotoExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<CasualPhotoDO> list = casualPhotoService.getCasualPhotoList(exportReqVO);
        // 导出 Excel
        List<CasualPhotoExcelVO> datas = CasualPhotoConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "随手拍.xls", "数据", CasualPhotoExcelVO.class, datas);
    }

}
