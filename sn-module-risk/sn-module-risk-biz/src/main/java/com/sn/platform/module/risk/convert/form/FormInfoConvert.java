package com.sn.platform.module.risk.convert.form;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.form.vo.*;
import com.sn.platform.module.risk.dal.dataobject.form.FormInfoDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 风险-检查 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface FormInfoConvert {

    FormInfoConvert INSTANCE = Mappers.getMapper(FormInfoConvert.class);

    FormInfoDO convert(FormInfoCreateReqVO bean);

    FormInfoDO convert(FormInfoUpdateReqVO bean);

    FormInfoRespVO convert(FormInfoDO bean);

    List<FormInfoRespVO> convertList(List<FormInfoDO> list);

    PageResult<FormInfoRespVO> convertPage(PageResult<FormInfoDO> page);

    List<FormInfoExcelVO> convertList02(List<FormInfoDO> list);

    FormInfoDO convert(FormInfoImportExcelVO importFormInfo);
}
