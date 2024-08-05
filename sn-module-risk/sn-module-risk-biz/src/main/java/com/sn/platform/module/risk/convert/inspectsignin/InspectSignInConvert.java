package com.sn.platform.module.risk.convert.inspectsignin;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.inspectsignin.vo.InspectSignInCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectsignin.vo.InspectSignInExcelVO;
import com.sn.platform.module.risk.controller.admin.inspectsignin.vo.InspectSignInRespVO;
import com.sn.platform.module.risk.controller.admin.inspectsignin.vo.InspectSignInUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectsignin.InspectSignInDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 检查人员签到 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface InspectSignInConvert {

    InspectSignInConvert INSTANCE = Mappers.getMapper(InspectSignInConvert.class);

    InspectSignInDO convert(InspectSignInCreateReqVO bean);

    InspectSignInDO convert(InspectSignInUpdateReqVO bean);

    InspectSignInRespVO convert(InspectSignInDO bean);

    List<InspectSignInRespVO> convertList(List<InspectSignInDO> list);

    PageResult<InspectSignInRespVO> convertPage(PageResult<InspectSignInDO> page);

    List<InspectSignInExcelVO> convertList02(List<InspectSignInDO> list);

}
