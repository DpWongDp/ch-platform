package com.sn.platform.module.energy.convert.warningthreshold;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.warningthreshold.vo.WarningThresholdCreateReqVO;
import com.sn.platform.module.energy.controller.admin.warningthreshold.vo.WarningThresholdExcelVO;
import com.sn.platform.module.energy.controller.admin.warningthreshold.vo.WarningThresholdRespVO;
import com.sn.platform.module.energy.controller.admin.warningthreshold.vo.WarningThresholdUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.warningthreshold.WarningThresholdDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 预警阈值 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface WarningThresholdConvert {

    WarningThresholdConvert INSTANCE = Mappers.getMapper(WarningThresholdConvert.class);

    WarningThresholdDO convert(WarningThresholdCreateReqVO bean);

    WarningThresholdDO convert(WarningThresholdUpdateReqVO bean);

    WarningThresholdRespVO convert(WarningThresholdDO bean);

    List<WarningThresholdRespVO> convertList(List<WarningThresholdDO> list);

    PageResult<WarningThresholdRespVO> convertPage(PageResult<WarningThresholdDO> page);

    List<WarningThresholdExcelVO> convertList02(List<WarningThresholdDO> list);

}
