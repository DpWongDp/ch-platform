package com.sn.platform.module.risk.convert.assessments;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.assessments.vo.AssessmentsReportCreateReqVO;
import com.sn.platform.module.risk.controller.admin.assessments.vo.AssessmentsReportExcelVO;
import com.sn.platform.module.risk.controller.admin.assessments.vo.AssessmentsReportRespVO;
import com.sn.platform.module.risk.controller.admin.assessments.vo.AssessmentsReportUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.assmessments.AssessmentsReportDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 风险研判库报告 Convert
 *
 * @author 生产安全
 */
@Mapper
public interface AssessmentsReportConvert {

    AssessmentsReportConvert INSTANCE = Mappers.getMapper(AssessmentsReportConvert.class);

    AssessmentsReportDO convert(AssessmentsReportCreateReqVO bean);

    AssessmentsReportDO convert(AssessmentsReportUpdateReqVO bean);

    AssessmentsReportRespVO convert(AssessmentsReportDO bean);

    List<AssessmentsReportRespVO> convertList(List<AssessmentsReportDO> list);

    PageResult<AssessmentsReportRespVO> convertPage(PageResult<AssessmentsReportDO> page);

    List<AssessmentsReportExcelVO> convertList02(List<AssessmentsReportDO> list);
}
