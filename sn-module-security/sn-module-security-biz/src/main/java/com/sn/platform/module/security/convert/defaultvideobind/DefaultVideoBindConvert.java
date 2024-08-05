package com.sn.platform.module.security.convert.defaultvideobind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.defaultvideobind.vo.*;
import com.sn.platform.module.security.dal.dataobject.defaultvideobind.DefaultVideoBindDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 安全管理默认摄像选择 Convert
 *
 * @author ZhangHH
 */
@Mapper
public interface DefaultVideoBindConvert {

    DefaultVideoBindConvert INSTANCE = Mappers.getMapper(DefaultVideoBindConvert.class);

    DefaultVideoBindDO convert(DefaultVideoBindCreateReqVO bean);

    DefaultVideoBindDO convert(DefaultVideoBindUpdateReqVO bean);

    DefaultVideoBindRespVO convert(DefaultVideoBindDO bean);

    List<DefaultVideoBindRespVO> convertList(List<DefaultVideoBindDO> list);

    PageResult<DefaultVideoBindRespVO> convertPage(PageResult<DefaultVideoBindDO> page);

    List<DefaultVideoBindExcelVO> convertList02(List<DefaultVideoBindDO> list);

    DefaultVideoBindDO convert(DefaultVideoBindConfigReqVO bean);

}
