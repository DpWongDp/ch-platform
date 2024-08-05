package com.sn.platform.module.maintenance.convert.patrolstandarditems;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.patrolstandarditems.vo.PatrolStandardItemsCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolstandarditems.vo.PatrolStandardItemsExcelVO;
import com.sn.platform.module.maintenance.controller.admin.patrolstandarditems.vo.PatrolStandardItemsRespVO;
import com.sn.platform.module.maintenance.controller.admin.patrolstandarditems.vo.PatrolStandardItemsUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolstandarditems.PatrolStandardItemsDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 维保标准关联项目表(保养,巡检) Convert
 *
 * @author 广西文船
 */
@Mapper
public interface PatrolStandardItemsConvert {

    PatrolStandardItemsConvert INSTANCE = Mappers.getMapper(PatrolStandardItemsConvert.class);

    PatrolStandardItemsDO convert(PatrolStandardItemsCreateReqVO bean);

    PatrolStandardItemsDO convert(PatrolStandardItemsUpdateReqVO bean);

    PatrolStandardItemsRespVO convert(PatrolStandardItemsDO bean);

    List<PatrolStandardItemsRespVO> convertList(List<PatrolStandardItemsDO> list);

    PageResult<PatrolStandardItemsRespVO> convertPage(PageResult<PatrolStandardItemsDO> page);

    List<PatrolStandardItemsExcelVO> convertList02(List<PatrolStandardItemsDO> list);

}
