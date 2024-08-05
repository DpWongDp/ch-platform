package com.sn.platform.module.rules.service.devicerule;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.devicerule.vo.*;
import com.sn.platform.module.rules.dal.dataobject.devicerule.DeviceRuleDO;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 设备规则 Service 接口
 *
 * @author 超级管理员
 */
public interface DeviceRuleService {

    /**
     * 创建设备规则
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDeviceRule(@Valid DeviceRuleCreateReqVO createReqVO);

    /**
     * 更新设备规则
     *
     * @param updateReqVO 更新信息
     */
    void updateDeviceRule(@Valid DeviceRuleUpdateReqVO updateReqVO);

    /**
     * 删除设备规则
     *
     * @param id 编号
     */
    void deleteDeviceRule(Long id);

    /**
    * 批量删除设备规则
    * @param ids ids
    */
    void deleteBatchDeviceRule(Set<Long> ids);

    /**
     * 获得设备规则
     *
     * @param id 编号
     * @return 设备规则
     */
    DeviceRuleDO getDeviceRule(Long id);

    /**
     * 获得设备规则列表
     *
     * @param ids 编号
     * @return 设备规则列表
     */
    List<DeviceRuleDO> getDeviceRuleList(Collection<Long> ids);

    /**
     * 获得设备规则分页
     *
     * @param pageReqVO 分页查询
     * @return 设备规则分页
     */
    PageResult<DeviceRuleDO> getDeviceRulePage(DeviceRulePageReqVO pageReqVO);

    /**
     * 获得设备规则列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 设备规则列表
     */
    List<DeviceRuleDO> getDeviceRuleList(DeviceRuleExportReqVO exportReqVO);


    /**
    * 获得所有设备规则列表
    *
    * @return 设备规则列表
    */
    List<DeviceRuleDO> getAllDeviceRuleList();
    
    /**
     * 批量绑定设备规则
     */
    List<Long> bindDeviceRules(DeviceRuleBindReqVO bindReqVO);
    
    /**
     * 查找当前设备物模型对应的规则(设备规则和规则都需为正常状态)
     * @param deviceCode 设备编码
     * @param modelCodes 物模型属性
     * @return 规则列表
     */
    List<RuleDO> getDeviceRuleListByDeviceAndModels(String deviceCode, Set<String> modelCodes);
    
    /**
     * 查找当前设备物模型对应的规则(设备规则和规则都需为正常状态)
     * @param deviceCode 设备编码
     * @param modelCode 物模型属性
     * @return 规则列表
     */
    List<RuleDO> getDeviceRuleListByDeviceAndModel(String deviceCode, String modelCode);
}
