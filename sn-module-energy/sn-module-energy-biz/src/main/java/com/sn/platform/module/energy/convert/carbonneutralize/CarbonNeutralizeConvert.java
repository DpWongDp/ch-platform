package com.sn.platform.module.energy.convert.carbonneutralize;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbonneutralize.vo.CarbonNeutralizeCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralize.vo.CarbonNeutralizeExcelVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralize.vo.CarbonNeutralizeRespVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralize.vo.CarbonNeutralizeUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbonneutralize.CarbonNeutralizeDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 碳中和 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface CarbonNeutralizeConvert {

    CarbonNeutralizeConvert INSTANCE = Mappers.getMapper(CarbonNeutralizeConvert.class);

    CarbonNeutralizeDO convert(CarbonNeutralizeCreateReqVO bean);

    CarbonNeutralizeDO convert(CarbonNeutralizeUpdateReqVO bean);

    CarbonNeutralizeRespVO convert(CarbonNeutralizeDO bean);

    List<CarbonNeutralizeRespVO> convertList(List<CarbonNeutralizeDO> list);

    PageResult<CarbonNeutralizeRespVO> convertPage(PageResult<CarbonNeutralizeDO> page);

    List<CarbonNeutralizeExcelVO> convertList02(List<CarbonNeutralizeDO> list);

}
