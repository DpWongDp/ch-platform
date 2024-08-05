package com.sn.platform.module.energy.convert.carbonpricedata;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbonpricedata.vo.CarbonPriceDataCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbonpricedata.vo.CarbonPriceDataExcelVO;
import com.sn.platform.module.energy.controller.admin.carbonpricedata.vo.CarbonPriceDataRespVO;
import com.sn.platform.module.energy.controller.admin.carbonpricedata.vo.CarbonPriceDataUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbonpricedata.CarbonPriceDataDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 碳定价数据 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface CarbonPriceDataConvert {

    CarbonPriceDataConvert INSTANCE = Mappers.getMapper(CarbonPriceDataConvert.class);

    CarbonPriceDataDO convert(CarbonPriceDataCreateReqVO bean);

    CarbonPriceDataDO convert(CarbonPriceDataUpdateReqVO bean);

    CarbonPriceDataRespVO convert(CarbonPriceDataDO bean);

    List<CarbonPriceDataRespVO> convertList(List<CarbonPriceDataDO> list);

    PageResult<CarbonPriceDataRespVO> convertPage(PageResult<CarbonPriceDataDO> page);

    List<CarbonPriceDataExcelVO> convertList02(List<CarbonPriceDataDO> list);

}
