package com.sn.platform.module.risk.convert.riskinfo;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.api.riskinfo.dto.RiskLevelCountDTO;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.*;
import com.sn.platform.module.risk.dal.dataobject.riskinfo.RiskInfoDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 安全风险管理-风险清单 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface RiskInfoConvert {

    RiskInfoConvert INSTANCE = Mappers.getMapper(RiskInfoConvert.class);

    RiskInfoDO convert(RiskInfoCreateReqVO bean);

    RiskInfoDO convert(RiskInfoUpdateReqVO bean);

    RiskInfoRespVO convert(RiskInfoDO bean);

    List<RiskInfoRespVO> convertList(List<RiskInfoDO> list);

    PageResult<RiskInfoRespVO> convertPage(PageResult<RiskInfoDO> page);

    List<RiskInfoExcelVO> convertList02(List<RiskInfoDO> list);

    RiskInfoDO convert(RiskSelectReqVO bean);

    RiskLevelCountDTO convert(RiskLevelCountVO vo);

}
