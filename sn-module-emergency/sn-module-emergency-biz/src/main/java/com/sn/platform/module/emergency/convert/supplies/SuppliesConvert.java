package com.sn.platform.module.emergency.convert.supplies;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.emergency.controller.admin.supplies.vo.SuppliesCreateReqVO;
import com.sn.platform.module.emergency.controller.admin.supplies.vo.SuppliesExcelVO;
import com.sn.platform.module.emergency.controller.admin.supplies.vo.SuppliesRespVO;
import com.sn.platform.module.emergency.controller.admin.supplies.vo.SuppliesUpdateReqVO;
import com.sn.platform.module.emergency.dal.dataobject.supplies.SuppliesDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 应急物资 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface SuppliesConvert {

    SuppliesConvert INSTANCE = Mappers.getMapper(SuppliesConvert.class);

    SuppliesDO convert(SuppliesCreateReqVO bean);

    SuppliesDO convert(SuppliesUpdateReqVO bean);

    SuppliesRespVO convert(SuppliesDO bean);

    List<SuppliesRespVO> convertList(List<SuppliesDO> list);

    PageResult<SuppliesRespVO> convertPage(PageResult<SuppliesDO> page);

    List<SuppliesExcelVO> convertList02(List<SuppliesDO> list);

}
