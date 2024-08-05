package com.sn.platform.module.rules.dal.mysql.devicerule;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.rules.controller.admin.devicerule.vo.DeviceRuleExportReqVO;
import com.sn.platform.module.rules.controller.admin.devicerule.vo.DeviceRulePageReqVO;
import com.sn.platform.module.rules.dal.dataobject.devicerule.DeviceRuleDO;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Set;

/**
 * 设备规则 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface DeviceRuleMapper extends BaseMapperX<DeviceRuleDO> {

    default PageResult<DeviceRuleDO> selectPage(DeviceRulePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DeviceRuleDO>()
                .eqIfPresent(DeviceRuleDO::getCode, reqVO.getCode())
                .likeIfPresent(DeviceRuleDO::getName, reqVO.getName())
                .likeIfPresent(DeviceRuleDO::getDeviceName, reqVO.getDeviceName())
                .eqIfPresent(DeviceRuleDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(DeviceRuleDO::getDeviceCode, reqVO.getDeviceCode())
                .eqIfPresent(DeviceRuleDO::getEnabled, reqVO.getEnabled())
                .betweenIfPresent(DeviceRuleDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DeviceRuleDO::getId));
    }

    default List<DeviceRuleDO> selectList(DeviceRuleExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<DeviceRuleDO>()
                .eqIfPresent(DeviceRuleDO::getCode, reqVO.getCode())
                .likeIfPresent(DeviceRuleDO::getName, reqVO.getName())
                .likeIfPresent(DeviceRuleDO::getDeviceName, reqVO.getDeviceName())
                .eqIfPresent(DeviceRuleDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(DeviceRuleDO::getDeviceCode, reqVO.getDeviceCode())
                .eqIfPresent(DeviceRuleDO::getEnabled, reqVO.getEnabled())
                .betweenIfPresent(DeviceRuleDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DeviceRuleDO::getId));
    }
    
    List<RuleDO> selectDeviceRuleListByDeviceAndModels(@Param("deviceCode") String deviceCode,
                                                       @Param("modelCodes") Set<String> modelCodes);
    
    List<RuleDO> selectDeviceRuleListByDeviceAndModel(@Param("deviceCode") String deviceCode,
                                                      @Param("modelCode") String modelCode);
    
}
