package com.sn.platform.module.energy.dal.mysql.targetmanage;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.targetmanage.vo.TargetManageExportReqVO;
import com.sn.platform.module.energy.controller.admin.targetmanage.vo.TargetManagePageReqVO;
import com.sn.platform.module.energy.dal.dataobject.targetmanage.TargetManageDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 能效目标管理 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface TargetManageMapper extends BaseMapperX<TargetManageDO> {

    default PageResult<TargetManageDO> selectPage(TargetManagePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TargetManageDO>()
                .betweenIfPresent(TargetManageDO::getStatisticDate, reqVO.getStatisticDate())
                .eqIfPresent(TargetManageDO::getStatisticType, reqVO.getStatisticType())
                .eqIfPresent(TargetManageDO::getEnergyType, reqVO.getEnergyType())
                .eqIfPresent(TargetManageDO::getLocationId, reqVO.getLocationId())
                .likeIfPresent(TargetManageDO::getLocationName, reqVO.getLocationName())
                .eqIfPresent(TargetManageDO::getDeviceIds, reqVO.getDeviceIds())
                .likeIfPresent(TargetManageDO::getDeviceName, reqVO.getDeviceName())
                .eqIfPresent(TargetManageDO::getPlanConsume, reqVO.getPlanConsume())
                .eqIfPresent(TargetManageDO::getPlanValue, reqVO.getPlanValue())
                .eqIfPresent(TargetManageDO::getPlanUnitConsume, reqVO.getPlanUnitConsume())
                .orderByDesc(TargetManageDO::getId));
    }

    default List<TargetManageDO> selectList(TargetManageExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<TargetManageDO>()
                .betweenIfPresent(TargetManageDO::getStatisticDate, reqVO.getStatisticDate())
                .eqIfPresent(TargetManageDO::getStatisticType, reqVO.getStatisticType())
                .eqIfPresent(TargetManageDO::getEnergyType, reqVO.getEnergyType())
                .eqIfPresent(TargetManageDO::getLocationId, reqVO.getLocationId())
                .likeIfPresent(TargetManageDO::getLocationName, reqVO.getLocationName())
                .eqIfPresent(TargetManageDO::getDeviceIds, reqVO.getDeviceIds())
                .likeIfPresent(TargetManageDO::getDeviceName, reqVO.getDeviceName())
                .eqIfPresent(TargetManageDO::getPlanConsume, reqVO.getPlanConsume())
                .eqIfPresent(TargetManageDO::getPlanValue, reqVO.getPlanValue())
                .eqIfPresent(TargetManageDO::getPlanUnitConsume, reqVO.getPlanUnitConsume())
                .orderByDesc(TargetManageDO::getId));
    }

}
