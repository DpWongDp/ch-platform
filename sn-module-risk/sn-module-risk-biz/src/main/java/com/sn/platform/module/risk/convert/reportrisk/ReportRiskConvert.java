package com.sn.platform.module.risk.convert.reportrisk;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.reportrisk.vo.ReportRiskCreateReqVO;
import com.sn.platform.module.risk.controller.admin.reportrisk.vo.ReportRiskExcelVO;
import com.sn.platform.module.risk.controller.admin.reportrisk.vo.ReportRiskRespVO;
import com.sn.platform.module.risk.controller.admin.reportrisk.vo.ReportRiskUpdateReqVO;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.RiskInfoRespVO;
import com.sn.platform.module.risk.dal.dataobject.reportrisk.ReportRiskDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 评估报告与清单绑定 Convert
 *
 * @author 生产安全
 */
@Mapper
public interface ReportRiskConvert {

    ReportRiskConvert INSTANCE = Mappers.getMapper(ReportRiskConvert.class);

    ReportRiskDO convert(ReportRiskCreateReqVO bean);

    ReportRiskDO convert(ReportRiskUpdateReqVO bean);

    ReportRiskRespVO convert(ReportRiskDO bean);

    List<ReportRiskRespVO> convertList(List<ReportRiskDO> list);

    PageResult<ReportRiskRespVO> convertPage(PageResult<ReportRiskDO> page);

    List<ReportRiskExcelVO> convertList02(List<ReportRiskDO> list);

    List<ReportRiskExcelVO> convertRiskInfoList(List<RiskInfoRespVO> list);
}
