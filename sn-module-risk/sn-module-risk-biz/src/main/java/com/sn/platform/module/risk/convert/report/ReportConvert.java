package com.sn.platform.module.risk.convert.report;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.report.vo.ReportCreateReqVO;
import com.sn.platform.module.risk.controller.admin.report.vo.ReportExcelVO;
import com.sn.platform.module.risk.controller.admin.report.vo.ReportRespVO;
import com.sn.platform.module.risk.controller.admin.report.vo.ReportUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.report.ReportDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 风险评估报告 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface ReportConvert {

    ReportConvert INSTANCE = Mappers.getMapper(ReportConvert.class);

    ReportDO convert(ReportCreateReqVO bean);

    ReportDO convert(ReportUpdateReqVO bean);

    ReportRespVO convert(ReportDO bean);

    List<ReportRespVO> convertList(List<ReportDO> list);

    PageResult<ReportRespVO> convertPage(PageResult<ReportDO> page);

    List<ReportExcelVO> convertList02(List<ReportDO> list);

}
