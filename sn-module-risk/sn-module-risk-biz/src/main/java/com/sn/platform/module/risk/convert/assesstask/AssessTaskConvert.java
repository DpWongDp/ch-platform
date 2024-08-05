package com.sn.platform.module.risk.convert.assesstask;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.assesstask.vo.AssessTaskCreateReqVO;
import com.sn.platform.module.risk.controller.admin.assesstask.vo.AssessTaskExcelVO;
import com.sn.platform.module.risk.controller.admin.assesstask.vo.AssessTaskRespVO;
import com.sn.platform.module.risk.controller.admin.assesstask.vo.AssessTaskUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.assesstask.AssessTaskDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 风险评估任务 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface AssessTaskConvert {

    AssessTaskConvert INSTANCE = Mappers.getMapper(AssessTaskConvert.class);

    AssessTaskDO convert(AssessTaskCreateReqVO bean);

    AssessTaskDO convert(AssessTaskUpdateReqVO bean);

    AssessTaskRespVO convert(AssessTaskDO bean);

    List<AssessTaskRespVO> convertList(List<AssessTaskDO> list);

    PageResult<AssessTaskRespVO> convertPage(PageResult<AssessTaskDO> page);

    List<AssessTaskExcelVO> convertList02(List<AssessTaskDO> list);

}
