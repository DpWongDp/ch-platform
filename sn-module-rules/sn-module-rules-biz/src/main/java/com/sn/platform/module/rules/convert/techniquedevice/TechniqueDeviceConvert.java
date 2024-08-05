package com.sn.platform.module.rules.convert.techniquedevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.techniquedevice.vo.TechniqueDeviceCreateReqVO;
import com.sn.platform.module.rules.controller.admin.techniquedevice.vo.TechniqueDeviceExcelVO;
import com.sn.platform.module.rules.controller.admin.techniquedevice.vo.TechniqueDeviceRespVO;
import com.sn.platform.module.rules.controller.admin.techniquedevice.vo.TechniqueDeviceUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.techniquedevice.TechniqueDeviceDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 生产工艺设备 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface TechniqueDeviceConvert {

    TechniqueDeviceConvert INSTANCE = Mappers.getMapper(TechniqueDeviceConvert.class);

    TechniqueDeviceDO convert(TechniqueDeviceCreateReqVO bean);

    TechniqueDeviceDO convert(TechniqueDeviceUpdateReqVO bean);

    TechniqueDeviceRespVO convert(TechniqueDeviceDO bean);

    List<TechniqueDeviceRespVO> convertList(List<TechniqueDeviceDO> list);

    PageResult<TechniqueDeviceRespVO> convertPage(PageResult<TechniqueDeviceDO> page);

    List<TechniqueDeviceExcelVO> convertList02(List<TechniqueDeviceDO> list);

}
