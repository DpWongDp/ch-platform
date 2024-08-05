package com.sn.platform.module.emergency.convert.team;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.emergency.controller.admin.team.vo.TeamCreateReqVO;
import com.sn.platform.module.emergency.controller.admin.team.vo.TeamExcelVO;
import com.sn.platform.module.emergency.controller.admin.team.vo.TeamRespVO;
import com.sn.platform.module.emergency.controller.admin.team.vo.TeamUpdateReqVO;
import com.sn.platform.module.emergency.dal.dataobject.team.TeamDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 应急队伍 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface TeamConvert {

    TeamConvert INSTANCE = Mappers.getMapper(TeamConvert.class);

    TeamDO convert(TeamCreateReqVO bean);

    TeamDO convert(TeamUpdateReqVO bean);

    TeamRespVO convert(TeamDO bean);

    List<TeamRespVO> convertList(List<TeamDO> list);

    PageResult<TeamRespVO> convertPage(PageResult<TeamDO> page);

    List<TeamExcelVO> convertList02(List<TeamDO> list);
}
