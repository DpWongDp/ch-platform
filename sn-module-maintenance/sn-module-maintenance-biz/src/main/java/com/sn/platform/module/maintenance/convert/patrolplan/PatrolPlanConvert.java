package com.sn.platform.module.maintenance.convert.patrolplan;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.patrolplan.vo.PatrolPlanCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolplan.vo.PatrolPlanExcelVO;
import com.sn.platform.module.maintenance.controller.admin.patrolplan.vo.PatrolPlanRespVO;
import com.sn.platform.module.maintenance.controller.admin.patrolplan.vo.PatrolPlanUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolplan.PatrolPlanDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 巡检计划 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface PatrolPlanConvert {

    PatrolPlanConvert INSTANCE = Mappers.getMapper(PatrolPlanConvert.class);

    PatrolPlanDO convert(PatrolPlanCreateReqVO bean);

    PatrolPlanDO convert(PatrolPlanUpdateReqVO bean);

    PatrolPlanRespVO convert(PatrolPlanDO bean);

    List<PatrolPlanRespVO> convertList(List<PatrolPlanDO> list);

    PageResult<PatrolPlanRespVO> convertPage(PageResult<PatrolPlanDO> page);

    List<PatrolPlanExcelVO> convertList02(List<PatrolPlanDO> list);

}
