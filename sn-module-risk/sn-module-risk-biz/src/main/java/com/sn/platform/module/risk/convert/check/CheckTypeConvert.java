package com.sn.platform.module.risk.convert.check;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.api.check.dto.CheckTypeRespDTO;
import com.sn.platform.module.risk.controller.admin.check.vo.CheckTypeCreateReqVO;
import com.sn.platform.module.risk.controller.admin.check.vo.CheckTypeExcelVO;
import com.sn.platform.module.risk.controller.admin.check.vo.CheckTypeRespVO;
import com.sn.platform.module.risk.controller.admin.check.vo.CheckTypeUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.check.CheckTypeDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 风险-检查类型 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface CheckTypeConvert {

    CheckTypeConvert INSTANCE = Mappers.getMapper(CheckTypeConvert.class);

    CheckTypeDO convert(CheckTypeCreateReqVO bean);

    CheckTypeDO convert(CheckTypeUpdateReqVO bean);

    CheckTypeRespVO convert(CheckTypeDO bean);

    CheckTypeRespDTO convertDto(CheckTypeDO bean);

    List<CheckTypeRespVO> convertList(List<CheckTypeDO> list);

    PageResult<CheckTypeRespVO> convertPage(PageResult<CheckTypeDO> page);

    List<CheckTypeExcelVO> convertList02(List<CheckTypeDO> list);

}
