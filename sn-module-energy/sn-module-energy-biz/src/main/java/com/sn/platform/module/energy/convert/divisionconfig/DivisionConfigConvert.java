package com.sn.platform.module.energy.convert.divisionconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.divisionconfig.vo.DivisionConfigCreateReqVO;
import com.sn.platform.module.energy.controller.admin.divisionconfig.vo.DivisionConfigExcelVO;
import com.sn.platform.module.energy.controller.admin.divisionconfig.vo.DivisionConfigRespVO;
import com.sn.platform.module.energy.controller.admin.divisionconfig.vo.DivisionConfigUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.divisionconfig.DivisionConfigDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 产值录入管理 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface DivisionConfigConvert {

    DivisionConfigConvert INSTANCE = Mappers.getMapper(DivisionConfigConvert.class);

    DivisionConfigDO convert(DivisionConfigCreateReqVO bean);

    DivisionConfigDO convert(DivisionConfigUpdateReqVO bean);

    DivisionConfigRespVO convert(DivisionConfigDO bean);

    List<DivisionConfigRespVO> convertList(List<DivisionConfigDO> list);

    PageResult<DivisionConfigRespVO> convertPage(PageResult<DivisionConfigDO> page);

    List<DivisionConfigExcelVO> convertList02(List<DivisionConfigDO> list);

}
