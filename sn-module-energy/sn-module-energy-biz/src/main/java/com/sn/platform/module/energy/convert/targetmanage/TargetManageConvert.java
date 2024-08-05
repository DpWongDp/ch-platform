package com.sn.platform.module.energy.convert.targetmanage;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.targetmanage.vo.TargetManageCreateReqVO;
import com.sn.platform.module.energy.controller.admin.targetmanage.vo.TargetManageExcelVO;
import com.sn.platform.module.energy.controller.admin.targetmanage.vo.TargetManageRespVO;
import com.sn.platform.module.energy.controller.admin.targetmanage.vo.TargetManageUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.targetmanage.TargetManageDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 能效目标管理 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface TargetManageConvert {

    TargetManageConvert INSTANCE = Mappers.getMapper(TargetManageConvert.class);

    TargetManageDO convert(TargetManageCreateReqVO bean);

    TargetManageDO convert(TargetManageUpdateReqVO bean);

    TargetManageRespVO convert(TargetManageDO bean);

    List<TargetManageRespVO> convertList(List<TargetManageDO> list);

    PageResult<TargetManageRespVO> convertPage(PageResult<TargetManageDO> page);

    List<TargetManageExcelVO> convertList02(List<TargetManageDO> list);

}
