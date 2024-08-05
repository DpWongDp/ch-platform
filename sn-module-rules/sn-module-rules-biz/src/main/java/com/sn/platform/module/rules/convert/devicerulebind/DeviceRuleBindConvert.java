package com.sn.platform.module.rules.convert.devicerulebind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.devicerulebind.vo.DeviceRuleBindCreateReqVO;
import com.sn.platform.module.rules.controller.admin.devicerulebind.vo.DeviceRuleBindExcelVO;
import com.sn.platform.module.rules.controller.admin.devicerulebind.vo.DeviceRuleBindRespVO;
import com.sn.platform.module.rules.controller.admin.devicerulebind.vo.DeviceRuleBindUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.devicerulebind.DeviceRuleBindDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 设备规则绑定关系 Convert
 *
 * @author 超级管理员
 */
@Mapper
public interface DeviceRuleBindConvert {

    DeviceRuleBindConvert INSTANCE = Mappers.getMapper(DeviceRuleBindConvert.class);

    DeviceRuleBindDO convert(DeviceRuleBindCreateReqVO bean);

    DeviceRuleBindDO convert(DeviceRuleBindUpdateReqVO bean);

    DeviceRuleBindRespVO convert(DeviceRuleBindDO bean);

    List<DeviceRuleBindRespVO> convertList(List<DeviceRuleBindDO> list);

    PageResult<DeviceRuleBindRespVO> convertPage(PageResult<DeviceRuleBindDO> page);

    List<DeviceRuleBindExcelVO> convertList02(List<DeviceRuleBindDO> list);

}
