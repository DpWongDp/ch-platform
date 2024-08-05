package com.sn.platform.module.maintenance.convert.templateplandevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.templateplandevice.vo.TemplatePlanDeviceCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateplandevice.vo.TemplatePlanDeviceExcelVO;
import com.sn.platform.module.maintenance.controller.admin.templateplandevice.vo.TemplatePlanDeviceRespVO;
import com.sn.platform.module.maintenance.controller.admin.templateplandevice.vo.TemplatePlanDeviceUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.templateplandevice.TemplatePlanDeviceDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 保养计划关联设备 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface TemplatePlanDeviceConvert {

    TemplatePlanDeviceConvert INSTANCE = Mappers.getMapper(TemplatePlanDeviceConvert.class);

    TemplatePlanDeviceDO convert(TemplatePlanDeviceCreateReqVO bean);

    TemplatePlanDeviceDO convert(TemplatePlanDeviceUpdateReqVO bean);

    TemplatePlanDeviceRespVO convert(TemplatePlanDeviceDO bean);

    List<TemplatePlanDeviceRespVO> convertList(List<TemplatePlanDeviceDO> list);

    PageResult<TemplatePlanDeviceRespVO> convertPage(PageResult<TemplatePlanDeviceDO> page);

    List<TemplatePlanDeviceExcelVO> convertList02(List<TemplatePlanDeviceDO> list);

}
