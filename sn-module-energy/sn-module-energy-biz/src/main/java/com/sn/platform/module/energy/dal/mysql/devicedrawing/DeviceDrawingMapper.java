package com.sn.platform.module.energy.dal.mysql.devicedrawing;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.devicedrawing.vo.DeviceDrawingExportReqVO;
import com.sn.platform.module.energy.controller.admin.devicedrawing.vo.DeviceDrawingPageReqVO;
import com.sn.platform.module.energy.dal.dataobject.devicedrawing.DeviceDrawingDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 能源设备图纸关联 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface DeviceDrawingMapper extends BaseMapperX<DeviceDrawingDO> {

    default PageResult<DeviceDrawingDO> selectPage(DeviceDrawingPageReqVO reqVO) {
        LambdaQueryWrapperX<DeviceDrawingDO> wrapper = new LambdaQueryWrapperX<DeviceDrawingDO>()
                .likeIfPresent(DeviceDrawingDO::getEnergyDrawingName, reqVO.getEnergyDrawingName())
                .eqIfPresent(DeviceDrawingDO::getFile, reqVO.getFile())
                .betweenIfPresent(DeviceDrawingDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(DeviceDrawingDO::getFileType, reqVO.getFileType())
                .eqIfPresent(DeviceDrawingDO::getDeviceId, reqVO.getDeviceId())
                .orderByDesc(DeviceDrawingDO::getId);

        // 只有当productType有值时才添加 OR 条件
        if (ObjectUtil.isNotEmpty(reqVO.getProductType())) {
            wrapper.or(q -> q
                    .eq(DeviceDrawingDO::getProductType, reqVO.getProductType())
                    .eq(DeviceDrawingDO::getDeviceId, "")
            );
        }
        return selectPage(reqVO, wrapper);
    }

    default List<DeviceDrawingDO> selectList(DeviceDrawingExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<DeviceDrawingDO>()
                .likeIfPresent(DeviceDrawingDO::getEnergyDrawingName, reqVO.getEnergyDrawingName())
                .eqIfPresent(DeviceDrawingDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(DeviceDrawingDO::getFile, reqVO.getFile())
                .betweenIfPresent(DeviceDrawingDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(DeviceDrawingDO::getProductType, reqVO.getProductType())
                .eqIfPresent(DeviceDrawingDO::getFileType, reqVO.getFileType())
                .orderByDesc(DeviceDrawingDO::getId));
    }
}
