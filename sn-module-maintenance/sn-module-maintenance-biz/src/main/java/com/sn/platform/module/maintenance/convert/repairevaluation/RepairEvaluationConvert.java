package com.sn.platform.module.maintenance.convert.repairevaluation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.repairevaluation.vo.RepairEvaluationCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.repairevaluation.vo.RepairEvaluationExcelVO;
import com.sn.platform.module.maintenance.controller.admin.repairevaluation.vo.RepairEvaluationRespVO;
import com.sn.platform.module.maintenance.controller.admin.repairevaluation.vo.RepairEvaluationUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.repairevaluation.RepairEvaluationDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 报修工单评价管理 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface RepairEvaluationConvert {

    RepairEvaluationConvert INSTANCE = Mappers.getMapper(RepairEvaluationConvert.class);

    RepairEvaluationDO convert(RepairEvaluationCreateReqVO bean);

    RepairEvaluationDO convert(RepairEvaluationUpdateReqVO bean);

    RepairEvaluationRespVO convert(RepairEvaluationDO bean);

    List<RepairEvaluationRespVO> convertList(List<RepairEvaluationDO> list);

    PageResult<RepairEvaluationRespVO> convertPage(PageResult<RepairEvaluationDO> page);

    List<RepairEvaluationExcelVO> convertList02(List<RepairEvaluationDO> list);

}
