package com.sn.platform.module.energy.convert.subitemdevicerelation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo.SubitemDeviceRelationCreateReqVO;
import com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo.SubitemDeviceRelationExcelVO;
import com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo.SubitemDeviceRelationRespVO;
import com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo.SubitemDeviceRelationUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.subitemdevicerelation.SubitemDeviceRelationDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 分项用能配置 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface SubitemDeviceRelationConvert {

    SubitemDeviceRelationConvert INSTANCE = Mappers.getMapper(SubitemDeviceRelationConvert.class);

    SubitemDeviceRelationDO convert(SubitemDeviceRelationCreateReqVO bean);

    SubitemDeviceRelationDO convert(SubitemDeviceRelationUpdateReqVO bean);

    SubitemDeviceRelationRespVO convert(SubitemDeviceRelationDO bean);

    List<SubitemDeviceRelationRespVO> convertList(List<SubitemDeviceRelationDO> list);

    PageResult<SubitemDeviceRelationRespVO> convertPage(PageResult<SubitemDeviceRelationDO> page);

    List<SubitemDeviceRelationExcelVO> convertList02(List<SubitemDeviceRelationDO> list);

}
