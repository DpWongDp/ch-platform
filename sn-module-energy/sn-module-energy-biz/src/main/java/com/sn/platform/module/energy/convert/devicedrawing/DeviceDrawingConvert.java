package com.sn.platform.module.energy.convert.devicedrawing;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.devicedrawing.vo.DeviceDrawingCreateReqVO;
import com.sn.platform.module.energy.controller.admin.devicedrawing.vo.DeviceDrawingExcelVO;
import com.sn.platform.module.energy.controller.admin.devicedrawing.vo.DeviceDrawingRespVO;
import com.sn.platform.module.energy.controller.admin.devicedrawing.vo.DeviceDrawingUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.devicedrawing.DeviceDrawingDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 能源设备图纸关联 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface DeviceDrawingConvert {

    DeviceDrawingConvert INSTANCE = Mappers.getMapper(DeviceDrawingConvert.class);

    DeviceDrawingDO convert(DeviceDrawingCreateReqVO bean);

    DeviceDrawingDO convert(DeviceDrawingUpdateReqVO bean);

    DeviceDrawingRespVO convert(DeviceDrawingDO bean);

    List<DeviceDrawingRespVO> convertList(List<DeviceDrawingDO> list);

    PageResult<DeviceDrawingRespVO> convertPage(PageResult<DeviceDrawingDO> page);

    List<DeviceDrawingExcelVO> convertList02(List<DeviceDrawingDO> list);

}
