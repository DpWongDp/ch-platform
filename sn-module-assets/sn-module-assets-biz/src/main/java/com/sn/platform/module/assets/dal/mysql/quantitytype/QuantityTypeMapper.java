package com.sn.platform.module.assets.dal.mysql.quantitytype;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.quantitytype.vo.QuantityTypeExportReqVO;
import com.sn.platform.module.assets.controller.admin.quantitytype.vo.QuantityTypePageReqVO;
import com.sn.platform.module.assets.dal.dataobject.quantitytype.QuantityTypeDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 物量类型宏观 Mapper
 *
 * @author ZhangHH
 */
@Mapper
public interface QuantityTypeMapper extends BaseMapperX<QuantityTypeDO> {

    default PageResult<QuantityTypeDO> selectPage(QuantityTypePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<QuantityTypeDO>()
                .eqIfPresent(QuantityTypeDO::getVolume, reqVO.getVolume())
                .eqIfPresent(QuantityTypeDO::getVolumeUnit, reqVO.getVolumeUnit())
                .eqIfPresent(QuantityTypeDO::getVolumeType, reqVO.getVolumeType())
                .betweenIfPresent(QuantityTypeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(QuantityTypeDO::getId));
    }

    default List<QuantityTypeDO> selectList(QuantityTypeExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<QuantityTypeDO>()
                .eqIfPresent(QuantityTypeDO::getVolume, reqVO.getVolume())
                .eqIfPresent(QuantityTypeDO::getVolumeUnit, reqVO.getVolumeUnit())
                .eqIfPresent(QuantityTypeDO::getVolumeType, reqVO.getVolumeType())
                .betweenIfPresent(QuantityTypeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(QuantityTypeDO::getId));
    }

}
