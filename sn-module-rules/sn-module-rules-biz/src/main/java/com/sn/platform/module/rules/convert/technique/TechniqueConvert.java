package com.sn.platform.module.rules.convert.technique;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.technique.vo.TechniqueCreateReqVO;
import com.sn.platform.module.rules.controller.admin.technique.vo.TechniqueExcelVO;
import com.sn.platform.module.rules.controller.admin.technique.vo.TechniqueRespVO;
import com.sn.platform.module.rules.controller.admin.technique.vo.TechniqueUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.technique.TechniqueDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 生产工艺 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface TechniqueConvert {

    TechniqueConvert INSTANCE = Mappers.getMapper(TechniqueConvert.class);

    TechniqueDO convert(TechniqueCreateReqVO bean);

    TechniqueDO convert(TechniqueUpdateReqVO bean);

    TechniqueRespVO convert(TechniqueDO bean);

    List<TechniqueRespVO> convertList(List<TechniqueDO> list);

    PageResult<TechniqueRespVO> convertPage(PageResult<TechniqueDO> page);

    List<TechniqueExcelVO> convertList02(List<TechniqueDO> list);

}
