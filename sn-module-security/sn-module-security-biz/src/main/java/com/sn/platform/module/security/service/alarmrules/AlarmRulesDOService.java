package com.sn.platform.module.security.service.alarmrules;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.alarmrules.vo.AlarmRulesDOCreateReqVO;
import com.sn.platform.module.security.controller.admin.alarmrules.vo.AlarmRulesDOExportReqVO;
import com.sn.platform.module.security.controller.admin.alarmrules.vo.AlarmRulesDOPageReqVO;
import com.sn.platform.module.security.controller.admin.alarmrules.vo.AlarmRulesDOUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.alarmrules.AlarmRulesDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 告警规则 Service 接口
 *
 * @author ZhangHH
 */
public interface AlarmRulesDOService {

    /**
     * 创建告警规则
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createAlarmRulesDO(@Valid AlarmRulesDOCreateReqVO createReqVO);

    /**
     * 更新告警规则
     *
     * @param updateReqVO 更新信息
     */
    void updateAlarmRulesDO(@Valid AlarmRulesDOUpdateReqVO updateReqVO);

    /**
     * 删除告警规则
     *
     * @param id 编号
     */
    void deleteAlarmRulesDO(String id);

    /**
    * 批量删除告警规则
    * @param ids ids
    */
    void deleteBatchAlarmRulesDO(Set<String> ids);

    /**
     * 获得告警规则
     *
     * @param id 编号
     * @return 告警规则
     */
    AlarmRulesDO getAlarmRulesDO(String id);

    /**
     * 获得告警规则列表
     *
     * @param ids 编号
     * @return 告警规则列表
     */
    List<AlarmRulesDO> getAlarmRulesDOList(Collection<String> ids);

    /**
     * 获得告警规则分页
     *
     * @param pageReqVO 分页查询
     * @return 告警规则分页
     */
    PageResult<AlarmRulesDO> getAlarmRulesDOPage(AlarmRulesDOPageReqVO pageReqVO);

    /**
     * 获得告警规则列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 告警规则列表
     */
    List<AlarmRulesDO> getAlarmRulesDOList(AlarmRulesDOExportReqVO exportReqVO);


    /**
    * 获得所有告警规则列表
    *
    * @return 告警规则列表
    */
    List<AlarmRulesDO> getAllAlarmRulesDOList();

}
