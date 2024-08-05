package com.sn.platform.module.maintenance.convert.templateorder;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.TemplateOrderCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.TemplateOrderExcelVO;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.TemplateOrderRespVO;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.TemplateOrderUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.templateorder.TemplateOrderDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 工单记录管理 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface TemplateOrderConvert {

    TemplateOrderConvert INSTANCE = Mappers.getMapper(TemplateOrderConvert.class);

    TemplateOrderDO convert(TemplateOrderCreateReqVO bean);

    TemplateOrderDO convert(TemplateOrderUpdateReqVO bean);

    TemplateOrderRespVO convert(TemplateOrderDO bean);

    List<TemplateOrderRespVO> convertList(List<TemplateOrderDO> list);

    PageResult<TemplateOrderRespVO> convertPage(PageResult<TemplateOrderDO> page);

    List<TemplateOrderExcelVO> convertList02(List<TemplateOrderDO> list);

}
