package com.sn.platform.module.energy.convert.carbonneutralizeelectricity;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo.CarbonNeutralizeElectricityCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo.CarbonNeutralizeElectricityExcelVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo.CarbonNeutralizeElectricityRespVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo.CarbonNeutralizeElectricityUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbonneutralizeelectricity.CarbonNeutralizeElectricityDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 碳中和-充电/光伏 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface CarbonNeutralizeElectricityConvert {

    CarbonNeutralizeElectricityConvert INSTANCE = Mappers.getMapper(CarbonNeutralizeElectricityConvert.class);

    CarbonNeutralizeElectricityDO convert(CarbonNeutralizeElectricityCreateReqVO bean);

    CarbonNeutralizeElectricityDO convert(CarbonNeutralizeElectricityUpdateReqVO bean);

    CarbonNeutralizeElectricityRespVO convert(CarbonNeutralizeElectricityDO bean);

    List<CarbonNeutralizeElectricityRespVO> convertList(List<CarbonNeutralizeElectricityDO> list);

    PageResult<CarbonNeutralizeElectricityRespVO> convertPage(PageResult<CarbonNeutralizeElectricityDO> page);

    List<CarbonNeutralizeElectricityExcelVO> convertList02(List<CarbonNeutralizeElectricityDO> list);

}
