package com.sn.platform.module.energy.convert.carbonletout;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbonletout.vo.CarbonLetOutCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbonletout.vo.CarbonLetOutExcelVO;
import com.sn.platform.module.energy.controller.admin.carbonletout.vo.CarbonLetOutRespVO;
import com.sn.platform.module.energy.controller.admin.carbonletout.vo.CarbonLetOutUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbonletout.CarbonLetOutDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 碳排放管理 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface CarbonLetOutConvert {

    CarbonLetOutConvert INSTANCE = Mappers.getMapper(CarbonLetOutConvert.class);

    CarbonLetOutDO convert(CarbonLetOutCreateReqVO bean);

    CarbonLetOutDO convert(CarbonLetOutUpdateReqVO bean);

    CarbonLetOutRespVO convert(CarbonLetOutDO bean);

    List<CarbonLetOutRespVO> convertList(List<CarbonLetOutDO> list);

    PageResult<CarbonLetOutRespVO> convertPage(PageResult<CarbonLetOutDO> page);

    List<CarbonLetOutExcelVO> convertList02(List<CarbonLetOutDO> list);

}
