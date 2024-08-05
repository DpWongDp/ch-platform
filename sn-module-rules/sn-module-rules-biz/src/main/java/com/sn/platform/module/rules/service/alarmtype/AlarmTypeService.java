package com.sn.platform.module.rules.service.alarmtype;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.alarmtype.vo.AlarmTypeCreateReqVO;
import com.sn.platform.module.rules.controller.admin.alarmtype.vo.AlarmTypeExportReqVO;
import com.sn.platform.module.rules.controller.admin.alarmtype.vo.AlarmTypePageReqVO;
import com.sn.platform.module.rules.controller.admin.alarmtype.vo.AlarmTypeUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.alarmtype.AlarmTypeDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 规则告警类型 Service 接口
 *
 * @author 超级管理员
 */
public interface AlarmTypeService {

    /**
     * 创建规则告警类型
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createAlarmType(@Valid AlarmTypeCreateReqVO createReqVO);

    /**
     * 更新规则告警类型
     *
     * @param updateReqVO 更新信息
     */
    void updateAlarmType(@Valid AlarmTypeUpdateReqVO updateReqVO);

    /**
     * 删除规则告警类型
     *
     * @param id 编号
     */
    void deleteAlarmType(String id);

    /**
    * 批量删除规则告警类型
    * @param ids ids
    */
    void deleteBatchAlarmType(Set<String> ids);

    /**
     * 获得规则告警类型
     *
     * @param id 编号
     * @return 规则告警类型
     */
    AlarmTypeDO getAlarmType(String id);

    /**
     * 获得规则告警类型列表
     *
     * @param ids 编号
     * @return 规则告警类型列表
     */
    List<AlarmTypeDO> getAlarmTypeList(Collection<String> ids);

    /**
     * 获得规则告警类型分页
     *
     * @param pageReqVO 分页查询
     * @return 规则告警类型分页
     */
    PageResult<AlarmTypeDO> getAlarmTypePage(AlarmTypePageReqVO pageReqVO);

    /**
     * 获得规则告警类型列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 规则告警类型列表
     */
    List<AlarmTypeDO> getAlarmTypeList(AlarmTypeExportReqVO exportReqVO);


    /**
    * 获得所有规则告警类型列表
    *
    * @return 规则告警类型列表
    */
    List<AlarmTypeDO> getAllAlarmTypeList();

}
