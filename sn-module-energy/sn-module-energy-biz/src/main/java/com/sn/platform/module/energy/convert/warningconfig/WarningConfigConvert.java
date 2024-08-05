package com.sn.platform.module.energy.convert.warningconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.warningconfig.vo.WarningConfigCreateReqVO;
import com.sn.platform.module.energy.controller.admin.warningconfig.vo.WarningConfigExcelVO;
import com.sn.platform.module.energy.controller.admin.warningconfig.vo.WarningConfigRespVO;
import com.sn.platform.module.energy.controller.admin.warningconfig.vo.WarningConfigUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.warningconfig.WarningConfigDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 用能预警配置 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface WarningConfigConvert {

    WarningConfigConvert INSTANCE = Mappers.getMapper(WarningConfigConvert.class);

    WarningConfigDO convert(WarningConfigCreateReqVO bean);

    WarningConfigDO convert(WarningConfigUpdateReqVO bean);

    WarningConfigRespVO convert(WarningConfigDO bean);

    List<WarningConfigRespVO> convertList(List<WarningConfigDO> list);

    PageResult<WarningConfigRespVO> convertPage(PageResult<WarningConfigDO> page);

    List<WarningConfigExcelVO> convertList02(List<WarningConfigDO> list);

}
