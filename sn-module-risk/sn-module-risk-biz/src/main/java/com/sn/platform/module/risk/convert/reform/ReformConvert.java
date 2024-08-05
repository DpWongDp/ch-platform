package com.sn.platform.module.risk.convert.reform;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.reform.vo.ReformCreateReqVO;
import com.sn.platform.module.risk.controller.admin.reform.vo.ReformExcelVO;
import com.sn.platform.module.risk.controller.admin.reform.vo.ReformRespVO;
import com.sn.platform.module.risk.controller.admin.reform.vo.ReformUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.reform.ReformDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 风险-隐患整改 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface ReformConvert {

    ReformConvert INSTANCE = Mappers.getMapper(ReformConvert.class);

    ReformDO convert(ReformCreateReqVO bean);

    ReformDO convert(ReformUpdateReqVO bean);

    ReformRespVO convert(ReformDO bean);

    List<ReformRespVO> convertList(List<ReformDO> list);

    PageResult<ReformRespVO> convertPage(PageResult<ReformDO> page);

    List<ReformExcelVO> convertList02(List<ReformDO> list);

}
