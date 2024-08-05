package com.sn.platform.module.risk.convert.inspectplantask;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.inspectplantask.vo.InspectPlanTaskCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplantask.vo.InspectPlanTaskExcelVO;
import com.sn.platform.module.risk.controller.admin.inspectplantask.vo.InspectPlanTaskRespVO;
import com.sn.platform.module.risk.controller.admin.inspectplantask.vo.InspectPlanTaskUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectplantask.InspectPlanTaskDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 检查计划任务 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface InspectPlanTaskConvert {

    InspectPlanTaskConvert INSTANCE = Mappers.getMapper(InspectPlanTaskConvert.class);

    InspectPlanTaskDO convert(InspectPlanTaskCreateReqVO bean);

    InspectPlanTaskDO convert(InspectPlanTaskUpdateReqVO bean);

    InspectPlanTaskRespVO convert(InspectPlanTaskDO bean);

    List<InspectPlanTaskRespVO> convertList(List<InspectPlanTaskDO> list);

    PageResult<InspectPlanTaskRespVO> convertPage(PageResult<InspectPlanTaskDO> page);

    List<InspectPlanTaskExcelVO> convertList02(List<InspectPlanTaskDO> list);

}
