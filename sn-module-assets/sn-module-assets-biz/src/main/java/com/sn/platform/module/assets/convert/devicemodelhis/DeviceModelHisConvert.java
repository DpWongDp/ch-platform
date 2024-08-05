package com.sn.platform.module.assets.convert.devicemodelhis;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.devicemodelhis.vo.DeviceModelHisCreateReqVO;
import com.sn.platform.module.assets.controller.admin.devicemodelhis.vo.DeviceModelHisExcelVO;
import com.sn.platform.module.assets.controller.admin.devicemodelhis.vo.DeviceModelHisRespVO;
import com.sn.platform.module.assets.controller.admin.devicemodelhis.vo.DeviceModelHisUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.devicemodelhis.DeviceModelHisDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 设备历史数据关联 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface DeviceModelHisConvert {

    DeviceModelHisConvert INSTANCE = Mappers.getMapper(DeviceModelHisConvert.class);

    DeviceModelHisDO convert(DeviceModelHisCreateReqVO bean);

    DeviceModelHisDO convert(DeviceModelHisUpdateReqVO bean);

    DeviceModelHisRespVO convert(DeviceModelHisDO bean);

    List<DeviceModelHisRespVO> convertList(List<DeviceModelHisDO> list);

    PageResult<DeviceModelHisRespVO> convertPage(PageResult<DeviceModelHisDO> page);

    List<DeviceModelHisExcelVO> convertList02(List<DeviceModelHisDO> list);

}
