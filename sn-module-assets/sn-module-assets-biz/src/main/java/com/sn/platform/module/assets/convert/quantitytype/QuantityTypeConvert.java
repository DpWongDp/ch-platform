package com.sn.platform.module.assets.convert.quantitytype;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.quantitytype.vo.QuantityTypeCreateReqVO;
import com.sn.platform.module.assets.controller.admin.quantitytype.vo.QuantityTypeExcelVO;
import com.sn.platform.module.assets.controller.admin.quantitytype.vo.QuantityTypeRespVO;
import com.sn.platform.module.assets.controller.admin.quantitytype.vo.QuantityTypeUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.quantitytype.QuantityTypeDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 物量类型宏观 Convert
 *
 * @author ZhangHH
 */
@Mapper
public interface QuantityTypeConvert {

    QuantityTypeConvert INSTANCE = Mappers.getMapper(QuantityTypeConvert.class);

    QuantityTypeDO convert(QuantityTypeCreateReqVO bean);

    QuantityTypeDO convert(QuantityTypeUpdateReqVO bean);

    QuantityTypeRespVO convert(QuantityTypeDO bean);

    List<QuantityTypeRespVO> convertList(List<QuantityTypeDO> list);

    PageResult<QuantityTypeRespVO> convertPage(PageResult<QuantityTypeDO> page);

    List<QuantityTypeExcelVO> convertList02(List<QuantityTypeDO> list);

}
