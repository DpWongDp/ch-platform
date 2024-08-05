package com.sn.platform.module.energy.dal.mysql.carbonneutralizeelectricity;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo.CarbonNeutralizeElectricityExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo.CarbonNeutralizeElectricityPageReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbonneutralizeelectricity.CarbonNeutralizeElectricityDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 碳中和-充电/光伏 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface CarbonNeutralizeElectricityMapper extends BaseMapperX<CarbonNeutralizeElectricityDO> {

    default PageResult<CarbonNeutralizeElectricityDO> selectPage(CarbonNeutralizeElectricityPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CarbonNeutralizeElectricityDO>()
                .eqIfPresent(CarbonNeutralizeElectricityDO::getNeutralizeTradingType, reqVO.getNeutralizeTradingType())
                .betweenIfPresent(CarbonNeutralizeElectricityDO::getCountTime, reqVO.getCountTime())
                .eqIfPresent(CarbonNeutralizeElectricityDO::getElectricityNum, reqVO.getElectricityNum())
                .betweenIfPresent(CarbonNeutralizeElectricityDO::getElectricityTime, reqVO.getElectricityTime())
                .eqIfPresent(CarbonNeutralizeElectricityDO::getCarbonNum, reqVO.getCarbonNum())
                .betweenIfPresent(CarbonNeutralizeElectricityDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonNeutralizeElectricityDO::getId));
    }

    default List<CarbonNeutralizeElectricityDO> selectList(CarbonNeutralizeElectricityExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<CarbonNeutralizeElectricityDO>()
                .eqIfPresent(CarbonNeutralizeElectricityDO::getNeutralizeTradingType, reqVO.getNeutralizeTradingType())
                .betweenIfPresent(CarbonNeutralizeElectricityDO::getCountTime, reqVO.getCountTime())
                .eqIfPresent(CarbonNeutralizeElectricityDO::getElectricityNum, reqVO.getElectricityNum())
                .betweenIfPresent(CarbonNeutralizeElectricityDO::getElectricityTime, reqVO.getElectricityTime())
                .eqIfPresent(CarbonNeutralizeElectricityDO::getCarbonNum, reqVO.getCarbonNum())
                .betweenIfPresent(CarbonNeutralizeElectricityDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonNeutralizeElectricityDO::getId));
    }

}
