package com.sn.platform.module.emergency.convert.proposaluser;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.emergency.controller.admin.proposaluser.vo.ProposalUserCreateReqVO;
import com.sn.platform.module.emergency.controller.admin.proposaluser.vo.ProposalUserExcelVO;
import com.sn.platform.module.emergency.controller.admin.proposaluser.vo.ProposalUserRespVO;
import com.sn.platform.module.emergency.controller.admin.proposaluser.vo.ProposalUserUpdateReqVO;
import com.sn.platform.module.emergency.dal.dataobject.proposaluser.ProposalUserDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 应急预案关联人员 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface ProposalUserConvert {

    ProposalUserConvert INSTANCE = Mappers.getMapper(ProposalUserConvert.class);

    ProposalUserDO convert(ProposalUserCreateReqVO bean);

    ProposalUserDO convert(ProposalUserUpdateReqVO bean);

    ProposalUserRespVO convert(ProposalUserDO bean);

    List<ProposalUserRespVO> convertList(List<ProposalUserDO> list);

    PageResult<ProposalUserRespVO> convertPage(PageResult<ProposalUserDO> page);

    List<ProposalUserExcelVO> convertList02(List<ProposalUserDO> list);

}
