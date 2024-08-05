package com.sn.platform.module.security.convert.blacklistwhitelist;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo.BlacklistWhitelistCreateReqVO;
import com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo.BlacklistWhitelistExcelVO;
import com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo.BlacklistWhitelistRespVO;
import com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo.BlacklistWhitelistUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.blacklistwhitelist.BlacklistWhitelistDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 黑白名单管理 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface BlacklistWhitelistConvert {

    BlacklistWhitelistConvert INSTANCE = Mappers.getMapper(BlacklistWhitelistConvert.class);

    BlacklistWhitelistDO convert(BlacklistWhitelistCreateReqVO bean);

    BlacklistWhitelistDO convert(BlacklistWhitelistUpdateReqVO bean);

    BlacklistWhitelistRespVO convert(BlacklistWhitelistDO bean);

    List<BlacklistWhitelistRespVO> convertList(List<BlacklistWhitelistDO> list);

    PageResult<BlacklistWhitelistRespVO> convertPage(PageResult<BlacklistWhitelistDO> page);

    List<BlacklistWhitelistExcelVO> convertList02(List<BlacklistWhitelistDO> list);

}
