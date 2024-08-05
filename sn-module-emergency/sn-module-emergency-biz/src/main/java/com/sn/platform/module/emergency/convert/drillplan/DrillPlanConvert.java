package com.sn.platform.module.emergency.convert.drillplan;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.emergency.controller.admin.drillplan.vo.DrillPlanCreateReqVO;
import com.sn.platform.module.emergency.controller.admin.drillplan.vo.DrillPlanExcelVO;
import com.sn.platform.module.emergency.controller.admin.drillplan.vo.DrillPlanRespVO;
import com.sn.platform.module.emergency.controller.admin.drillplan.vo.DrillPlanUpdateReqVO;
import com.sn.platform.module.emergency.dal.dataobject.drillplan.DrillPlanDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 应急演练计划管理 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface DrillPlanConvert {

    DrillPlanConvert INSTANCE = Mappers.getMapper(DrillPlanConvert.class);

    DrillPlanDO convert(DrillPlanCreateReqVO bean);

    DrillPlanDO convert(DrillPlanUpdateReqVO bean);

    DrillPlanRespVO convert(DrillPlanDO bean);

    List<DrillPlanRespVO> convertList(List<DrillPlanDO> list);

    PageResult<DrillPlanRespVO> convertPage(PageResult<DrillPlanDO> page);

    List<DrillPlanExcelVO> convertList02(List<DrillPlanDO> list);

}
