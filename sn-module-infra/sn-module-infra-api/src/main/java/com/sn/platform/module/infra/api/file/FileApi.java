package com.sn.platform.module.infra.api.file;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.infra.api.file.dto.FileCreateReqDTO;
import com.sn.platform.module.infra.api.file.dto.FileResultRespVO;
import com.sn.platform.module.infra.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = ApiConstants.NAME) // TODO 芋艿：fallbackFactory =
@Tag(name = "RPC 服务 - 文件")
public interface FileApi {

    String PREFIX = ApiConstants.PREFIX + "/file";

    /**
     * 保存文件，并返回文件的访问路径
     *
     * @param content 文件内容
     * @return 文件路径
     */
    default String createFile(byte[] content) {
        return createFile(null, null, content);
    }

    /**
     * 保存文件，并返回文件的访问路径
     *
     * @param path 文件路径
     * @param content 文件内容
     * @return 文件路径
     */
    default String createFile(String path, byte[] content) {
        return createFile(null, path, content);
    }

    /**
     * 保存文件，并返回文件的访问路径
     *
     * @param name 原文件名称
     * @param path 文件路径
     * @param content 文件内容
     * @return 文件路径
     */
    default String createFile(@RequestParam("name") String name,
                              @RequestParam("path") String path,
                              @RequestParam("content") byte[] content) {
        return createFile(new FileCreateReqDTO().setName(name).setPath(path).setContent(content)).getCheckedData();
    }

    @PostMapping(PREFIX + "/create")
    @Operation(summary = "保存文件，并返回文件的访问路径")
    CommonResult<String> createFile(@Valid @RequestBody FileCreateReqDTO createReqDTO);


    @PostMapping(PREFIX + "/getByteByUrl")
    @Operation(summary = "根据路径返回文件byte")
    CommonResult<byte[]> getByteByUrl(@Valid @RequestBody String url) throws Exception;

    @PostMapping(PREFIX + "/createFile")
    @Operation(summary = "保存文件，并返回文件的基本信息")
    CommonResult<FileResultRespVO> createFiles(@Valid @RequestBody FileCreateReqDTO createReqDTO);

    @GetMapping(PREFIX + "/get")
    @Operation(summary = "根据ids获得多个文件的基本信息")
    @Parameters({
            @Parameter(name = "ids", description = "文件ids", example = "1,2", required = true)
    })
    CommonResult<List<FileResultRespVO>> getFileData(@RequestParam("ids") String ids);

    @GetMapping(PREFIX + "/get/file-info")
    @Operation(summary = "根据id获得文件的基本信息")
    @Parameters({
            @Parameter(name = "id", description = "文件id", example = "1", required = true)
    })
    CommonResult<FileResultRespVO> getFileById(@RequestParam("id") Long id);

    @PostMapping(PREFIX + "/getByteByName")
    @Operation(summary = "根据路径返回文件byte")
    CommonResult<byte[]> getByteByName(@Valid @RequestBody String name) throws Exception;

    @PostMapping(PREFIX + "/createFilesOrigin")
    @Operation(summary = "保存文件，并返回文件的基本信息")
    CommonResult<FileResultRespVO> createFilesOrigin(@Valid @RequestBody FileCreateReqDTO createReqDTO);

    @PostMapping(PREFIX + "/deleteByName")
    @Operation(summary = "删除文件")
    CommonResult<Boolean> deleteByName(@RequestParam("name") String name) throws Exception;

    @PostMapping(PREFIX + "/getUrlByPath")
    @Operation(summary = "根据路径返回文件Url")
    CommonResult<String> getUrlByPath(@Valid @RequestBody String path);
}
