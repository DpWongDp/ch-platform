package com.sn.platform.module.energy.convert.carbonneutralizeccer;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeccer.vo.CarbonNeutralizeCcerCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeccer.vo.CarbonNeutralizeCcerExcelVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeccer.vo.CarbonNeutralizeCcerRespVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeccer.vo.CarbonNeutralizeCcerUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbonneutralizeccer.CarbonNeutralizeCcerDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 碳中和CCER Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface CarbonNeutralizeCcerConvert {

    CarbonNeutralizeCcerConvert INSTANCE = Mappers.getMapper(CarbonNeutralizeCcerConvert.class);

    CarbonNeutralizeCcerDO convert(CarbonNeutralizeCcerCreateReqVO bean);

    CarbonNeutralizeCcerDO convert(CarbonNeutralizeCcerUpdateReqVO bean);

    CarbonNeutralizeCcerRespVO convert(CarbonNeutralizeCcerDO bean);

    List<CarbonNeutralizeCcerRespVO> convertList(List<CarbonNeutralizeCcerDO> list);

    PageResult<CarbonNeutralizeCcerRespVO> convertPage(PageResult<CarbonNeutralizeCcerDO> page);

    List<CarbonNeutralizeCcerExcelVO> convertList02(List<CarbonNeutralizeCcerDO> list);

}
