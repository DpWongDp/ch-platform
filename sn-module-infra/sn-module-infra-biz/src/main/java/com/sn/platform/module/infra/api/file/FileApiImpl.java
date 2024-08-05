package com.sn.platform.module.infra.api.file;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.infra.api.file.dto.FileCreateReqDTO;
import com.sn.platform.module.infra.api.file.dto.FileResultRespVO;
import com.sn.platform.module.infra.service.file.FileService;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class FileApiImpl implements FileApi {

    @Resource
    private FileService fileService;

    @Override
    public CommonResult<String> createFile(FileCreateReqDTO createReqDTO) {
        return success(fileService.createFile(createReqDTO.getName(), createReqDTO.getPath(),
                createReqDTO.getContent()));
    }

    @Override
    public CommonResult<FileResultRespVO> createFiles(FileCreateReqDTO createReqDTO) {
        return success(fileService.createFiles(createReqDTO.getName(), createReqDTO.getPath(),
                createReqDTO.getContent()));
    }

    @Override
    public CommonResult<List<FileResultRespVO>> getFileData(String ids) {
        return success(fileService.getFileListByids(ids));
    }

    @Override
    public CommonResult<byte[]> getByteByUrl(String url) throws Exception {
        return success(fileService.getFileContentByPath( url));
    }

    @Override
    public CommonResult<FileResultRespVO> getFileById(Long fileId) {
        return success(fileService.getFileById(fileId));
    }

    @Override
    public CommonResult<byte[]> getByteByName(String name) throws Exception {
        return success(fileService.getFileContentByOrPath( name));
    }
    @Override
    public CommonResult<FileResultRespVO> createFilesOrigin(FileCreateReqDTO createReqDTO) {
        return success(fileService.createFilesOrigin(createReqDTO.getName(), createReqDTO.getPath(),
                createReqDTO.getContent()));
    }
    @Override
    public CommonResult<Boolean> deleteByName(String name) throws Exception {
        fileService.deleteByName(name);
        return success(true);
    }

    @Override
    public CommonResult<String> getUrlByPath(String path){
        String urlByPath = fileService.getUrlByPath(path);
        return success(urlByPath);
    }
}
