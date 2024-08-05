package com.sn.platform.module.energy.convert.warningconfigdevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.warningconfigdevice.vo.WarningConfigDeviceCreateReqVO;
import com.sn.platform.module.energy.controller.admin.warningconfigdevice.vo.WarningConfigDeviceExcelVO;
import com.sn.platform.module.energy.controller.admin.warningconfigdevice.vo.WarningConfigDeviceRespVO;
import com.sn.platform.module.energy.controller.admin.warningconfigdevice.vo.WarningConfigDeviceUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.warningconfigdevice.WarningConfigDeviceDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 用能预警配置设备关联 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface WarningConfigDeviceConvert {

    WarningConfigDeviceConvert INSTANCE = Mappers.getMapper(WarningConfigDeviceConvert.class);

    WarningConfigDeviceDO convert(WarningConfigDeviceCreateReqVO bean);
    List<WarningConfigDeviceDO> convertLists(List<WarningConfigDeviceCreateReqVO> bean);

    WarningConfigDeviceDO convert(WarningConfigDeviceUpdateReqVO bean);

    WarningConfigDeviceRespVO convert(WarningConfigDeviceDO bean);

    List<WarningConfigDeviceRespVO> convertList(List<WarningConfigDeviceDO> list);

    PageResult<WarningConfigDeviceRespVO> convertPage(PageResult<WarningConfigDeviceDO> page);

    List<WarningConfigDeviceExcelVO> convertList02(List<WarningConfigDeviceDO> list);

}
