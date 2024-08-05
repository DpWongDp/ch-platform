package com.sn.platform.module.energy.dal.mysql.warningconfigdevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.warningconfigdevice.vo.WarningConfigDeviceExportReqVO;
import com.sn.platform.module.energy.controller.admin.warningconfigdevice.vo.WarningConfigDevicePageReqVO;
import com.sn.platform.module.energy.dal.dataobject.warningconfigdevice.WarningConfigDeviceDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 用能预警配置设备关联 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface WarningConfigDeviceMapper extends BaseMapperX<WarningConfigDeviceDO> {

    default PageResult<WarningConfigDeviceDO> selectPage(WarningConfigDevicePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<WarningConfigDeviceDO>()
                .eqIfPresent(WarningConfigDeviceDO::getWarningConfigId, reqVO.getWarningConfigId())
                .eqIfPresent(WarningConfigDeviceDO::getDeviceId, reqVO.getDeviceId())
                .betweenIfPresent(WarningConfigDeviceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(WarningConfigDeviceDO::getId));
    }

    default List<WarningConfigDeviceDO> selectList(WarningConfigDeviceExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<WarningConfigDeviceDO>()
                .eqIfPresent(WarningConfigDeviceDO::getWarningConfigId, reqVO.getWarningConfigId())
                .eqIfPresent(WarningConfigDeviceDO::getDeviceId, reqVO.getDeviceId())
                .betweenIfPresent(WarningConfigDeviceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(WarningConfigDeviceDO::getId));
    }

}
