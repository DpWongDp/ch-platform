package com.sn.platform.module.building.dal.mysql.depreciationscheme;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.depreciationscheme.vo.DepreciationSchemePageReqVO;
import com.sn.platform.module.building.dal.dataobject.depreciationscheme.DepreciationSchemeDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 资产折旧方案 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface DepreciationSchemeMapper extends BaseMapperX<DepreciationSchemeDO> {

    default PageResult<DepreciationSchemeDO> selectPage(DepreciationSchemePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DepreciationSchemeDO>()
                .likeIfPresent(DepreciationSchemeDO::getName, reqVO.getName())
                .eqIfPresent(DepreciationSchemeDO::getFirstTimeDepreciation, reqVO.getFirstTimeDepreciation())
                .eqIfPresent(DepreciationSchemeDO::getRate, reqVO.getRate())
                .likeIfPresent(DepreciationSchemeDO::getCategoryCode, reqVO.getCategoryCode())
                .likeIfPresent(DepreciationSchemeDO::getCategoryName, reqVO.getCategoryName())
                .eqIfPresent(DepreciationSchemeDO::getEnabled, reqVO.getEnabled())
                .betweenIfPresent(DepreciationSchemeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DepreciationSchemeDO::getId));
    }

    default List<DepreciationSchemeDO> selectAllList(DepreciationSchemePageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<DepreciationSchemeDO>()
                .likeIfPresent(DepreciationSchemeDO::getName, reqVO.getName())
                .eqIfPresent(DepreciationSchemeDO::getFirstTimeDepreciation, reqVO.getFirstTimeDepreciation())
                .eqIfPresent(DepreciationSchemeDO::getRate, reqVO.getRate())
                .likeIfPresent(DepreciationSchemeDO::getCategoryCode, reqVO.getCategoryCode())
                .likeIfPresent(DepreciationSchemeDO::getCategoryName, reqVO.getCategoryName())
                .eqIfPresent(DepreciationSchemeDO::getEnabled, reqVO.getEnabled())
                .betweenIfPresent(DepreciationSchemeDO::getCreateTime, reqVO.getCreateTime())
            .orderByDesc(DepreciationSchemeDO::getId));
    }

    List<String> findExistCategoryCode(@Param("categoryCodeList") List<String> categoryCodeList);

}