package com.sn.platform.module.security.convert.deploydevicerelation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.deploydevicerelation.vo.DeployDeviceRelationCreateReqVO;
import com.sn.platform.module.security.controller.admin.deploydevicerelation.vo.DeployDeviceRelationExcelVO;
import com.sn.platform.module.security.controller.admin.deploydevicerelation.vo.DeployDeviceRelationRespVO;
import com.sn.platform.module.security.controller.admin.deploydevicerelation.vo.DeployDeviceRelationUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.deploydevicerelation.DeployDeviceRelationDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 人员与人脸组关系 Convert
 *
 * @author ZhangHH
 */
@Mapper
public interface DeployDeviceRelationConvert {

    DeployDeviceRelationConvert INSTANCE = Mappers.getMapper(DeployDeviceRelationConvert.class);

    DeployDeviceRelationDO convert(DeployDeviceRelationCreateReqVO bean);

    DeployDeviceRelationDO convert(DeployDeviceRelationUpdateReqVO bean);

    DeployDeviceRelationRespVO convert(DeployDeviceRelationDO bean);

    List<DeployDeviceRelationRespVO> convertList(List<DeployDeviceRelationDO> list);

    PageResult<DeployDeviceRelationRespVO> convertPage(PageResult<DeployDeviceRelationDO> page);

    List<DeployDeviceRelationExcelVO> convertList02(List<DeployDeviceRelationDO> list);

}
