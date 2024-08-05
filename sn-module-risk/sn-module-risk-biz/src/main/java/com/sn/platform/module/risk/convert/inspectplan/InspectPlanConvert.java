package com.sn.platform.module.risk.convert.inspectplan;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.inspectplan.vo.InspectPlanCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplan.vo.InspectPlanExcelVO;
import com.sn.platform.module.risk.controller.admin.inspectplan.vo.InspectPlanRespVO;
import com.sn.platform.module.risk.controller.admin.inspectplan.vo.InspectPlanUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectplan.InspectPlanDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 安全检查计划 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface InspectPlanConvert {

    InspectPlanConvert INSTANCE = Mappers.getMapper(InspectPlanConvert.class);

    InspectPlanDO convert(InspectPlanCreateReqVO bean);

    InspectPlanDO convert(InspectPlanUpdateReqVO bean);

    InspectPlanRespVO convert(InspectPlanDO bean);

    List<InspectPlanRespVO> convertList(List<InspectPlanDO> list);

    PageResult<InspectPlanRespVO> convertPage(PageResult<InspectPlanDO> page);

    List<InspectPlanExcelVO> convertList02(List<InspectPlanDO> list);

}
