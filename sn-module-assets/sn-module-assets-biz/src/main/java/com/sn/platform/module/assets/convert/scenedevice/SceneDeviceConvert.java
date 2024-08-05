package com.sn.platform.module.assets.convert.scenedevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.scenedevice.vo.SceneDeviceCreateReqVO;
import com.sn.platform.module.assets.controller.admin.scenedevice.vo.SceneDeviceExcelVO;
import com.sn.platform.module.assets.controller.admin.scenedevice.vo.SceneDeviceRespVO;
import com.sn.platform.module.assets.controller.admin.scenedevice.vo.SceneDeviceUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.scenedevice.SceneDeviceDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 生产设备场景关联设备管理 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface SceneDeviceConvert {

    SceneDeviceConvert INSTANCE = Mappers.getMapper(SceneDeviceConvert.class);

    SceneDeviceDO convert(SceneDeviceCreateReqVO bean);

    SceneDeviceDO convert(SceneDeviceUpdateReqVO bean);

    SceneDeviceRespVO convert(SceneDeviceDO bean);

    List<SceneDeviceRespVO> convertList(List<SceneDeviceDO> list);

    PageResult<SceneDeviceRespVO> convertPage(PageResult<SceneDeviceDO> page);

    List<SceneDeviceExcelVO> convertList02(List<SceneDeviceDO> list);

}
