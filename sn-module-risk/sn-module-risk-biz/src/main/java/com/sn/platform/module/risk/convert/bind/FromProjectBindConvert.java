package com.sn.platform.module.risk.convert.bind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.bind.vo.FormProjectBindCreateReqVO;
import com.sn.platform.module.risk.controller.admin.bind.vo.FormProjectBindExcelVO;
import com.sn.platform.module.risk.controller.admin.bind.vo.FormProjectBindRespVO;
import com.sn.platform.module.risk.controller.admin.bind.vo.FormProjectBindUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.bind.FormProjectBindDO;
import com.sn.platform.module.risk.dal.dataobject.form.FormInfoDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 风险-项目检查表&检查项目关系 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface FromProjectBindConvert {

    FromProjectBindConvert INSTANCE = Mappers.getMapper(FromProjectBindConvert.class);

    FormProjectBindDO convert(FormProjectBindCreateReqVO bean);

    FormProjectBindDO convert(FormProjectBindUpdateReqVO bean);

    FormProjectBindRespVO convert(FormProjectBindDO bean);

    List<FormProjectBindRespVO> convertList(List<FormProjectBindDO> list);

    PageResult<FormProjectBindRespVO> convertPage(PageResult<FormProjectBindDO> page);

    List<FormProjectBindExcelVO> convertList02(List<FormProjectBindDO> list);

    @Mapping(target = "infoId", source = "infoDO.id")
    @Mapping(target = "itemId", source = "itemId")
    FormProjectBindCreateReqVO convert(FormInfoDO infoDO, Long itemId);

}
