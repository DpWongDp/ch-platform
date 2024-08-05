package com.sn.platform.module.knowl.convert.laws;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.laws.vo.LawsCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.laws.vo.LawsExcelVO;
import com.sn.platform.module.knowl.controller.admin.laws.vo.LawsRespVO;
import com.sn.platform.module.knowl.controller.admin.laws.vo.LawsUpdateReqVO;
import com.sn.platform.module.knowl.dal.dataobject.laws.LawsDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 安全知识法规库 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface LawsConvert {

    LawsConvert INSTANCE = Mappers.getMapper(LawsConvert.class);

    LawsDO convert(LawsCreateReqVO bean);

    LawsDO convert(LawsUpdateReqVO bean);

    LawsRespVO convert(LawsDO bean);

    List<LawsRespVO> convertList(List<LawsDO> list);

    PageResult<LawsRespVO> convertPage(PageResult<LawsDO> page);

    List<LawsExcelVO> convertList02(List<LawsDO> list);

}
