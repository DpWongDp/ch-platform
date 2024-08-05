package com.sn.platform.module.rules.service.devicerulebind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.devicerulebind.vo.DeviceRuleBindCreateReqVO;
import com.sn.platform.module.rules.controller.admin.devicerulebind.vo.DeviceRuleBindExportReqVO;
import com.sn.platform.module.rules.controller.admin.devicerulebind.vo.DeviceRuleBindPageReqVO;
import com.sn.platform.module.rules.controller.admin.devicerulebind.vo.DeviceRuleBindUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.devicerulebind.DeviceRuleBindDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 设备规则绑定关系 Service 接口
 *
 * @author 超级管理员
 */
public interface DeviceRuleBindService {

    /**
     * 创建设备规则绑定关系
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDeviceRuleBind(@Valid DeviceRuleBindCreateReqVO createReqVO);

    /**
     * 更新设备规则绑定关系
     *
     * @param updateReqVO 更新信息
     */
    void updateDeviceRuleBind(@Valid DeviceRuleBindUpdateReqVO updateReqVO);

    /**
     * 删除设备规则绑定关系
     *
     * @param id 编号
     */
    void deleteDeviceRuleBind(Long id);

    /**
    * 批量删除设备规则绑定关系
    * @param ids ids
    */
    void deleteBatchDeviceRuleBind(Set<Long> ids);

    /**
     * 获得设备规则绑定关系
     *
     * @param id 编号
     * @return 设备规则绑定关系
     */
    DeviceRuleBindDO getDeviceRuleBind(Long id);

    /**
     * 获得设备规则绑定关系列表
     *
     * @param ids 编号
     * @return 设备规则绑定关系列表
     */
    List<DeviceRuleBindDO> getDeviceRuleBindList(Collection<Long> ids);

    /**
     * 获得设备规则绑定关系分页
     *
     * @param pageReqVO 分页查询
     * @return 设备规则绑定关系分页
     */
    PageResult<DeviceRuleBindDO> getDeviceRuleBindPage(DeviceRuleBindPageReqVO pageReqVO);

    /**
     * 获得设备规则绑定关系列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 设备规则绑定关系列表
     */
    List<DeviceRuleBindDO> getDeviceRuleBindList(DeviceRuleBindExportReqVO exportReqVO);


    /**
    * 获得所有设备规则绑定关系列表
    *
    * @return 设备规则绑定关系列表
    */
    List<DeviceRuleBindDO> getAllDeviceRuleBindList();
    
    /**
     * 根据设备规则 ID 删除所有绑定关系
     * @param deviceRuleId 设备规则 ID
     * @return true -> success
     */
    Boolean deleteByDeviceRuleId(Long deviceRuleId);
}
