package com.sn.platform.module.energy.convert.carbontarget;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbontarget.vo.CarbonTargetCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbontarget.vo.CarbonTargetExcelVO;
import com.sn.platform.module.energy.controller.admin.carbontarget.vo.CarbonTargetRespVO;
import com.sn.platform.module.energy.controller.admin.carbontarget.vo.CarbonTargetUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbontarget.CarbonTargetDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 碳目标管理 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface CarbonTargetConvert {

    CarbonTargetConvert INSTANCE = Mappers.getMapper(CarbonTargetConvert.class);

    CarbonTargetDO convert(CarbonTargetCreateReqVO bean);

    CarbonTargetDO convert(CarbonTargetUpdateReqVO bean);

    CarbonTargetRespVO convert(CarbonTargetDO bean);

    List<CarbonTargetRespVO> convertList(List<CarbonTargetDO> list);

    PageResult<CarbonTargetRespVO> convertPage(PageResult<CarbonTargetDO> page);

    List<CarbonTargetExcelVO> convertList02(List<CarbonTargetDO> list);

}
