package com.sn.platform.module.maintenance.convert.patrolorderdevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo.PatrolOrderDeviceCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo.PatrolOrderDeviceExcelVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo.PatrolOrderDeviceRespVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo.PatrolOrderDeviceUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolorderdevice.PatrolOrderDeviceDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 巡检工单关联设备管理 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface PatrolOrderDeviceConvert {

    PatrolOrderDeviceConvert INSTANCE = Mappers.getMapper(PatrolOrderDeviceConvert.class);

    PatrolOrderDeviceDO convert(PatrolOrderDeviceCreateReqVO bean);

    PatrolOrderDeviceDO convert(PatrolOrderDeviceUpdateReqVO bean);

    PatrolOrderDeviceRespVO convert(PatrolOrderDeviceDO bean);

    List<PatrolOrderDeviceRespVO> convertList(List<PatrolOrderDeviceDO> list);

    PageResult<PatrolOrderDeviceRespVO> convertPage(PageResult<PatrolOrderDeviceDO> page);

    List<PatrolOrderDeviceExcelVO> convertList02(List<PatrolOrderDeviceDO> list);

}
