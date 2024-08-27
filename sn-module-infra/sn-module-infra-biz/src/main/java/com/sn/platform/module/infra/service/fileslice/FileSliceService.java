package com.sn.platform.module.infra.service.fileslice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.infra.api.file.dto.FileResultRespVO;
import com.sn.platform.module.infra.controller.admin.fileslice.vo.*;
import com.sn.platform.module.infra.dal.dataobject.fileslice.FileSliceDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 分片文件 Service 接口
 *
 * @author 超级管理员
 */
public interface FileSliceService {

    /**
     * 校验分片文件MD5
     * @param sign 分片文件sign
     * @param fileSign 源文件签名
     * @return 结果
     */
    Boolean checkSlice(String sign, String fileSign);

    /**
     * 保存分片文件
     * @param vo 创建信息
     * @return 结果
     */
    Boolean createSliceFile(FileSliceRespVO vo) throws Exception;

    /**
     * 合并分片文件
     * @param vo 合并信息
     * @return 结果
     */
    FileResultRespVO mergeSliceFile(FileSliceRespVO vo) throws Exception;

    /**
     * 创建分片文件
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createFileSlice(@Valid FileSliceCreateReqVO createReqVO);

    /**
     * 更新分片文件
     *
     * @param updateReqVO 更新信息
     */
    void updateFileSlice(@Valid FileSliceUpdateReqVO updateReqVO);

    /**
     * 删除分片文件
     *
     * @param id 编号
     */
    void deleteFileSlice(Long id);

    /**
    * 批量删除分片文件
    * @param ids ids
    */
    void deleteBatchFileSlice(Set<Long> ids);

    /**
     * 获得分片文件
     *
     * @param id 编号
     * @return 分片文件
     */
    FileSliceDO getFileSlice(Long id);

    /**
     * 获得分片文件列表
     *
     * @param ids 编号
     * @return 分片文件列表
     */
    List<FileSliceDO> getFileSliceList(Collection<Long> ids);

    /**
     * 获得分片文件分页
     *
     * @param pageReqVO 分页查询
     * @return 分片文件分页
     */
    PageResult<FileSliceDO> getFileSlicePage(FileSlicePageReqVO pageReqVO);

    /**
     * 获得分片文件列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 分片文件列表
     */
    List<FileSliceDO> getFileSliceList(FileSliceExportReqVO exportReqVO);


    /**
    * 获得所有分片文件列表
    *
    * @return 分片文件列表
    */
    List<FileSliceDO> getAllFileSliceList();

}
