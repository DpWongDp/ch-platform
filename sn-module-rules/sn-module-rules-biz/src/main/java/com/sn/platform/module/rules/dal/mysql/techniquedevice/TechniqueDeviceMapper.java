package com.sn.platform.module.rules.dal.mysql.techniquedevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.rules.controller.admin.techniquedevice.vo.TechniqueDeviceExportReqVO;
import com.sn.platform.module.rules.controller.admin.techniquedevice.vo.TechniqueDevicePageReqVO;
import com.sn.platform.module.rules.dal.dataobject.techniquedevice.TechniqueDeviceDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 生产工艺设备 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface TechniqueDeviceMapper extends BaseMapperX<TechniqueDeviceDO> {

    default PageResult<TechniqueDeviceDO> selectPage(TechniqueDevicePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TechniqueDeviceDO>()
                .eqIfPresent(TechniqueDeviceDO::getPlanDetailCode, reqVO.getPlanDetailCode())
                .likeIfPresent(TechniqueDeviceDO::getPlanDetailName, reqVO.getPlanDetailName())
                .eqIfPresent(TechniqueDeviceDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(TechniqueDeviceDO::getDeviceCode, reqVO.getDeviceCode())
                .likeIfPresent(TechniqueDeviceDO::getCorrelationDeviceName, reqVO.getCorrelationDeviceName())
                .eqIfPresent(TechniqueDeviceDO::getAttributeId, reqVO.getAttributeId())
                .eqIfPresent(TechniqueDeviceDO::getAttributeCode, reqVO.getAttributeCode())
                .likeIfPresent(TechniqueDeviceDO::getAttributeName, reqVO.getAttributeName())
                .eqIfPresent(TechniqueDeviceDO::getDeviceDataType, reqVO.getDeviceDataType())
                .eqIfPresent(TechniqueDeviceDO::getUnit, reqVO.getUnit())
                .eqIfPresent(TechniqueDeviceDO::getAttribute, reqVO.getAttribute())
                .orderByDesc(TechniqueDeviceDO::getId));
    }

    default List<TechniqueDeviceDO> selectList(TechniqueDeviceExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<TechniqueDeviceDO>()
                .eqIfPresent(TechniqueDeviceDO::getPlanDetailCode, reqVO.getPlanDetailCode())
                .likeIfPresent(TechniqueDeviceDO::getPlanDetailName, reqVO.getPlanDetailName())
                .eqIfPresent(TechniqueDeviceDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(TechniqueDeviceDO::getDeviceCode, reqVO.getDeviceCode())
                .likeIfPresent(TechniqueDeviceDO::getCorrelationDeviceName, reqVO.getCorrelationDeviceName())
                .eqIfPresent(TechniqueDeviceDO::getAttributeId, reqVO.getAttributeId())
                .eqIfPresent(TechniqueDeviceDO::getAttributeCode, reqVO.getAttributeCode())
                .likeIfPresent(TechniqueDeviceDO::getAttributeName, reqVO.getAttributeName())
                .eqIfPresent(TechniqueDeviceDO::getDeviceDataType, reqVO.getDeviceDataType())
                .eqIfPresent(TechniqueDeviceDO::getUnit, reqVO.getUnit())
                .eqIfPresent(TechniqueDeviceDO::getAttribute, reqVO.getAttribute())
                .orderByDesc(TechniqueDeviceDO::getId));
    }

}
