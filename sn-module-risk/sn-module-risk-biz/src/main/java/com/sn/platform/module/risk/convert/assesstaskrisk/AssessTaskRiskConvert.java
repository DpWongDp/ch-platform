package com.sn.platform.module.risk.convert.assesstaskrisk;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.assesstaskrisk.vo.AssessTaskRiskCreateReqVO;
import com.sn.platform.module.risk.controller.admin.assesstaskrisk.vo.AssessTaskRiskExcelVO;
import com.sn.platform.module.risk.controller.admin.assesstaskrisk.vo.AssessTaskRiskRespVO;
import com.sn.platform.module.risk.controller.admin.assesstaskrisk.vo.AssessTaskRiskUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.assesstaskrisk.AssessTaskRiskDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 风险评估任务-风险清单 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface AssessTaskRiskConvert {

    AssessTaskRiskConvert INSTANCE = Mappers.getMapper(AssessTaskRiskConvert.class);

    AssessTaskRiskDO convert(AssessTaskRiskCreateReqVO bean);

    AssessTaskRiskDO convert(AssessTaskRiskUpdateReqVO bean);

    AssessTaskRiskRespVO convert(AssessTaskRiskDO bean);

    List<AssessTaskRiskRespVO> convertList(List<AssessTaskRiskDO> list);

    PageResult<AssessTaskRiskRespVO> convertPage(PageResult<AssessTaskRiskDO> page);

    List<AssessTaskRiskExcelVO> convertList02(List<AssessTaskRiskDO> list);

}
