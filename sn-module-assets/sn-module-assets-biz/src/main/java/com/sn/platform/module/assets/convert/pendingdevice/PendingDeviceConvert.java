package com.sn.platform.module.assets.convert.pendingdevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.pendingdevice.vo.PendingDeviceCreateReqVO;
import com.sn.platform.module.assets.controller.admin.pendingdevice.vo.PendingDeviceExcelVO;
import com.sn.platform.module.assets.controller.admin.pendingdevice.vo.PendingDeviceRespVO;
import com.sn.platform.module.assets.controller.admin.pendingdevice.vo.PendingDeviceUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.pendingdevice.PendingDeviceDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 运行时长待定设备 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface PendingDeviceConvert {

    PendingDeviceConvert INSTANCE = Mappers.getMapper(PendingDeviceConvert.class);

    PendingDeviceDO convert(PendingDeviceCreateReqVO bean);

    PendingDeviceDO convert(PendingDeviceUpdateReqVO bean);

    PendingDeviceRespVO convert(PendingDeviceDO bean);

    List<PendingDeviceRespVO> convertList(List<PendingDeviceDO> list);

    PageResult<PendingDeviceRespVO> convertPage(PageResult<PendingDeviceDO> page);

    List<PendingDeviceExcelVO> convertList02(List<PendingDeviceDO> list);

}
