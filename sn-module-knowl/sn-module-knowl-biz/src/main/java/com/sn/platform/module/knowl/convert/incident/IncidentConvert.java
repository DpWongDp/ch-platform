package com.sn.platform.module.knowl.convert.incident;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.incident.vo.IncidentCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.incident.vo.IncidentExcelVO;
import com.sn.platform.module.knowl.controller.admin.incident.vo.IncidentRespVO;
import com.sn.platform.module.knowl.controller.admin.incident.vo.IncidentUpdateReqVO;
import com.sn.platform.module.knowl.dal.dataobject.incident.IncidentDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 安全知识事故案例库 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface IncidentConvert {

    IncidentConvert INSTANCE = Mappers.getMapper(IncidentConvert.class);

    IncidentDO convert(IncidentCreateReqVO bean);

    IncidentDO convert(IncidentUpdateReqVO bean);

    IncidentRespVO convert(IncidentDO bean);

    List<IncidentRespVO> convertList(List<IncidentDO> list);

    PageResult<IncidentRespVO> convertPage(PageResult<IncidentDO> page);

    List<IncidentExcelVO> convertList02(List<IncidentDO> list);

}
