package com.sn.platform.module.energy.convert.carbondataconfiguration;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo.CarbonDataConfigurationCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo.CarbonDataConfigurationExcelVO;
import com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo.CarbonDataConfigurationRespVO;
import com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo.CarbonDataConfigurationUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbondataconfiguration.CarbonDataConfigurationDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 碳数据配置关联 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface CarbonDataConfigurationConvert {

    CarbonDataConfigurationConvert INSTANCE = Mappers.getMapper(CarbonDataConfigurationConvert.class);

    CarbonDataConfigurationDO convert(CarbonDataConfigurationCreateReqVO bean);

    CarbonDataConfigurationDO convert(CarbonDataConfigurationUpdateReqVO bean);

    CarbonDataConfigurationRespVO convert(CarbonDataConfigurationDO bean);

    List<CarbonDataConfigurationRespVO> convertList(List<CarbonDataConfigurationDO> list);

    PageResult<CarbonDataConfigurationRespVO> convertPage(PageResult<CarbonDataConfigurationDO> page);

    List<CarbonDataConfigurationExcelVO> convertList02(List<CarbonDataConfigurationDO> list);

}
