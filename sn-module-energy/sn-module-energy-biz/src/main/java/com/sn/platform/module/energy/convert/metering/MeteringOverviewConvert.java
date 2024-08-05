package com.sn.platform.module.energy.convert.metering;

import com.sn.platform.module.energy.api.metering.dto.MeteringOverviewAnalysisRespDTO;
import com.sn.platform.module.energy.api.metering.dto.MeteringOverviewReqDTO;
import com.sn.platform.module.energy.controller.admin.metering.vo.MeteringOverviewAnalysisRespVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.MeteringOverviewReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author LLD
 * @date 2024/1/12
 */
@Mapper
public interface MeteringOverviewConvert {

    MeteringOverviewConvert INSTANCE = Mappers.getMapper(MeteringOverviewConvert.class);

    MeteringOverviewReqVO convert(MeteringOverviewReqDTO dto);

    List<MeteringOverviewAnalysisRespDTO> covertList(List<MeteringOverviewAnalysisRespVO> list);
}
