package com.sn.platform.module.building.dal.mysql.storeconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.storeconfig.vo.StoreConfigPageReqVO;
import com.sn.platform.module.building.dal.dataobject.storeconfig.StoreConfigDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

/**
 * 仓库信息管理 Mapper
 *
 * @author 顺德农商行
 */
@Mapper
public interface StoreConfigMapper extends BaseMapperX<StoreConfigDO> {

    default PageResult<StoreConfigDO> selectPage(StoreConfigPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StoreConfigDO>()
                .likeIfPresent(StoreConfigDO::getStoreName, reqVO.getStoreName())
                .eqIfPresent(StoreConfigDO::getParentId, reqVO.getParentId())
                .likeIfPresent(StoreConfigDO::getParentName, reqVO.getParentName())
                .likeIfPresent(StoreConfigDO::getSpaceName, reqVO.getSpaceName())
                .eqIfPresent(StoreConfigDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(StoreConfigDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(StoreConfigDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(StoreConfigDO::getLocationId, reqVO.getLocationId())
                .eqIfPresent(StoreConfigDO::getLocationName, reqVO.getLocationName())
                .orderByDesc(StoreConfigDO::getId));
    }
    default List<StoreConfigDO> selectListByParentId(Collection<Long> parentIds) {
        return selectList(StoreConfigDO::getParentId, parentIds);
    }

}