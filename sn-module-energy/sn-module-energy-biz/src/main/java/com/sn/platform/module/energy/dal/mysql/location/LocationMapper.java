package com.sn.platform.module.energy.dal.mysql.location;

import java.util.*;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.energy.dal.dataobject.location.LocationDO;
import org.apache.ibatis.annotations.Mapper;
import com.sn.platform.module.energy.controller.admin.location.vo.*;

/**
 * 能源区域维度 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface LocationMapper extends BaseMapperX<LocationDO> {

    default PageResult<LocationDO> selectPage(LocationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LocationDO>()
                .likeIfPresent(LocationDO::getName, reqVO.getName())
                .eqIfPresent(LocationDO::getSort, reqVO.getSort())
                .eqIfPresent(LocationDO::getParentId, reqVO.getParentId())
                .betweenIfPresent(LocationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(LocationDO::getId));
    }

    default List<LocationDO> selectAllList(LocationPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<LocationDO>()
                .likeIfPresent(LocationDO::getName, reqVO.getName())
                .eqIfPresent(LocationDO::getSort, reqVO.getSort())
                .eqIfPresent(LocationDO::getParentId, reqVO.getParentId())
                .betweenIfPresent(LocationDO::getCreateTime, reqVO.getCreateTime())
            .orderByDesc(LocationDO::getId));
    }

}