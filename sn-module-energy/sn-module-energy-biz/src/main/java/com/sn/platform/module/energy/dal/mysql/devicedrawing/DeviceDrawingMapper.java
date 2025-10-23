package com.sn.platform.module.energy.dal.mysql.devicedrawing;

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
                .orderByDesc(DeviceDrawingDO::getId);

        // 兼容当没有选择指定关联设备时，即代表同一设备类型均可查看到此资料情况
        if (reqVO.getDeviceId() != null || reqVO.getProductType() != null) {
            wrapper.and(w -> w
                    .eq(reqVO.getDeviceId() != null, DeviceDrawingDO::getDeviceId, reqVO.getDeviceId())
                    .or()
                    .eq(reqVO.getProductType() != null, DeviceDrawingDO::getProductType, reqVO.getProductType())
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
