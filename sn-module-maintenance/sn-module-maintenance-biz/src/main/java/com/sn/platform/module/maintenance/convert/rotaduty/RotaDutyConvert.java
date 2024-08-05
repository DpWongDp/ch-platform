package com.sn.platform.module.maintenance.convert.rotaduty;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.api.rotaduty.dto.RotaDutyRespDTO;
import com.sn.platform.module.maintenance.controller.admin.rotaduty.vo.RotaDutyCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.rotaduty.vo.RotaDutyExcelVO;
import com.sn.platform.module.maintenance.controller.admin.rotaduty.vo.RotaDutyRespVO;
import com.sn.platform.module.maintenance.controller.admin.rotaduty.vo.RotaDutyUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.rotaduty.RotaDutyDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 值班管理 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface RotaDutyConvert {

    RotaDutyConvert INSTANCE = Mappers.getMapper(RotaDutyConvert.class);

    RotaDutyDO convert(RotaDutyCreateReqVO bean);

    RotaDutyDO convert(RotaDutyUpdateReqVO bean);

    RotaDutyRespVO convert(RotaDutyDO bean);

    List<RotaDutyRespVO> convertList(List<RotaDutyDO> list);

    PageResult<RotaDutyRespVO> convertPage(PageResult<RotaDutyDO> page);

    List<RotaDutyExcelVO> convertList02(List<RotaDutyDO> list);

    List<RotaDutyRespDTO> convertListDTO(List<RotaDutyDO> list);
}
