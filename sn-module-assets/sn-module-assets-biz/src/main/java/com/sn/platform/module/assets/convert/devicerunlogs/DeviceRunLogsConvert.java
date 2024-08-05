package com.sn.platform.module.assets.convert.devicerunlogs;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.api.device.dto.DeviceRunLogsDTO;
import com.sn.platform.module.assets.controller.admin.devicerunlogs.vo.DeviceRunLogsCreateReqVO;
import com.sn.platform.module.assets.controller.admin.devicerunlogs.vo.DeviceRunLogsExcelVO;
import com.sn.platform.module.assets.controller.admin.devicerunlogs.vo.DeviceRunLogsRespVO;
import com.sn.platform.module.assets.controller.admin.devicerunlogs.vo.DeviceRunLogsUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.devicerunlogs.DeviceRunLogsDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 设备运行时长日志记录 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface DeviceRunLogsConvert {

    DeviceRunLogsConvert INSTANCE = Mappers.getMapper(DeviceRunLogsConvert.class);

    DeviceRunLogsDO convert(DeviceRunLogsCreateReqVO bean);

    DeviceRunLogsDO convert(DeviceRunLogsUpdateReqVO bean);

    DeviceRunLogsRespVO convert(DeviceRunLogsDO bean);

    List<DeviceRunLogsRespVO> convertList(List<DeviceRunLogsDO> list);

    PageResult<DeviceRunLogsRespVO> convertPage(PageResult<DeviceRunLogsDO> page);

    List<DeviceRunLogsExcelVO> convertList02(List<DeviceRunLogsDO> list);

    List<DeviceRunLogsDTO> convertDeviceDTO(List<DeviceRunLogsDO> deviceRunLogsList);
}
