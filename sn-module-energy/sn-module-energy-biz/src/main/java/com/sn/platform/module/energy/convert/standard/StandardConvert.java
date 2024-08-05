package com.sn.platform.module.energy.convert.standard;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.standard.vo.StandardCreateReqVO;
import com.sn.platform.module.energy.controller.admin.standard.vo.StandardExcelVO;
import com.sn.platform.module.energy.controller.admin.standard.vo.StandardRespVO;
import com.sn.platform.module.energy.controller.admin.standard.vo.StandardUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.standard.StandardDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 基准值配置 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface StandardConvert {

    StandardConvert INSTANCE = Mappers.getMapper(StandardConvert.class);

    StandardDO convert(StandardCreateReqVO bean);

    StandardDO convert(StandardUpdateReqVO bean);

    StandardRespVO convert(StandardDO bean);

    List<StandardRespVO> convertList(List<StandardDO> list);

    PageResult<StandardRespVO> convertPage(PageResult<StandardDO> page);

    List<StandardExcelVO> convertList02(List<StandardDO> list);

}
