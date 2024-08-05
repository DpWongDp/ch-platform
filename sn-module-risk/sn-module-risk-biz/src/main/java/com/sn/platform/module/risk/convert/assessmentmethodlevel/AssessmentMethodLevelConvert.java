package com.sn.platform.module.risk.convert.assessmentmethodlevel;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo.AssessmentMethodLevelCreateReqVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo.AssessmentMethodLevelExcelVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo.AssessmentMethodLevelRespVO;
import com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo.AssessmentMethodLevelUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.assessmentmethodlevel.AssessmentMethodLevelDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 风险评估方法 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface AssessmentMethodLevelConvert {

    AssessmentMethodLevelConvert INSTANCE = Mappers.getMapper(AssessmentMethodLevelConvert.class);

    AssessmentMethodLevelDO convert(AssessmentMethodLevelCreateReqVO bean);

    AssessmentMethodLevelDO convert(AssessmentMethodLevelUpdateReqVO bean);

    AssessmentMethodLevelRespVO convert(AssessmentMethodLevelDO bean);

    List<AssessmentMethodLevelRespVO> convertList(List<AssessmentMethodLevelDO> list);

    PageResult<AssessmentMethodLevelRespVO> convertPage(PageResult<AssessmentMethodLevelDO> page);

    List<AssessmentMethodLevelExcelVO> convertList02(List<AssessmentMethodLevelDO> list);

}
