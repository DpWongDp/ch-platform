package com.sn.platform.module.knowl.convert.risk;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.risk.vo.RiskCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.risk.vo.RiskExcelVO;
import com.sn.platform.module.knowl.controller.admin.risk.vo.RiskRespVO;
import com.sn.platform.module.knowl.controller.admin.risk.vo.RiskUpdateReqVO;
import com.sn.platform.module.knowl.dal.dataobject.risk.RiskDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 安全知识行业风险库 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface RiskConvert {

    RiskConvert INSTANCE = Mappers.getMapper(RiskConvert.class);

    RiskDO convert(RiskCreateReqVO bean);

    RiskDO convert(RiskUpdateReqVO bean);

    RiskRespVO convert(RiskDO bean);

    List<RiskRespVO> convertList(List<RiskDO> list);

    PageResult<RiskRespVO> convertPage(PageResult<RiskDO> page);

    List<RiskExcelVO> convertList02(List<RiskDO> list);

}
