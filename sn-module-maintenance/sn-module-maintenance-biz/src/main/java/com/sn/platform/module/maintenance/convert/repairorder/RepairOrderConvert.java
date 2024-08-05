package com.sn.platform.module.maintenance.convert.repairorder;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.repairorder.vo.RepairOrderCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.repairorder.vo.RepairOrderExcelVO;
import com.sn.platform.module.maintenance.controller.admin.repairorder.vo.RepairOrderRespVO;
import com.sn.platform.module.maintenance.controller.admin.repairorder.vo.RepairOrderUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.repairorder.RepairOrderDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 保修工单管理 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface RepairOrderConvert {

    RepairOrderConvert INSTANCE = Mappers.getMapper(RepairOrderConvert.class);

    RepairOrderDO convert(RepairOrderCreateReqVO bean);

    RepairOrderDO convert(RepairOrderUpdateReqVO bean);

    RepairOrderRespVO convert(RepairOrderDO bean);

    List<RepairOrderRespVO> convertList(List<RepairOrderDO> list);

    PageResult<RepairOrderRespVO> convertPage(PageResult<RepairOrderDO> page);

    List<RepairOrderExcelVO> convertList02(List<RepairOrderDO> list);

}
