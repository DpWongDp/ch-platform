package com.sn.platform.module.assets.dal.mysql.pendingdevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.pendingdevice.vo.PendingDeviceExportReqVO;
import com.sn.platform.module.assets.controller.admin.pendingdevice.vo.PendingDevicePageReqVO;
import com.sn.platform.module.assets.dal.dataobject.pendingdevice.PendingDeviceDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 运行时长待定设备 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface PendingDeviceMapper extends BaseMapperX<PendingDeviceDO> {

    default PageResult<PendingDeviceDO> selectPage(PendingDevicePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PendingDeviceDO>()
                .eqIfPresent(PendingDeviceDO::getType, reqVO.getType())
                .eqIfPresent(PendingDeviceDO::getDeviceCode, reqVO.getDeviceCode())
                .orderByDesc(PendingDeviceDO::getId));
    }

    default List<PendingDeviceDO> selectList(PendingDeviceExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<PendingDeviceDO>()
                .eqIfPresent(PendingDeviceDO::getType, reqVO.getType())
                .eqIfPresent(PendingDeviceDO::getDeviceCode, reqVO.getDeviceCode())
                .orderByDesc(PendingDeviceDO::getId));
    }

}
