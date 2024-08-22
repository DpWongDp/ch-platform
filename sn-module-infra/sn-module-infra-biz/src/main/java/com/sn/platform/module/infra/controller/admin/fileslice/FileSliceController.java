package com.sn.platform.module.infra.controller.admin.fileslice;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.infra.api.file.dto.FileResultRespVO;
import com.sn.platform.module.infra.controller.admin.fileslice.vo.FileSlicePageReqVO;
import com.sn.platform.module.infra.controller.admin.fileslice.vo.FileSliceRespVO;
import com.sn.platform.module.infra.convert.fileslice.FileSliceConvert;
import com.sn.platform.module.infra.dal.dataobject.fileslice.FileSliceDO;
import com.sn.platform.module.infra.service.file.FileService;
import com.sn.platform.module.infra.service.fileslice.FileSliceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 分片文件")
@RestController
@RequestMapping("/infra/file-slice")
@Validated
public class FileSliceController {

    private final FileSliceService fileSliceService;
    private final FileService fileService;

    public FileSliceController(FileSliceService fileSliceService, FileService fileService){
        this.fileSliceService = fileSliceService;
        this.fileService = fileService;
    }

    @PostMapping("/upload-slice")
    @Operation(summary = "上传分片文件")
    public CommonResult<Boolean> uploadSliceFile(@Valid FileSliceRespVO vo) throws Exception{
        return success(fileSliceService.createSliceFile(vo));
    }

    @GetMapping("/checkFileMd5")
    @Operation(summary = "校验文件MD5", description = "校验文件MD5,数据库中存在则直接返回文件信息")
    @Parameter(name = "md5", description = "MD5值", required = true)
    public CommonResult<FileResultRespVO> checkFileMd5(@RequestParam("md5") String md5){
        return success(fileService.getFileByMd5(md5));
    }

    @GetMapping("/check-slice")
    @Parameters({
            @Parameter(name = "sign", description = "分片文件签名"),
            @Parameter(name = "fileSign", description = "源文件签名"),
    })
    @Operation(summary = "校验分片文件MD5", description = "校验分片文件MD5,数据库中存在则直接返回文件信息")
    public CommonResult<Boolean> checkSlice(@RequestParam("sign") String sign,@RequestParam("fileSign") String fileSign){
        return success(fileSliceService.checkSlice(sign, fileSign));
    }

    @PostMapping("/merge-slice")
    @Operation(summary = "合并分片文件")
    public CommonResult<FileResultRespVO> mergeSliceFile(@RequestBody FileSliceRespVO vo) throws Exception{
        return success(fileSliceService.mergeSliceFile(vo));
    }

    @GetMapping("/get")
    @Operation(summary = "获得分片文件")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<FileSliceRespVO> getFileSlice(@RequestParam("id") Long id) {
        FileSliceDO fileSlice = fileSliceService.getFileSlice(id);
        return success(FileSliceConvert.INSTANCE.convert(fileSlice));
    }

    @GetMapping("/page")
    @Operation(summary = "获得分片文件分页")
    public CommonResult<PageResult<FileSliceRespVO>> getFileSlicePage(@Valid FileSlicePageReqVO pageVO) {
        PageResult<FileSliceDO> pageResult = fileSliceService.getFileSlicePage(pageVO);
        return success(FileSliceConvert.INSTANCE.convertPage(pageResult));
    }

}
