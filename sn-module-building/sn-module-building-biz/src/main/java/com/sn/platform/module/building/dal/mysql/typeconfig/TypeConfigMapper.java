package com.sn.platform.module.building.dal.mysql.typeconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.typeconfig.vo.TypeConfigLevelRespVO;
import com.sn.platform.module.building.controller.admin.typeconfig.vo.TypeConfigPageReqVO;
import com.sn.platform.module.building.dal.dataobject.typeconfig.TypeConfigDO;
import feign.Param;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

/**
 * 资产类型信息管理 Mapper
 *
 * @author 顺德农商行
 */
@Mapper
public interface TypeConfigMapper extends BaseMapperX<TypeConfigDO> {

    default PageResult<TypeConfigDO> selectPage(TypeConfigPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TypeConfigDO>()
                .eqIfPresent(TypeConfigDO::getTypeCode, reqVO.getTypeCode())
                .likeIfPresent(TypeConfigDO::getTypeName, reqVO.getTypeName())
                .eqIfPresent(TypeConfigDO::getParentId, reqVO.getParentId())
                .likeIfPresent(TypeConfigDO::getParentName, reqVO.getParentName())
                .eqIfPresent(TypeConfigDO::getSort, reqVO.getSort())
                .eqIfPresent(TypeConfigDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(TypeConfigDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(TypeConfigDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TypeConfigDO::getId));
    }
    default List<TypeConfigDO> selectListByParentId(Collection<Long> parentIds) {
        return selectList(TypeConfigDO::getParentId, parentIds);
    }

    List<TypeConfigLevelRespVO> selectPropertyTypeConfigByParentId(@Param("parentId") Long parentId);
}