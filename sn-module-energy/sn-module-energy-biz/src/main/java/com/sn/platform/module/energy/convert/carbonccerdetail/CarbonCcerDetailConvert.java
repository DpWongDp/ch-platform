package com.sn.platform.module.energy.convert.carbonccerdetail;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbonccerdetail.vo.CarbonCcerDetailCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbonccerdetail.vo.CarbonCcerDetailExcelVO;
import com.sn.platform.module.energy.controller.admin.carbonccerdetail.vo.CarbonCcerDetailRespVO;
import com.sn.platform.module.energy.controller.admin.carbonccerdetail.vo.CarbonCcerDetailUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbonccerdetail.CarbonCcerDetailDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 碳中和CCER明细 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface CarbonCcerDetailConvert {

    CarbonCcerDetailConvert INSTANCE = Mappers.getMapper(CarbonCcerDetailConvert.class);

    CarbonCcerDetailDO convert(CarbonCcerDetailCreateReqVO bean);

    CarbonCcerDetailDO convert(CarbonCcerDetailUpdateReqVO bean);

    CarbonCcerDetailRespVO convert(CarbonCcerDetailDO bean);

    List<CarbonCcerDetailRespVO> convertList(List<CarbonCcerDetailDO> list);

    PageResult<CarbonCcerDetailRespVO> convertPage(PageResult<CarbonCcerDetailDO> page);

    List<CarbonCcerDetailExcelVO> convertList02(List<CarbonCcerDetailDO> list);

}
