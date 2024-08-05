package com.sn.platform.module.rules.service.ruleexecute;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.rules.controller.admin.ruleexecute.vo.RuleExecuteCreateReqVO;
import com.sn.platform.module.rules.controller.admin.ruleexecute.vo.RuleExecuteExportReqVO;
import com.sn.platform.module.rules.controller.admin.ruleexecute.vo.RuleExecutePageReqVO;
import com.sn.platform.module.rules.controller.admin.ruleexecute.vo.RuleExecuteUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.ruleexecute.RuleExecuteDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 规则配置执行记录 Service 接口
 *
 * @author 超级管理员
 */
public interface RuleExecuteService {

    /**
     * 创建规则配置执行记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createRuleExecute(@Valid RuleExecuteCreateReqVO createReqVO);

    /**
     * 更新规则配置执行记录
     *
     * @param updateReqVO 更新信息
     */
    void updateRuleExecute(@Valid RuleExecuteUpdateReqVO updateReqVO);

    /**
     * 删除规则配置执行记录
     *
     * @param id 编号
     */
    void deleteRuleExecute(String id);

    /**
    * 批量删除规则配置执行记录
    * @param ids ids
    */
    void deleteBatchRuleExecute(Set<String> ids);

    /**
     * 获得规则配置执行记录
     *
     * @param id 编号
     * @return 规则配置执行记录
     */
    RuleExecuteDO getRuleExecute(String id);

    /**
     * 获得规则配置执行记录列表
     *
     * @param ids 编号
     * @return 规则配置执行记录列表
     */
    List<RuleExecuteDO> getRuleExecuteList(Collection<String> ids);

    /**
     * 获得规则配置执行记录分页
     *
     * @param pageReqVO 分页查询
     * @return 规则配置执行记录分页
     */
    PageResult<RuleExecuteDO> getRuleExecutePage(RuleExecutePageReqVO pageReqVO);

    /**
     * 获得规则配置执行记录列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 规则配置执行记录列表
     */
    List<RuleExecuteDO> getRuleExecuteList(RuleExecuteExportReqVO exportReqVO);


    /**
    * 获得所有规则配置执行记录列表
    *
    * @return 规则配置执行记录列表
    */
    List<RuleExecuteDO> getAllRuleExecuteList();
    
    /**
     * 获取 baseMapper
     */
    BaseMapperX<RuleExecuteDO> getBaseMapper();
    
    /**
     * 通过规则配置 ID 集合删除执行数据
     * @param configIds 规则配置 ID 集合
     */
    void deleteRuleExecuteListByIds(Collection<String> configIds);
}
