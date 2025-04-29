package com.sn.platform.module.building.dal.mysql.rcategoryconfig;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.rcategoryconfig.vo.RcategoryConfigPageReqVO;
import com.sn.platform.module.building.dal.dataobject.rcategoryconfig.RcategoryConfigDO;
import org.apache.commons.lang.StringUtils;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 资产品类管理 Mapper
 *
 * @author 顺德农商行
 */
@Mapper
public interface RcategoryConfigMapper extends BaseMapperX<RcategoryConfigDO> {

    default PageResult<RcategoryConfigDO> selectPage(RcategoryConfigPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RcategoryConfigDO>()
                .eqIfPresent(RcategoryConfigDO::getRcategoryCode, reqVO.getRcategoryCode())
                .likeIfPresent(RcategoryConfigDO::getRcategoryName, reqVO.getRcategoryName())
                .likeIfPresent(RcategoryConfigDO::getPropertyName, reqVO.getPropertyName())
                .eqIfPresent(RcategoryConfigDO::getTypeId, reqVO.getTypeId())
                .likeIfPresent(RcategoryConfigDO::getBrand, reqVO.getBrand())
                .likeIfPresent(RcategoryConfigDO::getSpecificationModel, reqVO.getSpecificationModel())
                .eqIfPresent(RcategoryConfigDO::getInventoryUpLimit, reqVO.getInventoryUpLimit())
                .eqIfPresent(RcategoryConfigDO::getInventoryLowerLimit, reqVO.getInventoryLowerLimit())
                .eqIfPresent(RcategoryConfigDO::getUnit, reqVO.getUnit())
                .eqIfPresent(RcategoryConfigDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(RcategoryConfigDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(RcategoryConfigDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RcategoryConfigDO::getId));
    }

    default List<RcategoryConfigDO> selectListByReqVO(RcategoryConfigPageReqVO reqVO) {
        LambdaQueryWrapper<RcategoryConfigDO> lqw = Wrappers.lambdaQuery();
        if (StringUtils.isNotEmpty(reqVO.getRcategoryCode())) {
            lqw.eq(true, RcategoryConfigDO::getRcategoryCode, reqVO.getRcategoryCode());
        }
        if (StringUtils.isNotEmpty(reqVO.getPropertyName())) {
            lqw.eq(true, RcategoryConfigDO::getPropertyName, reqVO.getPropertyName());
        }
        if (reqVO.getTypeId() != null) {
            lqw.eq(true, RcategoryConfigDO::getTypeId, reqVO.getTypeId());
        }
        return selectList(lqw);
    }

    default List<RcategoryConfigDO> selectAllList(RcategoryConfigPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<RcategoryConfigDO>()
                .eqIfPresent(RcategoryConfigDO::getRcategoryCode, reqVO.getRcategoryCode())
                .likeIfPresent(RcategoryConfigDO::getRcategoryName, reqVO.getRcategoryName())
                .likeIfPresent(RcategoryConfigDO::getPropertyName, reqVO.getPropertyName())
                .eqIfPresent(RcategoryConfigDO::getTypeId, reqVO.getTypeId())
                .likeIfPresent(RcategoryConfigDO::getTypeName, reqVO.getTypeName())
                .eqIfPresent(RcategoryConfigDO::getBrand, reqVO.getBrand())
                .eqIfPresent(RcategoryConfigDO::getSpecificationModel, reqVO.getSpecificationModel())
                .eqIfPresent(RcategoryConfigDO::getInventoryUpLimit, reqVO.getInventoryUpLimit())
                .eqIfPresent(RcategoryConfigDO::getInventoryLowerLimit, reqVO.getInventoryLowerLimit())
                .eqIfPresent(RcategoryConfigDO::getUnit, reqVO.getUnit())
                .eqIfPresent(RcategoryConfigDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(RcategoryConfigDO::getStatus, reqVO.getStatus())
                .eqIfPresent(RcategoryConfigDO::getHasDepreciationScheme,reqVO.getHasDepreciationScheme())
                .betweenIfPresent(RcategoryConfigDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RcategoryConfigDO::getId));
    }

    List<Long> selectListByTypeParentId(@Param("parentId") Long parentId);
}