package com.sn.platform.module.energy.convert.carbontradingplatform;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbontradingplatform.vo.CarbonTradingPlatformCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbontradingplatform.vo.CarbonTradingPlatformExcelVO;
import com.sn.platform.module.energy.controller.admin.carbontradingplatform.vo.CarbonTradingPlatformRespVO;
import com.sn.platform.module.energy.controller.admin.carbontradingplatform.vo.CarbonTradingPlatformUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbontradingplatform.CarbonTradingPlatformDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 碳交易平台 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface CarbonTradingPlatformConvert {

    CarbonTradingPlatformConvert INSTANCE = Mappers.getMapper(CarbonTradingPlatformConvert.class);

    CarbonTradingPlatformDO convert(CarbonTradingPlatformCreateReqVO bean);

    CarbonTradingPlatformDO convert(CarbonTradingPlatformUpdateReqVO bean);

    CarbonTradingPlatformRespVO convert(CarbonTradingPlatformDO bean);

    List<CarbonTradingPlatformRespVO> convertList(List<CarbonTradingPlatformDO> list);

    PageResult<CarbonTradingPlatformRespVO> convertPage(PageResult<CarbonTradingPlatformDO> page);

    List<CarbonTradingPlatformExcelVO> convertList02(List<CarbonTradingPlatformDO> list);

}
