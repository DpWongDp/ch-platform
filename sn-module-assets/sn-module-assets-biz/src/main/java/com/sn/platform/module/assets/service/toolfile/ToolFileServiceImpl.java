package com.sn.platform.module.assets.service.toolfile;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.toolfile.vo.*;
import com.sn.platform.module.assets.convert.toolfile.ToolFileConvert;
import com.sn.platform.module.assets.dal.dataobject.toolfile.ToolFileDO;
import com.sn.platform.module.assets.dal.mysql.toolfile.ToolFileMapper;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.infra.api.file.dto.FileResultRespVO;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.TOOL_FILE_NOT_EXISTS;

/**
 * 计量工具设备资料 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class ToolFileServiceImpl implements ToolFileService {

    @Resource
    private ToolFileMapper toolFileMapper;
    @Resource
    private FileApi fileApi;

    @Override
    public Long createToolFile(ToolFileCreateReqVO createReqVO) {
        // 插入
        ToolFileDO toolFile = ToolFileConvert.INSTANCE.convert(createReqVO);
        toolFileMapper.insert(toolFile);
        // 返回
        return toolFile.getId();
    }

    @Override
    public void updateToolFile(ToolFileUpdateReqVO updateReqVO) {
        // 校验存在
        validateToolFileExists(updateReqVO.getId());
        // 更新
        ToolFileDO updateObj = ToolFileConvert.INSTANCE.convert(updateReqVO);
        toolFileMapper.updateById(updateObj);
    }

    @Override
    public void deleteToolFile(Long id) {
        // 校验存在
        validateToolFileExists(id);
        // 删除
        toolFileMapper.deleteById(id);
    }

    private void validateToolFileExists(Long id) {
        if (toolFileMapper.selectById(id) == null) {
            throw exception(TOOL_FILE_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchToolFile(Set<Long> ids) {
        // 校验存在
        validateToolFileExists(ids);
        // 删除
        toolFileMapper.deleteBatchIds(ids);
    }

    private void validateToolFileExists(Set<Long> ids) {
        Set<Long> idResult = toolFileMapper
            .selectList(ToolFileDO::getId, ids)
            .stream()
            .map(ToolFileDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            TOOL_FILE_NOT_EXISTS.getCode(),
            TOOL_FILE_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public ToolFileDO getToolFile(Long id) {
        return toolFileMapper.selectById(id);
    }

    @Override
    public List<ToolFileRespVO> getToolFileList(Collection<Long> ids) {
        List<ToolFileDO> list = toolFileMapper.selectBatchIds(ids);
        List<ToolFileRespVO> toolFileList = ToolFileConvert.INSTANCE.convertList(list);
        for(ToolFileRespVO vo : toolFileList){
            CommonResult<FileResultRespVO> result = fileApi.getFileById(vo.getFileId());
            result.checkError();
            vo.setUploader(result.getData().getCreator());
            vo.setUploadTime(result.getData().getCreateTime());
            vo.setSize(result.getData().getSize());
        }
        return toolFileList;
    }

    @Override
    public PageResult<ToolFileDO> getToolFilePage(ToolFilePageReqVO pageReqVO) {
        return toolFileMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ToolFileDO> getToolFileList(ToolFileExportReqVO exportReqVO) {
        return toolFileMapper.selectList(exportReqVO);
    }

}
