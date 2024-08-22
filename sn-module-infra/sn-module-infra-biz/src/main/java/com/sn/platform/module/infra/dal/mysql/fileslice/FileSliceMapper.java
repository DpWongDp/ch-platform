package com.sn.platform.module.infra.dal.mysql.fileslice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.infra.controller.admin.fileslice.vo.FileSliceExportReqVO;
import com.sn.platform.module.infra.controller.admin.fileslice.vo.FileSlicePageReqVO;
import com.sn.platform.module.infra.dal.dataobject.fileslice.FileSliceDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 分片文件 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface FileSliceMapper extends BaseMapperX<FileSliceDO> {

    default PageResult<FileSliceDO> selectPage(FileSlicePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<FileSliceDO>()
                .eqIfPresent(FileSliceDO::getConfigId, reqVO.getConfigId())
                .eqIfPresent(FileSliceDO::getParentKey, reqVO.getParentKey())
                .eqIfPresent(FileSliceDO::getPath, reqVO.getPath())
                .eqIfPresent(FileSliceDO::getUrl, reqVO.getUrl())
                .eqIfPresent(FileSliceDO::getType, reqVO.getType())
                .eqIfPresent(FileSliceDO::getSize, reqVO.getSize())
                .eqIfPresent(FileSliceDO::getPageNum, reqVO.getPageNum())
                .betweenIfPresent(FileSliceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(FileSliceDO::getId));
    }

    default List<FileSliceDO> selectList(FileSliceExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<FileSliceDO>()
                .eqIfPresent(FileSliceDO::getConfigId, reqVO.getConfigId())
                .eqIfPresent(FileSliceDO::getParentKey, reqVO.getParentKey())
                .eqIfPresent(FileSliceDO::getPath, reqVO.getPath())
                .eqIfPresent(FileSliceDO::getUrl, reqVO.getUrl())
                .eqIfPresent(FileSliceDO::getType, reqVO.getType())
                .eqIfPresent(FileSliceDO::getSize, reqVO.getSize())
                .eqIfPresent(FileSliceDO::getPageNum, reqVO.getPageNum())
                .betweenIfPresent(FileSliceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(FileSliceDO::getId));
    }

}
