package com.sn.platform.module.rules.service.ruleconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.rules.components.context.RulesConfigDetailContext;
import com.sn.platform.module.rules.controller.admin.rule.vo.RuleRespVO;
import com.sn.platform.module.rules.controller.admin.ruleconfig.vo.*;
import com.sn.platform.module.rules.dal.dataobject.ruleconfig.RuleConfigDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 告警规则配置 Service 接口
 *
 * @author 超级管理员
 */
public interface RuleConfigService {

    /**
     * 创建告警规则配置
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createRuleConfig(@Valid RuleConfigCreateReqVO createReqVO);

    /**
     * 更新告警规则配置
     *
     * @param updateReqVO 更新信息
     */
    void updateRuleConfig(@Valid RuleConfigUpdateReqVO updateReqVO);

    /**
     * 删除告警规则配置
     *
     * @param id 编号
     */
    void deleteRuleConfig(String id);

    /**
    * 批量删除告警规则配置
    * @param ids ids
    */
    void deleteBatchRuleConfig(Set<String> ids);

    /**
     * 获得告警规则配置
     *
     * @param id 编号
     * @return 告警规则配置
     */
    RuleConfigDO getRuleConfig(String id);

    /**
     * 获得告警规则配置列表
     *
     * @param ids 编号
     * @return 告警规则配置列表
     */
    List<RuleConfigDO> getRuleConfigList(Collection<String> ids);

    /**
     * 获得告警规则配置分页
     *
     * @param pageReqVO 分页查询
     * @return 告警规则配置分页
     */
    PageResult<RuleConfigDO> getRuleConfigPage(RuleConfigPageReqVO pageReqVO);

    /**
     * 获得告警规则配置列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 告警规则配置列表
     */
    List<RuleConfigDO> getRuleConfigList(RuleConfigExportReqVO exportReqVO);


    /**
    * 获得所有告警规则配置列表
    *
    * @return 告警规则配置列表
    */
    List<RuleConfigDO> getAllRuleConfigList();
    
    /**
     * 绑定告警配置和告警参数的信息
     * @param bindReqVO 绑定关系
     * @return 成功 true, 失败 false
     */
    List<String> bindRuleConfig(RuleConfigBindReqVO bindReqVO);
    
    /**
     * 检查数据是否存在并且返回存在数据对象
     * @param id 数据 ID
     * @return {@link RuleConfigDO} ruleConfigDO
     */
    RuleConfigDO validateRuleConfigExists(String id);
    
    /**
     * 获取 baseMapper
     */
    BaseMapperX<RuleConfigDO> getBaseMapper();
    
    /**
     * 获取所有规则配置(带明细，规则:参数 = 1:1)
     * @return {@link RulesConfigDetailContext} 规则配置上下文
     */
    List<RulesConfigDetailContext> getAllConfigDetailList();
    
    /**
     * 通过规则配置ID获取规则列表
     * @param configId 规则配置ID
     * @return 规则列表
     */
    List<RuleRespVO> getRulesById(String configId);
}
