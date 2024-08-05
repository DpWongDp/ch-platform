package com.sn.platform.module.emergency.convert.drilllogs;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.emergency.api.emergency.dto.DrillLogsRespDTO;
import com.sn.platform.module.emergency.controller.admin.drilllogs.vo.DrillLogsCreateReqVO;
import com.sn.platform.module.emergency.controller.admin.drilllogs.vo.DrillLogsExcelVO;
import com.sn.platform.module.emergency.controller.admin.drilllogs.vo.DrillLogsRespVO;
import com.sn.platform.module.emergency.controller.admin.drilllogs.vo.DrillLogsUpdateReqVO;
import com.sn.platform.module.emergency.dal.dataobject.drilllogs.DrillLogsDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 应急演练记录管理 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface DrillLogsConvert {

    DrillLogsConvert INSTANCE = Mappers.getMapper(DrillLogsConvert.class);

    DrillLogsDO convert(DrillLogsCreateReqVO bean);

    DrillLogsDO convert(DrillLogsUpdateReqVO bean);

    DrillLogsRespVO convert(DrillLogsDO bean);

    List<DrillLogsRespVO> convertList(List<DrillLogsDO> list);

    PageResult<DrillLogsRespVO> convertPage(PageResult<DrillLogsDO> page);

    List<DrillLogsExcelVO> convertList02(List<DrillLogsDO> list);

    DrillLogsRespDTO convertDTO(DrillLogsDO bean);
}
