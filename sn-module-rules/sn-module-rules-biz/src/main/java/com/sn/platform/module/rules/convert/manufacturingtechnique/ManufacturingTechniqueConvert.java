package com.sn.platform.module.rules.convert.manufacturingtechnique;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.manufacturingtechnique.vo.ManufacturingTechniqueCreateReqVO;
import com.sn.platform.module.rules.controller.admin.manufacturingtechnique.vo.ManufacturingTechniqueExcelVO;
import com.sn.platform.module.rules.controller.admin.manufacturingtechnique.vo.ManufacturingTechniqueRespVO;
import com.sn.platform.module.rules.controller.admin.manufacturingtechnique.vo.ManufacturingTechniqueUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.manufacturingtechnique.ManufacturingTechniqueDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * MES生产工艺 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface ManufacturingTechniqueConvert {

    ManufacturingTechniqueConvert INSTANCE = Mappers.getMapper(ManufacturingTechniqueConvert.class);

    ManufacturingTechniqueDO convert(ManufacturingTechniqueCreateReqVO bean);

    ManufacturingTechniqueDO convert(ManufacturingTechniqueUpdateReqVO bean);

    ManufacturingTechniqueRespVO convert(ManufacturingTechniqueDO bean);

    List<ManufacturingTechniqueRespVO> convertList(List<ManufacturingTechniqueDO> list);

    PageResult<ManufacturingTechniqueRespVO> convertPage(PageResult<ManufacturingTechniqueDO> page);

    List<ManufacturingTechniqueExcelVO> convertList02(List<ManufacturingTechniqueDO> list);

}
