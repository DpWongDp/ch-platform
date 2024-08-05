package com.sn.platform.module.energy.convert.unitprice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.unitprice.vo.UnitPriceCreateReqVO;
import com.sn.platform.module.energy.controller.admin.unitprice.vo.UnitPriceExcelVO;
import com.sn.platform.module.energy.controller.admin.unitprice.vo.UnitPriceRespVO;
import com.sn.platform.module.energy.controller.admin.unitprice.vo.UnitPriceUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.unitprice.UnitPriceDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 能源单价配置 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface UnitPriceConvert {

    UnitPriceConvert INSTANCE = Mappers.getMapper(UnitPriceConvert.class);

    UnitPriceDO convert(UnitPriceCreateReqVO bean);

    UnitPriceDO convert(UnitPriceUpdateReqVO bean);

    UnitPriceRespVO convert(UnitPriceDO bean);

    List<UnitPriceRespVO> convertList(List<UnitPriceDO> list);

    PageResult<UnitPriceRespVO> convertPage(PageResult<UnitPriceDO> page);

    List<UnitPriceExcelVO> convertList02(List<UnitPriceDO> list);

}
