package com.sn.platform.module.risk.convert.assessmentmethodscore;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.assessmentmethodscore.vo.AssessmentMethodScoreCreateReqVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodscore.vo.AssessmentMethodScoreExcelVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodscore.vo.AssessmentMethodScoreRespVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodscore.vo.AssessmentMethodScoreUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.assessmentmethodscore.AssessmentMethodScoreDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 风险评估方法分值 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface AssessmentMethodScoreConvert {

    AssessmentMethodScoreConvert INSTANCE = Mappers.getMapper(AssessmentMethodScoreConvert.class);

    AssessmentMethodScoreDO convert(AssessmentMethodScoreCreateReqVO bean);

    AssessmentMethodScoreDO convert(AssessmentMethodScoreUpdateReqVO bean);

    AssessmentMethodScoreRespVO convert(AssessmentMethodScoreDO bean);

    List<AssessmentMethodScoreRespVO> convertList(List<AssessmentMethodScoreDO> list);

    PageResult<AssessmentMethodScoreRespVO> convertPage(PageResult<AssessmentMethodScoreDO> page);

    List<AssessmentMethodScoreExcelVO> convertList02(List<AssessmentMethodScoreDO> list);

}
