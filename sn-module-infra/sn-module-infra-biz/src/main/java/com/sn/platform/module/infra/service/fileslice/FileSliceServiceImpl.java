package com.sn.platform.module.infra.service.fileslice;

import cn.hutool.core.io.IoUtil;
import cn.hutool.core.io.file.FileNameUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.infra.api.file.dto.FileResultRespVO;
import com.sn.platform.module.infra.controller.admin.fileslice.vo.*;
import com.sn.platform.module.infra.convert.file.FileConvert;
import com.sn.platform.module.infra.convert.fileslice.FileSliceConvert;
import com.sn.platform.module.infra.dal.dataobject.file.FileDO;
import com.sn.platform.module.infra.dal.dataobject.fileslice.FileSliceDO;
import com.sn.platform.module.infra.dal.mysql.file.FileMapper;
import com.sn.platform.module.infra.dal.mysql.fileslice.FileSliceMapper;
import com.sn.platform.module.infra.enums.fileslice.SliceFileTypeEnum;
import com.sn.platform.module.infra.framework.file.core.client.FileClient;
import com.sn.platform.module.infra.framework.file.core.utils.FileTypeUtils;
import com.sn.platform.module.infra.service.file.FileConfigService;
import lombok.SneakyThrows;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.infra.enums.ErrorCodeConstants.FILE_SLICE_NOT_EXISTS;

/**
 * 分片文件 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class FileSliceServiceImpl implements FileSliceService {

    private final FileSliceMapper fileSliceMapper;
    private final FileConfigService fileConfigService;
    private final FileMapper fileMapper;

    public FileSliceServiceImpl(FileSliceMapper fileSliceMapper, FileConfigService fileConfigService, FileMapper fileMapper){

        this.fileSliceMapper = fileSliceMapper;
        this.fileConfigService = fileConfigService;
        this.fileMapper = fileMapper;
    }

    @Override
    public Boolean checkSlice(String sign, String fileSign) {
        FileSliceDO fileSlice = fileSliceMapper.selectOne(Wrappers.<FileSliceDO>lambdaQuery().eq(FileSliceDO::getPath, sign)
                .eq(FileSliceDO::getParentKey, fileSign));
        if(null != fileSlice){
            return true;
        }
        return false;
    }

    @Override
    @SneakyThrows
    public FileResultRespVO mergeSliceFile(FileSliceRespVO vo) {
        // 校验大文件在直接返回
        FileDO file = fileMapper.selectOne(Wrappers.<FileDO>lambdaQuery().eq(FileDO::getSign, vo.getFileSign()));
        if(null != file){
            return FileConvert.INSTANCE.convertResult(file);
        }

        List<FileSliceDO> list = fileSliceMapper.selectList(Wrappers.<FileSliceDO>lambdaQuery()
                .eq(FileSliceDO::getParentKey, vo.getFileSign())
                .orderByAsc(FileSliceDO::getPageNum));
        if(ArrayUtil.isEmpty(list)){
            throw new RuntimeException("分片数据为空，无法合并");
        }
        String path = IdUtil.simpleUUID() + "." + FileNameUtil.extName(vo.getFileName());

        // 合并文件
        FileClient client = fileConfigService.getMasterFileClient();
        Assert.notNull(client, "客户端（master） 不能为空");
        String url = client.mergeSliceFile(list.stream().map(FileSliceDO::getPath).collect(Collectors.toList()), path);

        // 存储到数据库中
        file = new FileDO();
        file.setConfigId(client.getId());
        file.setName(vo.getFileName());
        file.setPath(path);
        file.setType(FileTypeUtils.getMineType(vo.getFileName()));
        file.setUrl(url);
        file.setSize(vo.getTotalChunkSize());
        file.setSign(vo.getFileSign());
        fileMapper.insert(file);
        return FileConvert.INSTANCE.convertResult(file);
    }

    @Override
    @SneakyThrows
    public Boolean createSliceFile(FileSliceRespVO vo) {
        Assert.notNull(vo.getFile(), "分片文件不能为空");
        // 唯一标识
        String path = vo.getChunkFileSign();
        MultipartFile file = vo.getFile();
        FileSliceDO fileSlice = fileSliceMapper.selectOne(Wrappers.<FileSliceDO>lambdaQuery().eq(FileSliceDO::getPath, path)
                .eq(FileSliceDO::getParentKey, vo.getFileSign()));
        if(null != fileSlice){
            return true;
        }

        // 直接上传到文件存储器，目前分片只支持S3
        FileClient client = fileConfigService.getMasterFileClient();
        Assert.notNull(client, "客户端（master） 不能为空");
        String url = client.uploadSlice(IoUtil.readBytes(file.getInputStream()), path, SliceFileTypeEnum.slice.name());

        // 记录数据到数据库
        fileSlice = new FileSliceDO();
        fileSlice.setConfigId(client.getId());
        fileSlice.setParentKey(vo.getFileSign());
        fileSlice.setPath(path);
        fileSlice.setUrl(url);
        fileSlice.setType(SliceFileTypeEnum.slice.name());
        fileSlice.setSize(vo.getChunkSize());
        fileSlice.setPageNum(vo.getChunkNumber());
        fileSliceMapper.insert(fileSlice);
        return true;
    }

    @Override
    public Long createFileSlice(FileSliceCreateReqVO createReqVO) {
        // 插入
        FileSliceDO fileSlice = FileSliceConvert.INSTANCE.convert(createReqVO);
        fileSliceMapper.insert(fileSlice);
        // 返回
        return fileSlice.getId();
    }

    @Override
    public void updateFileSlice(FileSliceUpdateReqVO updateReqVO) {
        // 校验存在
        validateFileSliceExists(updateReqVO.getId());
        // 更新
        FileSliceDO updateObj = FileSliceConvert.INSTANCE.convert(updateReqVO);
        fileSliceMapper.updateById(updateObj);
    }

    @Override
    public void deleteFileSlice(Long id) {
        // 校验存在
        validateFileSliceExists(id);
        // 删除
        fileSliceMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private FileSliceDO validateFileSliceExists(Long id) {
        FileSliceDO result = fileSliceMapper.selectById(id);
        if (result == null) {
            throw exception(FILE_SLICE_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchFileSlice(Set<Long> ids) {
        // 校验存在
        validateFileSliceExists(ids);
        // 删除
        fileSliceMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<FileSliceDO> validateFileSliceExists(Set<Long> ids) {
        List<FileSliceDO> resultList = fileSliceMapper
            .selectList(FileSliceDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(FileSliceDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            FILE_SLICE_NOT_EXISTS.getCode(),
            FILE_SLICE_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public FileSliceDO getFileSlice(Long id) {
        return fileSliceMapper.selectById(id);
    }

    @Override
    public List<FileSliceDO> getFileSliceList(Collection<Long> ids) {
        return fileSliceMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<FileSliceDO> getFileSlicePage(FileSlicePageReqVO pageReqVO) {
        return fileSliceMapper.selectPage(pageReqVO);
    }

    @Override
    public List<FileSliceDO> getFileSliceList(FileSliceExportReqVO exportReqVO) {
        return fileSliceMapper.selectList(exportReqVO);
    }

    @Override
    public List<FileSliceDO> getAllFileSliceList() {
        return fileSliceMapper.selectList(new FileSliceExportReqVO());
    }

}
