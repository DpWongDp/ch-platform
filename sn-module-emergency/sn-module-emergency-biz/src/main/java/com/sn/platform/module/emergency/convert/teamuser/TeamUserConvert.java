package com.sn.platform.module.emergency.convert.teamuser;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.emergency.controller.admin.teamuser.vo.TeamUserCreateReqVO;
import com.sn.platform.module.emergency.controller.admin.teamuser.vo.TeamUserExcelVO;
import com.sn.platform.module.emergency.controller.admin.teamuser.vo.TeamUserRespVO;
import com.sn.platform.module.emergency.controller.admin.teamuser.vo.TeamUserUpdateReqVO;
import com.sn.platform.module.emergency.dal.dataobject.teamuser.TeamUserDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 应急队伍关联人员 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface TeamUserConvert {

    TeamUserConvert INSTANCE = Mappers.getMapper(TeamUserConvert.class);

    TeamUserDO convert(TeamUserCreateReqVO bean);

    TeamUserDO convert(TeamUserUpdateReqVO bean);

    TeamUserRespVO convert(TeamUserDO bean);

    List<TeamUserRespVO> convertList(List<TeamUserDO> list);

    PageResult<TeamUserRespVO> convertPage(PageResult<TeamUserDO> page);

    List<TeamUserExcelVO> convertList02(List<TeamUserDO> list);

}
