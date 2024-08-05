package com.sn.platform.module.maintenance.convert.template;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.template.vo.TemplateCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.template.vo.TemplateExcelVO;
import com.sn.platform.module.maintenance.controller.admin.template.vo.TemplateRespVO;
import com.sn.platform.module.maintenance.controller.admin.template.vo.TemplateUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.template.TemplateDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 维保标准配置(保养,巡检) Convert
 *
 * @author 广西文船
 */
@Mapper
public interface TemplateConvert {

    TemplateConvert INSTANCE = Mappers.getMapper(TemplateConvert.class);

    TemplateDO convert(TemplateCreateReqVO bean);

    TemplateDO convert(TemplateUpdateReqVO bean);

    TemplateRespVO convert(TemplateDO bean);

    List<TemplateRespVO> convertList(List<TemplateDO> list);

    PageResult<TemplateRespVO> convertPage(PageResult<TemplateDO> page);

    List<TemplateExcelVO> convertList02(List<TemplateDO> list);

}
