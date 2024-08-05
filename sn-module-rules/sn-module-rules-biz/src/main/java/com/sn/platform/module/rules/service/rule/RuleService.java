package com.sn.platform.module.rules.service.rule;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.rules.controller.admin.rule.vo.RuleCreateReqVO;
import com.sn.platform.module.rules.controller.admin.rule.vo.RuleExportReqVO;
import com.sn.platform.module.rules.controller.admin.rule.vo.RulePageReqVO;
import com.sn.platform.module.rules.controller.admin.rule.vo.RuleUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 规则设置 Service 接口
 *
 * @author 超级管理员
 */
public interface RuleService {

    /**
     * 创建规则设置
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createRule(@Valid RuleCreateReqVO createReqVO);

    /**
     * 更新规则设置
     *
     * @param updateReqVO 更新信息
     */
    void updateRule(@Valid RuleUpdateReqVO updateReqVO);

    /**
     * 删除规则设置
     *
     * @param id 编号
     */
    void deleteRule(String id);

    /**
     * 批量删除规则设置
    * @param ids ids
    */
    void deleteBatchRule(Set<String> ids);

    /**
     * 获得规则设置
     *
     * @param id 编号
     * @return 规则设置
     */
    RuleDO getRule(String id);

    /**
     * 获得规则设置列表
     *
     * @param ids 编号
     * @return 规则设置列表
     */
    List<RuleDO> getRuleList(Collection<String> ids);

    /**
     * 获得规则设置分页
     *
     * @param pageReqVO 分页查询
     * @return 规则设置分页
     */
    PageResult<RuleDO> getRulePage(RulePageReqVO pageReqVO);

    /**
     * 获得规则设置列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 规则设置列表
     */
    List<RuleDO> getRuleList(RuleExportReqVO exportReqVO);


    /**
     * 获得所有规则设置列表
    *
     * @return 规则设置列表
    */
    List<RuleDO> getAllRuleList();
    
    /**
     * 批量检查数据是否存在
     *
     * @param ids 数据 ID 集合
     * @return 查询出来的数据列表
     */
    List<RuleDO> validateRuleExists(Set<String> ids);
    
    /**
     * 批量检查数据是否存在
     * @param id 数据 ID
     * @return 查询出来的数据
     */
    RuleDO validateRuleExists(String id);
    
    /**
     * 通过设备 ID 获取规则
     * @param deviceId 设备 ID
     * @return 规则信息
     */
    List<RuleDO> getRuleByDeviceId(String deviceId);
    
    /**
     * 通过设备ID获取规则
     * @param thingId 设备 ID
     * @return 规则列表
     */
    List<RuleDO> getRuleByDevice(String thingId);
    
    /**
     * 通过设备ID获取生效的规则
     * @param deviceId 设备ID
     * @return 规则列表
     */
    List<RuleDO> selectWorkRule(String deviceId);
    
    /**
     * 获取 baseMapper
     */
    BaseMapperX<RuleDO> getBaseMapper();
    
}
