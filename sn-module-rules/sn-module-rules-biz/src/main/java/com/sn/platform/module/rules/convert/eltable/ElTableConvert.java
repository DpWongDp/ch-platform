package com.sn.platform.module.rules.convert.eltable;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.eltable.vo.ElTableCreateReqVO;
import com.sn.platform.module.rules.controller.admin.eltable.vo.ElTableExcelVO;
import com.sn.platform.module.rules.controller.admin.eltable.vo.ElTableRespVO;
import com.sn.platform.module.rules.controller.admin.eltable.vo.ElTableUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.eltable.ElTableDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 规格引擎EL表达式 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface ElTableConvert {

    ElTableConvert INSTANCE = Mappers.getMapper(ElTableConvert.class);

    ElTableDO convert(ElTableCreateReqVO bean);

    ElTableDO convert(ElTableUpdateReqVO bean);

    ElTableRespVO convert(ElTableDO bean);

    List<ElTableRespVO> convertList(List<ElTableDO> list);

    PageResult<ElTableRespVO> convertPage(PageResult<ElTableDO> page);

    List<ElTableExcelVO> convertList02(List<ElTableDO> list);

}
