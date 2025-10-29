package com.sn.platform.module.energy.dal.mysql.location;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.location.vo.LocationListReqVO;
import com.sn.platform.module.energy.controller.admin.location.vo.LocationPageReqVO;
import com.sn.platform.module.energy.dal.dataobject.location.LocationDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 能源区域维度 Mapper
 *
 * @author laona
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
    
    default List<LocationDO> selectList(LocationListReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<LocationDO>()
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

	default LocationDO selectByParentIdAndName(String parentId, String name) {
	    return selectOne(LocationDO::getParentId, parentId, LocationDO::getName, name);
	}

    default List<LocationDO> selectByParentId(String parentId, Long tenantId){
        return selectList(new LambdaQueryWrapperX<LocationDO>()
                .eqIfPresent(LocationDO::getParentId, parentId)
                .eqIfPresent(LocationDO::getTenantId, tenantId));
    }

    default Long selectCountByParentId(String parentId) {
        return selectCount(LocationDO::getParentId, parentId);
    }

    /**
     * 获取所有顶级能源区域列表
     * @return
     */
    default List<LocationDO> selectAllTopLocation() {
        return selectList(new LambdaQueryWrapperX<LocationDO>()
                .eq(LocationDO::getParentId, "0"));
    }
}