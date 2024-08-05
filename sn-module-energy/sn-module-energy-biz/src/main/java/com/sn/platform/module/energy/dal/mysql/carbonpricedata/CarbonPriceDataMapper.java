package com.sn.platform.module.energy.dal.mysql.carbonpricedata;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.carbonpricedata.vo.CarbonPriceDataExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbonpricedata.vo.CarbonPriceDataPageReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbonpricedata.CarbonPriceDataDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 碳定价数据 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface CarbonPriceDataMapper extends BaseMapperX<CarbonPriceDataDO> {

    default PageResult<CarbonPriceDataDO> selectPage(CarbonPriceDataPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CarbonPriceDataDO>()
                .eqIfPresent(CarbonPriceDataDO::getTradingPlatformId, reqVO.getTradingPlatformId())
                .likeIfPresent(CarbonPriceDataDO::getTradingPlatformName, reqVO.getTradingPlatformName())
                .eqIfPresent(CarbonPriceDataDO::getPrice, reqVO.getPrice())
                .betweenIfPresent(CarbonPriceDataDO::getFixPriceTime, reqVO.getFixPriceTime())
                .eqIfPresent(CarbonPriceDataDO::getUseState, reqVO.getUseState())
                .betweenIfPresent(CarbonPriceDataDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonPriceDataDO::getId));
    }

    default List<CarbonPriceDataDO> selectList(CarbonPriceDataExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<CarbonPriceDataDO>()
                .eqIfPresent(CarbonPriceDataDO::getTradingPlatformId, reqVO.getTradingPlatformId())
                .likeIfPresent(CarbonPriceDataDO::getTradingPlatformName, reqVO.getTradingPlatformName())
                .eqIfPresent(CarbonPriceDataDO::getPrice, reqVO.getPrice())
                .betweenIfPresent(CarbonPriceDataDO::getFixPriceTime, reqVO.getFixPriceTime())
                .eqIfPresent(CarbonPriceDataDO::getUseState, reqVO.getUseState())
                .betweenIfPresent(CarbonPriceDataDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonPriceDataDO::getId));
    }

}
