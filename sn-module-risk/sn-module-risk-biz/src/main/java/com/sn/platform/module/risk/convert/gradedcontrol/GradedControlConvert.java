package com.sn.platform.module.risk.convert.gradedcontrol;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.gradedcontrol.vo.GradedControlCreateReqVO;
import com.sn.platform.module.risk.controller.admin.gradedcontrol.vo.GradedControlExcelVO;
import com.sn.platform.module.risk.controller.admin.gradedcontrol.vo.GradedControlRespVO;
import com.sn.platform.module.risk.controller.admin.gradedcontrol.vo.GradedControlUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.gradedcontrol.GradedControlDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 风险分级管控 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface GradedControlConvert {

    GradedControlConvert INSTANCE = Mappers.getMapper(GradedControlConvert.class);

    GradedControlDO convert(GradedControlCreateReqVO bean);

    GradedControlDO convert(GradedControlUpdateReqVO bean);

    GradedControlRespVO convert(GradedControlDO bean);

    List<GradedControlRespVO> convertList(List<GradedControlDO> list);

    PageResult<GradedControlRespVO> convertPage(PageResult<GradedControlDO> page);

    List<GradedControlExcelVO> convertList02(List<GradedControlDO> list);

}
