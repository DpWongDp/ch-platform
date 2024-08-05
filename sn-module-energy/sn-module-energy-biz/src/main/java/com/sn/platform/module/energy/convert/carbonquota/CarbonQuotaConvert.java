package com.sn.platform.module.energy.convert.carbonquota;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbonquota.vo.CarbonQuotaCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbonquota.vo.CarbonQuotaExcelVO;
import com.sn.platform.module.energy.controller.admin.carbonquota.vo.CarbonQuotaRespVO;
import com.sn.platform.module.energy.controller.admin.carbonquota.vo.CarbonQuotaUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbonquota.CarbonQuotaDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 碳配额 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface CarbonQuotaConvert {

    CarbonQuotaConvert INSTANCE = Mappers.getMapper(CarbonQuotaConvert.class);

    CarbonQuotaDO convert(CarbonQuotaCreateReqVO bean);

    CarbonQuotaDO convert(CarbonQuotaUpdateReqVO bean);

    CarbonQuotaRespVO convert(CarbonQuotaDO bean);

    List<CarbonQuotaRespVO> convertList(List<CarbonQuotaDO> list);

    PageResult<CarbonQuotaRespVO> convertPage(PageResult<CarbonQuotaDO> page);

    List<CarbonQuotaExcelVO> convertList02(List<CarbonQuotaDO> list);

}
