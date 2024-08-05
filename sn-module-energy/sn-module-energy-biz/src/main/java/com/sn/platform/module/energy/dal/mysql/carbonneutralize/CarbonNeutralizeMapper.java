package com.sn.platform.module.energy.dal.mysql.carbonneutralize;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.carbonneutralize.vo.CarbonNeutralizeExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralize.vo.CarbonNeutralizePageReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbonneutralize.CarbonNeutralizeDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 碳中和 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface CarbonNeutralizeMapper extends BaseMapperX<CarbonNeutralizeDO> {

    default PageResult<CarbonNeutralizeDO> selectPage(CarbonNeutralizePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CarbonNeutralizeDO>()
                .eqIfPresent(CarbonNeutralizeDO::getNeutralizeTradingType, reqVO.getNeutralizeTradingType())
                .betweenIfPresent(CarbonNeutralizeDO::getTradingTime, reqVO.getTradingTime())
                .betweenIfPresent(CarbonNeutralizeDO::getEffectiveTime, reqVO.getEffectiveTime())
                .eqIfPresent(CarbonNeutralizeDO::getTradingPlatformId, reqVO.getTradingPlatformId())
                .likeIfPresent(CarbonNeutralizeDO::getTradingPlatformName, reqVO.getTradingPlatformName())
                .eqIfPresent(CarbonNeutralizeDO::getTradingCode, reqVO.getTradingCode())
                .eqIfPresent(CarbonNeutralizeDO::getTradingType, reqVO.getTradingType())
                .eqIfPresent(CarbonNeutralizeDO::getTradingWay, reqVO.getTradingWay())
                .eqIfPresent(CarbonNeutralizeDO::getTradingProof, reqVO.getTradingProof())
                .eqIfPresent(CarbonNeutralizeDO::getCertificateCode, reqVO.getCertificateCode())
                .eqIfPresent(CarbonNeutralizeDO::getBuyerType, reqVO.getBuyerType())
                .eqIfPresent(CarbonNeutralizeDO::getCarbon, reqVO.getCarbon())
                .eqIfPresent(CarbonNeutralizeDO::getElectricityType, reqVO.getElectricityType())
                .betweenIfPresent(CarbonNeutralizeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonNeutralizeDO::getId));
    }

    default List<CarbonNeutralizeDO> selectList(CarbonNeutralizeExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<CarbonNeutralizeDO>()
                .eqIfPresent(CarbonNeutralizeDO::getNeutralizeTradingType, reqVO.getNeutralizeTradingType())
                .betweenIfPresent(CarbonNeutralizeDO::getTradingTime, reqVO.getTradingTime())
                .betweenIfPresent(CarbonNeutralizeDO::getEffectiveTime, reqVO.getEffectiveTime())
                .eqIfPresent(CarbonNeutralizeDO::getTradingPlatformId, reqVO.getTradingPlatformId())
                .likeIfPresent(CarbonNeutralizeDO::getTradingPlatformName, reqVO.getTradingPlatformName())
                .eqIfPresent(CarbonNeutralizeDO::getTradingCode, reqVO.getTradingCode())
                .eqIfPresent(CarbonNeutralizeDO::getTradingType, reqVO.getTradingType())
                .eqIfPresent(CarbonNeutralizeDO::getTradingWay, reqVO.getTradingWay())
                .eqIfPresent(CarbonNeutralizeDO::getTradingProof, reqVO.getTradingProof())
                .eqIfPresent(CarbonNeutralizeDO::getCertificateCode, reqVO.getCertificateCode())
                .eqIfPresent(CarbonNeutralizeDO::getBuyerType, reqVO.getBuyerType())
                .eqIfPresent(CarbonNeutralizeDO::getCarbon, reqVO.getCarbon())
                .betweenIfPresent(CarbonNeutralizeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonNeutralizeDO::getId));
    }

}
