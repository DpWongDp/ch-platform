package com.sn.platform.module.energy.convert.efficiencyconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.efficiencyconfig.vo.*;
import com.sn.platform.module.energy.dal.dataobject.efficiencyconfig.EfficiencyConfigDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 能效目标管理 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface EfficiencyConfigConvert {

    EfficiencyConfigConvert INSTANCE = Mappers.getMapper(EfficiencyConfigConvert.class);

    EfficiencyConfigDO convert(EfficiencyConfigCreateReqVO bean);

    EfficiencyConfigDO convert(EfficiencyConfigUpdateReqVO bean);

    EfficiencyConfigRespVO convert(EfficiencyConfigDO bean);

    EfficiencyDeviceAnalysisRespVO convertDevice(EfficiencyConfigDO bean);

    List<EfficiencyConfigRespVO> convertList(List<EfficiencyConfigDO> list);

    PageResult<EfficiencyConfigRespVO> convertPage(PageResult<EfficiencyConfigDO> page);

    List<EfficiencyConfigExcelVO> convertList02(List<EfficiencyConfigDO> list);
    List<EfficiencyConfigAnalysisExcelVO> convertList04(List<EfficiencyConfigAnalysisRespVO> list);
    List<EfficiencyEnergyAnalysisExcelVO> convertList03(List<EfficiencyConfigAnalysisRespVO> list);
    List<EfficiencyEnergyDeviceExcelVO> convertDeviceList01(List<EfficiencyDeviceAnalysisRespVO> list);
    List<EfficiencyDeviceAnalysisExcelVO> convertDeviceList02(List<EfficiencyDeviceAnalysisRespVO> list);
    List<EfficiencyDeviceAnalysisRespVO> convertList05(List<EfficiencyConfigDO> list);
    List<EfficiencyConfigAnalysisRespVO> convertList06(List<EfficiencyConfigDO> list);
}
