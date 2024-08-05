package com.sn.platform.module.risk.convert.inspectplanjob;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.inspectplanjob.vo.InspectPlanJobCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanjob.vo.InspectPlanJobExcelVO;
import com.sn.platform.module.risk.controller.admin.inspectplanjob.vo.InspectPlanJobRespVO;
import com.sn.platform.module.risk.controller.admin.inspectplanjob.vo.InspectPlanJobUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectplanjob.InspectPlanJobDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 检查计划定时任务 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface InspectPlanJobConvert {

    InspectPlanJobConvert INSTANCE = Mappers.getMapper(InspectPlanJobConvert.class);

    InspectPlanJobDO convert(InspectPlanJobCreateReqVO bean);

    InspectPlanJobDO convert(InspectPlanJobUpdateReqVO bean);

    InspectPlanJobRespVO convert(InspectPlanJobDO bean);

    List<InspectPlanJobRespVO> convertList(List<InspectPlanJobDO> list);

    PageResult<InspectPlanJobRespVO> convertPage(PageResult<InspectPlanJobDO> page);

    List<InspectPlanJobExcelVO> convertList02(List<InspectPlanJobDO> list);

}
