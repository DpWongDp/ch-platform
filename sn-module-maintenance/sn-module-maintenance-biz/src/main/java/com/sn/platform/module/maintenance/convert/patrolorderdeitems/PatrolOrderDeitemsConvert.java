package com.sn.platform.module.maintenance.convert.patrolorderdeitems;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdeitems.vo.PatrolOrderDeitemsCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdeitems.vo.PatrolOrderDeitemsExcelVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdeitems.vo.PatrolOrderDeitemsRespVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdeitems.vo.PatrolOrderDeitemsUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolorderdeitems.PatrolOrderDeitemsDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 巡检工单关联设备填写管理 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface PatrolOrderDeitemsConvert {

    PatrolOrderDeitemsConvert INSTANCE = Mappers.getMapper(PatrolOrderDeitemsConvert.class);

    PatrolOrderDeitemsDO convert(PatrolOrderDeitemsCreateReqVO bean);

    PatrolOrderDeitemsDO convert(PatrolOrderDeitemsUpdateReqVO bean);

    PatrolOrderDeitemsRespVO convert(PatrolOrderDeitemsDO bean);

    List<PatrolOrderDeitemsRespVO> convertList(List<PatrolOrderDeitemsDO> list);

    PageResult<PatrolOrderDeitemsRespVO> convertPage(PageResult<PatrolOrderDeitemsDO> page);

    List<PatrolOrderDeitemsExcelVO> convertList02(List<PatrolOrderDeitemsDO> list);

}
