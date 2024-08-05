package com.sn.platform.module.energy.convert.realbookvalue;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.realbookvalue.vo.RealBookValueCreateReqVO;
import com.sn.platform.module.energy.controller.admin.realbookvalue.vo.RealBookValueExcelVO;
import com.sn.platform.module.energy.controller.admin.realbookvalue.vo.RealBookValueRespVO;
import com.sn.platform.module.energy.controller.admin.realbookvalue.vo.RealBookValueUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.realbookvalue.RealBookValueDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 实际产值 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface RealBookValueConvert {

    RealBookValueConvert INSTANCE = Mappers.getMapper(RealBookValueConvert.class);

    RealBookValueDO convert(RealBookValueCreateReqVO bean);

    RealBookValueDO convert(RealBookValueUpdateReqVO bean);

    RealBookValueRespVO convert(RealBookValueDO bean);

    List<RealBookValueRespVO> convertList(List<RealBookValueDO> list);

    PageResult<RealBookValueRespVO> convertPage(PageResult<RealBookValueDO> page);

    List<RealBookValueExcelVO> convertList02(List<RealBookValueDO> list);

}
