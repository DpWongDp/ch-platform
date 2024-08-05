package com.sn.platform.module.rules.service.configrulebind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.rules.controller.admin.configrulebind.vo.*;
import com.sn.platform.module.rules.dal.dataobject.configrulebind.ConfigRuleBindDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 规则配置和规则参数关系 Service 接口
 *
 * @author 超级管理员
 */
public interface ConfigRuleBindService {

    /**
     * 创建规则配置和规则参数关系
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createConfigRuleBind(@Valid ConfigRuleBindCreateReqVO createReqVO);

    /**
     * 更新规则配置和规则参数关系
     *
     * @param updateReqVO 更新信息
     */
    void updateConfigRuleBind(@Valid ConfigRuleBindUpdateReqVO updateReqVO);

    /**
     * 删除规则配置和规则参数关系
     *
     * @param id 编号
     */
    void deleteConfigRuleBind(String id);

    /**
    * 批量删除规则配置和规则参数关系
    * @param ids ids
    */
    void deleteBatchConfigRuleBind(Set<String> ids);

    /**
     * 获得规则配置和规则参数关系
     *
     * @param id 编号
     * @return 规则配置和规则参数关系
     */
    ConfigRuleBindDO getConfigRuleBind(String id);

    /**
     * 获得规则配置和规则参数关系列表
     *
     * @param ids 编号
     * @return 规则配置和规则参数关系列表
     */
    List<ConfigRuleBindDO> getConfigRuleBindList(Collection<String> ids);

    /**
     * 获得规则配置和规则参数关系分页
     *
     * @param pageReqVO 分页查询
     * @return 规则配置和规则参数关系分页
     */
    PageResult<ConfigRuleBindDO> getConfigRuleBindPage(ConfigRuleBindPageReqVO pageReqVO);

    /**
     * 获得规则配置和规则参数关系列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 规则配置和规则参数关系列表
     */
    List<ConfigRuleBindDO> getConfigRuleBindList(ConfigRuleBindExportReqVO exportReqVO);


    /**
    * 获得所有规则配置和规则参数关系列表
    *
    * @return 规则配置和规则参数关系列表
    */
    List<ConfigRuleBindDO> getAllConfigRuleBindList();
    
    BaseMapperX<ConfigRuleBindDO> getBaseMapper();
    
    /**
     * 绑定关系(带检测功能)
     * @param createReqVO 创建对象
     * @return 结果
     */
    String bindRuleConfigRule(ConfigRuleBindsCreateReqVO createReqVO);
    
    /**
     * 通过规则配置ID获取规则绑定列表
     */
    List<ConfigRuleBindDO> getBindRuleConfigListByConfigId(String configId);
}
