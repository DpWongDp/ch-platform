package com.sn.platform.module.building.dal.mysql.metadatashow;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.metadatashow.vo.MetadataShowPageReqVO;
import com.sn.platform.module.building.dal.dataobject.metadatashow.MetadataShowDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 信息发布节目 Mapper
 *
 * @author laona
 * @date 2024年12月16日
 */
@Mapper
public interface MetadataShowMapper extends BaseMapperX<MetadataShowDO> {

    default PageResult<MetadataShowDO> selectPage(MetadataShowPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MetadataShowDO>()
                .likeIfPresent(MetadataShowDO::getName, reqVO.getName())
                .eqIfPresent(MetadataShowDO::getType, reqVO.getType())
                .eqIfPresent(MetadataShowDO::getDataState, reqVO.getDataState())
                .eqIfPresent(MetadataShowDO::getReplicatedState, reqVO.getReplicatedState())
                .eqIfPresent(MetadataShowDO::getPlaying, reqVO.getPlaying())
                .eqIfPresent(MetadataShowDO::getCover, reqVO.getCover())
                .eqIfPresent(MetadataShowDO::getTerminalSns, reqVO.getTerminalSns())
                .eqIfPresent(MetadataShowDO::getDeviceNames, reqVO.getDeviceNames())
                .betweenIfPresent(MetadataShowDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(MetadataShowDO::getUpdateTime));
    }

    default List<MetadataShowDO> selectAllList(MetadataShowPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<MetadataShowDO>()
                .likeIfPresent(MetadataShowDO::getName, reqVO.getName())
                .eqIfPresent(MetadataShowDO::getType, reqVO.getType())
                .eqIfPresent(MetadataShowDO::getDataState, reqVO.getDataState())
                .eqIfPresent(MetadataShowDO::getReplicatedState, reqVO.getReplicatedState())
                .eqIfPresent(MetadataShowDO::getPlaying, reqVO.getPlaying())
                .eqIfPresent(MetadataShowDO::getCover, reqVO.getCover())
                .eqIfPresent(MetadataShowDO::getTerminalSns, reqVO.getTerminalSns())
                .eqIfPresent(MetadataShowDO::getDeviceNames, reqVO.getDeviceNames())
                .betweenIfPresent(MetadataShowDO::getCreateTime, reqVO.getCreateTime())
            .orderByDesc(MetadataShowDO::getUpdateTime));
    }

}