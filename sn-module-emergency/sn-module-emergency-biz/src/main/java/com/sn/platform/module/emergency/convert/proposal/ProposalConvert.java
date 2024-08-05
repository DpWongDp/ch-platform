package com.sn.platform.module.emergency.convert.proposal;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.emergency.controller.admin.proposal.vo.ProposalCreateReqVO;
import com.sn.platform.module.emergency.controller.admin.proposal.vo.ProposalExcelVO;
import com.sn.platform.module.emergency.controller.admin.proposal.vo.ProposalRespVO;
import com.sn.platform.module.emergency.controller.admin.proposal.vo.ProposalUpdateReqVO;
import com.sn.platform.module.emergency.dal.dataobject.proposal.ProposalDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 应急预案管理 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface ProposalConvert {

    ProposalConvert INSTANCE = Mappers.getMapper(ProposalConvert.class);

    ProposalDO convert(ProposalCreateReqVO bean);

    ProposalDO convert(ProposalUpdateReqVO bean);

    ProposalRespVO convert(ProposalDO bean);

    List<ProposalRespVO> convertList(List<ProposalDO> list);

    PageResult<ProposalRespVO> convertPage(PageResult<ProposalDO> page);

    List<ProposalExcelVO> convertList02(List<ProposalDO> list);

}
