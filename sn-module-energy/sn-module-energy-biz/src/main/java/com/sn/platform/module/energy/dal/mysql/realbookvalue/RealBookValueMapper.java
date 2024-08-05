package com.sn.platform.module.energy.dal.mysql.realbookvalue;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.realbookvalue.vo.RealBookValueExportReqVO;
import com.sn.platform.module.energy.controller.admin.realbookvalue.vo.RealBookValuePageReqVO;
import com.sn.platform.module.energy.dal.dataobject.realbookvalue.RealBookValueDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 实际产值 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface RealBookValueMapper extends BaseMapperX<RealBookValueDO> {

    default PageResult<RealBookValueDO> selectPage(RealBookValuePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RealBookValueDO>()
                .eqIfPresent(RealBookValueDO::getBookValue, reqVO.getBookValue())
                .betweenIfPresent(RealBookValueDO::getStatisticDate, reqVO.getStatisticDate())
                .eqIfPresent(RealBookValueDO::getRemark, reqVO.getRemark())
                .eqIfPresent(RealBookValueDO::getLocationId, reqVO.getLocationId())
                .likeIfPresent(RealBookValueDO::getLocationName, reqVO.getLocationName())
                .orderByDesc(RealBookValueDO::getId));
    }

    default List<RealBookValueDO> selectList(RealBookValueExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<RealBookValueDO>()
                .eqIfPresent(RealBookValueDO::getBookValue, reqVO.getBookValue())
                .betweenIfPresent(RealBookValueDO::getStatisticDate, reqVO.getStatisticDate())
                .eqIfPresent(RealBookValueDO::getRemark, reqVO.getRemark())
                .eqIfPresent(RealBookValueDO::getLocationId, reqVO.getLocationId())
                .likeIfPresent(RealBookValueDO::getLocationName, reqVO.getLocationName())
                .orderByDesc(RealBookValueDO::getId));
    }

}
