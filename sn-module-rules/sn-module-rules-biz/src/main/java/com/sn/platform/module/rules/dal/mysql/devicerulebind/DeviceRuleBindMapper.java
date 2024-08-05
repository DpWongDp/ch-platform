package com.sn.platform.module.rules.dal.mysql.devicerulebind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.rules.controller.admin.devicerulebind.vo.DeviceRuleBindExportReqVO;
import com.sn.platform.module.rules.controller.admin.devicerulebind.vo.DeviceRuleBindPageReqVO;
import com.sn.platform.module.rules.dal.dataobject.devicerulebind.DeviceRuleBindDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 设备规则绑定关系 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface DeviceRuleBindMapper extends BaseMapperX<DeviceRuleBindDO> {

    default PageResult<DeviceRuleBindDO> selectPage(DeviceRuleBindPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DeviceRuleBindDO>()
                .eqIfPresent(DeviceRuleBindDO::getDeviceRuleId, reqVO.getDeviceRuleId())
                .likeIfPresent(DeviceRuleBindDO::getDeviceRuleName, reqVO.getDeviceRuleName())
                .eqIfPresent(DeviceRuleBindDO::getRuleId, reqVO.getRuleId())
                .likeIfPresent(DeviceRuleBindDO::getRuleName, reqVO.getRuleName())
                .orderByDesc(DeviceRuleBindDO::getId));
    }

    default List<DeviceRuleBindDO> selectList(DeviceRuleBindExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<DeviceRuleBindDO>()
                .eqIfPresent(DeviceRuleBindDO::getDeviceRuleId, reqVO.getDeviceRuleId())
                .likeIfPresent(DeviceRuleBindDO::getDeviceRuleName, reqVO.getDeviceRuleName())
                .eqIfPresent(DeviceRuleBindDO::getRuleId, reqVO.getRuleId())
                .likeIfPresent(DeviceRuleBindDO::getRuleName, reqVO.getRuleName())
                .orderByDesc(DeviceRuleBindDO::getId));
    }

}
