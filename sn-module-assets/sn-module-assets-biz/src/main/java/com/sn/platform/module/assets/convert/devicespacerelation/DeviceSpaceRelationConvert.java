package com.sn.platform.module.assets.convert.devicespacerelation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.devicespacerelation.vo.DeviceSpaceRelationCreateReqVO;
import com.sn.platform.module.assets.controller.admin.devicespacerelation.vo.DeviceSpaceRelationExcelVO;
import com.sn.platform.module.assets.controller.admin.devicespacerelation.vo.DeviceSpaceRelationRespVO;
import com.sn.platform.module.assets.controller.admin.devicespacerelation.vo.DeviceSpaceRelationUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.devicespacerelation.DeviceSpaceRelationDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 设备空间关系 Convert
 *
 * @author ZHH
 */
@Mapper
public interface DeviceSpaceRelationConvert {

    DeviceSpaceRelationConvert INSTANCE = Mappers.getMapper(DeviceSpaceRelationConvert.class);

    DeviceSpaceRelationDO convert(DeviceSpaceRelationCreateReqVO bean);

    DeviceSpaceRelationDO convert(DeviceSpaceRelationUpdateReqVO bean);

    DeviceSpaceRelationRespVO convert(DeviceSpaceRelationDO bean);

    List<DeviceSpaceRelationRespVO> convertList(List<DeviceSpaceRelationDO> list);

    PageResult<DeviceSpaceRelationRespVO> convertPage(PageResult<DeviceSpaceRelationDO> page);

    List<DeviceSpaceRelationExcelVO> convertList02(List<DeviceSpaceRelationDO> list);

}
