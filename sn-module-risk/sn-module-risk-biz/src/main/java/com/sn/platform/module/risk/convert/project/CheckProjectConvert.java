package com.sn.platform.module.risk.convert.project;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.project.vo.*;
import com.sn.platform.module.risk.dal.dataobject.project.CheckProjectDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 风险-检查项目 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface CheckProjectConvert {

    CheckProjectConvert INSTANCE = Mappers.getMapper(CheckProjectConvert.class);

    CheckProjectDO convert(CheckProjectCreateReqVO bean);

    CheckProjectDO convert(CheckProjectUpdateReqVO bean);

    CheckProjectRespVO convert(CheckProjectDO bean);

    List<CheckProjectRespVO> convertList(List<CheckProjectDO> list);

    PageResult<CheckProjectRespVO> convertPage(PageResult<CheckProjectDO> page);

    List<CheckProjectExcelVO> convertList02(List<CheckProjectDO> list);

    CheckProjectDO convert(CheckProjectImportExcelVO project);
}
