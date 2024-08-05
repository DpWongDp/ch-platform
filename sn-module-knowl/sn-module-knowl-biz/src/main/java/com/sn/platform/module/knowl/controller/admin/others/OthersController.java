package com.sn.platform.module.knowl.controller.admin.others;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.knowl.controller.admin.others.vo.*;
import com.sn.platform.module.knowl.convert.others.OthersConvert;
import com.sn.platform.module.knowl.dal.dataobject.others.OthersDO;
import com.sn.platform.module.knowl.service.others.OthersService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 安全知识其他库")
@RestController
@RequestMapping("/knowl/others")
@Validated
public class OthersController {

    @Resource
    private OthersService othersService;

    @PostMapping("/upload-others-file")
    @Operation(summary = "上传知识库其他库文件")
    public CommonResult<String> uploadLawsFile(@NotNull(message = "文件附件不能为空") MultipartFile file) throws IOException {
        return success(othersService.uploadLawsFile(file));
    }

    @PostMapping("/create")
    @Operation(summary = "创建安全知识其他库")
    public CommonResult<Long> createOthers(@Valid @RequestBody OthersCreateReqVO createReqVO) {
        return success(othersService.createOthers(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新安全知识其他库")
    public CommonResult<Boolean> updateOthers(@Valid @RequestBody OthersUpdateReqVO updateReqVO) {
        othersService.updateOthers(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除安全知识其他库")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteOthers(@RequestParam("id") Long id) {
        othersService.deleteOthers(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量安全知识其他库")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchOthers(@RequestParam("ids") Set<Long> ids) {
        othersService.deleteBatchOthers(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得安全知识其他库")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<OthersRespVO> getOthers(@RequestParam("id") Long id) {
        OthersDO others = othersService.getOthers(id);
        return success(OthersConvert.INSTANCE.convert(others));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有安全知识其他库")
    public CommonResult<List<OthersRespVO>> getAllOthers() {
        List<OthersDO> list = othersService.getAllOthersList();
        return success(OthersConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得安全知识其他库列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<OthersRespVO>> getOthersList(@RequestParam("ids") Collection<Long> ids) {
        List<OthersDO> list = othersService.getOthersList(ids);
        return success(OthersConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得安全知识其他库分页")
    public CommonResult<PageResult<OthersRespVO>> getOthersPage(@Valid OthersPageReqVO pageVO) {
        PageResult<OthersDO> pageResult = othersService.getOthersPage(pageVO);
        return success(OthersConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出安全知识其他库 Excel")
    @OperateLog(type = EXPORT)
    public void exportOthersExcel(@Valid OthersExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<OthersDO> list = othersService.getOthersList(exportReqVO);
        // 导出 Excel
        List<OthersExcelVO> datas = OthersConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "安全知识其他库.xls", "数据", OthersExcelVO.class, datas);
    }

}
