package com.sn.platform.module.knowl.convert.others;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.others.vo.OthersCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.others.vo.OthersExcelVO;
import com.sn.platform.module.knowl.controller.admin.others.vo.OthersRespVO;
import com.sn.platform.module.knowl.controller.admin.others.vo.OthersUpdateReqVO;
import com.sn.platform.module.knowl.dal.dataobject.others.OthersDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 安全知识其他库 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface OthersConvert {

    OthersConvert INSTANCE = Mappers.getMapper(OthersConvert.class);

    OthersDO convert(OthersCreateReqVO bean);

    OthersDO convert(OthersUpdateReqVO bean);

    OthersRespVO convert(OthersDO bean);

    List<OthersRespVO> convertList(List<OthersDO> list);

    PageResult<OthersRespVO> convertPage(PageResult<OthersDO> page);

    List<OthersExcelVO> convertList02(List<OthersDO> list);

}
