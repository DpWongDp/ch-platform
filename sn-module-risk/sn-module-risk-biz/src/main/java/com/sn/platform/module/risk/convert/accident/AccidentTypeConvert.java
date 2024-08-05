package com.sn.platform.module.risk.convert.accident;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.accident.vo.AccidentTypeCreateReqVO;
import com.sn.platform.module.risk.controller.admin.accident.vo.AccidentTypeExcelVO;
import com.sn.platform.module.risk.controller.admin.accident.vo.AccidentTypeRespVO;
import com.sn.platform.module.risk.controller.admin.accident.vo.AccidentTypeUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.accident.AccidentTypeDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 安全风险管理-事故类型 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface AccidentTypeConvert {

    AccidentTypeConvert INSTANCE = Mappers.getMapper(AccidentTypeConvert.class);

    AccidentTypeDO convert(AccidentTypeCreateReqVO bean);

    AccidentTypeDO convert(AccidentTypeUpdateReqVO bean);

    AccidentTypeRespVO convert(AccidentTypeDO bean);

    List<AccidentTypeRespVO> convertList(List<AccidentTypeDO> list);

    PageResult<AccidentTypeRespVO> convertPage(PageResult<AccidentTypeDO> page);

    List<AccidentTypeExcelVO> convertList02(List<AccidentTypeDO> list);

}
