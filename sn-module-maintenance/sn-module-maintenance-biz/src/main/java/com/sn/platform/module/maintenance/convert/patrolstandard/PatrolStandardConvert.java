package com.sn.platform.module.maintenance.convert.patrolstandard;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.patrolstandard.vo.PatrolStandardCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolstandard.vo.PatrolStandardExcelVO;
import com.sn.platform.module.maintenance.controller.admin.patrolstandard.vo.PatrolStandardRespVO;
import com.sn.platform.module.maintenance.controller.admin.patrolstandard.vo.PatrolStandardUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolstandard.PatrolStandardDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 巡检标准配置 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface PatrolStandardConvert {

    PatrolStandardConvert INSTANCE = Mappers.getMapper(PatrolStandardConvert.class);

    PatrolStandardDO convert(PatrolStandardCreateReqVO bean);

    PatrolStandardDO convert(PatrolStandardUpdateReqVO bean);

    PatrolStandardRespVO convert(PatrolStandardDO bean);

    List<PatrolStandardRespVO> convertList(List<PatrolStandardDO> list);

    PageResult<PatrolStandardRespVO> convertPage(PageResult<PatrolStandardDO> page);

    List<PatrolStandardExcelVO> convertList02(List<PatrolStandardDO> list);

}
