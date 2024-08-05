package com.sn.platform.module.maintenance.convert.templateplan;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.templateplan.vo.TemplatePlanCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateplan.vo.TemplatePlanExcelVO;
import com.sn.platform.module.maintenance.controller.admin.templateplan.vo.TemplatePlanRespVO;
import com.sn.platform.module.maintenance.controller.admin.templateplan.vo.TemplatePlanUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.templateplan.TemplatePlanDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 保养计划 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface TemplatePlanConvert {

    TemplatePlanConvert INSTANCE = Mappers.getMapper(TemplatePlanConvert.class);

    TemplatePlanDO convert(TemplatePlanCreateReqVO bean);

    TemplatePlanDO convert(TemplatePlanUpdateReqVO bean);

    TemplatePlanRespVO convert(TemplatePlanDO bean);

    List<TemplatePlanRespVO> convertList(List<TemplatePlanDO> list);

    PageResult<TemplatePlanRespVO> convertPage(PageResult<TemplatePlanDO> page);

    List<TemplatePlanExcelVO> convertList02(List<TemplatePlanDO> list);

}
