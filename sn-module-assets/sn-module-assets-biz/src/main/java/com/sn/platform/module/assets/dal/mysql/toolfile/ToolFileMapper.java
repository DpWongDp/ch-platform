package com.sn.platform.module.assets.dal.mysql.toolfile;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.toolfile.vo.ToolFileExportReqVO;
import com.sn.platform.module.assets.controller.admin.toolfile.vo.ToolFilePageReqVO;
import com.sn.platform.module.assets.dal.dataobject.toolfile.ToolFileDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 计量工具设备资料 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface ToolFileMapper extends BaseMapperX<ToolFileDO> {

    default PageResult<ToolFileDO> selectPage(ToolFilePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ToolFileDO>()
                .eqIfPresent(ToolFileDO::getMeteringToolId, reqVO.getMeteringToolId())
                .likeIfPresent(ToolFileDO::getFileName, reqVO.getFileName())
                .eqIfPresent(ToolFileDO::getFileId, reqVO.getFileId())
                .orderByDesc(ToolFileDO::getId));
    }

    default List<ToolFileDO> selectList(ToolFileExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ToolFileDO>()
                .eqIfPresent(ToolFileDO::getMeteringToolId, reqVO.getMeteringToolId())
                .likeIfPresent(ToolFileDO::getFileName, reqVO.getFileName())
                .eqIfPresent(ToolFileDO::getFileId, reqVO.getFileId())
                .orderByDesc(ToolFileDO::getId));
    }

}
