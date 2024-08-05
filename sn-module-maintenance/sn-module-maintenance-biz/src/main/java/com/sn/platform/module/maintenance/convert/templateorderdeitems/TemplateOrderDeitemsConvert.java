package com.sn.platform.module.maintenance.convert.templateorderdeitems;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.templateorderdeitems.vo.TemplateOrderDeitemsCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdeitems.vo.TemplateOrderDeitemsExcelVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdeitems.vo.TemplateOrderDeitemsRespVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdeitems.vo.TemplateOrderDeitemsUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.templateorderdeitems.TemplateOrderDeitemsDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 工单关联设备填写管理 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface TemplateOrderDeitemsConvert {

    TemplateOrderDeitemsConvert INSTANCE = Mappers.getMapper(TemplateOrderDeitemsConvert.class);

    TemplateOrderDeitemsDO convert(TemplateOrderDeitemsCreateReqVO bean);

    TemplateOrderDeitemsDO convert(TemplateOrderDeitemsUpdateReqVO bean);

    TemplateOrderDeitemsRespVO convert(TemplateOrderDeitemsDO bean);

    List<TemplateOrderDeitemsRespVO> convertList(List<TemplateOrderDeitemsDO> list);

    PageResult<TemplateOrderDeitemsRespVO> convertPage(PageResult<TemplateOrderDeitemsDO> page);

    List<TemplateOrderDeitemsExcelVO> convertList02(List<TemplateOrderDeitemsDO> list);

}
