package com.sn.platform.module.maintenance.convert.patrolplandevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.patrolplandevice.vo.PatrolPlanDeviceCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolplandevice.vo.PatrolPlanDeviceExcelVO;
import com.sn.platform.module.maintenance.controller.admin.patrolplandevice.vo.PatrolPlanDeviceRespVO;
import com.sn.platform.module.maintenance.controller.admin.patrolplandevice.vo.PatrolPlanDeviceUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolplandevice.PatrolPlanDeviceDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 巡检关联设备 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface PatrolPlanDeviceConvert {

    PatrolPlanDeviceConvert INSTANCE = Mappers.getMapper(PatrolPlanDeviceConvert.class);

    PatrolPlanDeviceDO convert(PatrolPlanDeviceCreateReqVO bean);

    PatrolPlanDeviceDO convert(PatrolPlanDeviceUpdateReqVO bean);

    PatrolPlanDeviceRespVO convert(PatrolPlanDeviceDO bean);

    List<PatrolPlanDeviceRespVO> convertList(List<PatrolPlanDeviceDO> list);

    PageResult<PatrolPlanDeviceRespVO> convertPage(PageResult<PatrolPlanDeviceDO> page);

    List<PatrolPlanDeviceExcelVO> convertList02(List<PatrolPlanDeviceDO> list);

}
