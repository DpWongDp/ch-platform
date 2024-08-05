package com.sn.platform.module.maintenance.convert.templateorderdevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.templateorderdevice.vo.TemplateOrderDeviceCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdevice.vo.TemplateOrderDeviceExcelVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdevice.vo.TemplateOrderDeviceRespVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdevice.vo.TemplateOrderDeviceUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.templateorderdevice.TemplateOrderDeviceDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 工单关联设备管理 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface TemplateOrderDeviceConvert {

    TemplateOrderDeviceConvert INSTANCE = Mappers.getMapper(TemplateOrderDeviceConvert.class);

    TemplateOrderDeviceDO convert(TemplateOrderDeviceCreateReqVO bean);

    TemplateOrderDeviceDO convert(TemplateOrderDeviceUpdateReqVO bean);

    TemplateOrderDeviceRespVO convert(TemplateOrderDeviceDO bean);

    List<TemplateOrderDeviceRespVO> convertList(List<TemplateOrderDeviceDO> list);

    PageResult<TemplateOrderDeviceRespVO> convertPage(PageResult<TemplateOrderDeviceDO> page);

    List<TemplateOrderDeviceExcelVO> convertList02(List<TemplateOrderDeviceDO> list);

}
