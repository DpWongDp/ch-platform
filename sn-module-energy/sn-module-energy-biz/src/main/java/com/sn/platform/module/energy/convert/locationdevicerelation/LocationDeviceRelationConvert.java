package com.sn.platform.module.energy.convert.locationdevicerelation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo.LocationDeviceRelationCreateReqVO;
import com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo.LocationDeviceRelationExcelVO;
import com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo.LocationDeviceRelationRespVO;
import com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo.LocationDeviceRelationUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.locationdevicerelation.LocationDeviceRelationDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 区域用能配置和设备关联 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface LocationDeviceRelationConvert {

    LocationDeviceRelationConvert INSTANCE = Mappers.getMapper(LocationDeviceRelationConvert.class);

    LocationDeviceRelationDO convert(LocationDeviceRelationCreateReqVO bean);
    List<LocationDeviceRelationDO> convertCreateList(List<LocationDeviceRelationCreateReqVO> bean);
    LocationDeviceRelationDO convert(LocationDeviceRelationUpdateReqVO bean);

    LocationDeviceRelationRespVO convert(LocationDeviceRelationDO bean);

    List<LocationDeviceRelationRespVO> convertList(List<LocationDeviceRelationDO> list);

    PageResult<LocationDeviceRelationRespVO> convertPage(PageResult<LocationDeviceRelationDO> page);

    List<LocationDeviceRelationExcelVO> convertList02(List<LocationDeviceRelationDO> list);

}
