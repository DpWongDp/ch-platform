package com.sn.platform.module.security.service.alarmdetailrules;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.alarmdetailrules.vo.AlarmDetailRulesCreateReqVO;
import com.sn.platform.module.security.controller.admin.alarmdetailrules.vo.AlarmDetailRulesExportReqVO;
import com.sn.platform.module.security.controller.admin.alarmdetailrules.vo.AlarmDetailRulesPageReqVO;
import com.sn.platform.module.security.controller.admin.alarmdetailrules.vo.AlarmDetailRulesUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.alarmdetailrules.AlarmDetailRulesDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 告警类型接收规则 Service 接口
 *
 * @author ZhangHH
 */
public interface AlarmDetailRulesService {

    /**
     * 创建告警类型接收规则
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAlarmDetailRules(@Valid AlarmDetailRulesCreateReqVO createReqVO);

    /**
     * 更新告警类型接收规则
     *
     * @param updateReqVO 更新信息
     */
    void updateAlarmDetailRules(@Valid AlarmDetailRulesUpdateReqVO updateReqVO);

    /**
     * 删除告警类型接收规则
     *
     * @param id 编号
     */
    void deleteAlarmDetailRules(Long id);

    /**
    * 批量删除告警类型接收规则
    * @param ids ids
    */
    void deleteBatchAlarmDetailRules(Set<Long> ids);

    /**
     * 获得告警类型接收规则
     *
     * @param id 编号
     * @return 告警类型接收规则
     */
    AlarmDetailRulesDO getAlarmDetailRules(Long id);

    /**
     * 获得告警类型接收规则列表
     *
     * @param ids 编号
     * @return 告警类型接收规则列表
     */
    List<AlarmDetailRulesDO> getAlarmDetailRulesList(Collection<Long> ids);

    /**
     * 获得告警类型接收规则分页
     *
     * @param pageReqVO 分页查询
     * @return 告警类型接收规则分页
     */
    PageResult<AlarmDetailRulesDO> getAlarmDetailRulesPage(AlarmDetailRulesPageReqVO pageReqVO);

    /**
     * 获得告警类型接收规则列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 告警类型接收规则列表
     */
    List<AlarmDetailRulesDO> getAlarmDetailRulesList(AlarmDetailRulesExportReqVO exportReqVO);


    /**
    * 获得所有告警类型接收规则列表
    *
    * @return 告警类型接收规则列表
    */
    List<AlarmDetailRulesDO> getAllAlarmDetailRulesList();

}
