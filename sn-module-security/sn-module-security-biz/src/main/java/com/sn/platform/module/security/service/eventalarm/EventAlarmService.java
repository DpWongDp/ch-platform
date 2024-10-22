package com.sn.platform.module.security.service.eventalarm;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.eventalarm.vo.EventAlarmPageReqVO;
import com.sn.platform.module.security.controller.admin.eventalarm.vo.EventAlarmSaveReqVO;
import com.sn.platform.module.security.controller.admin.eventalarm.vo.OrderHandleReqVO;
import com.sn.platform.module.security.dal.dataobject.eventalarm.EventAlarmDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;

/**
 * 安全管理告警 Service 接口
 *
 * @author 系统管理员
 */
public interface EventAlarmService extends IService<EventAlarmDO> {

    /**
     * 创建安全管理告警
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createEventAlarm(@Valid EventAlarmSaveReqVO createReqVO);

    /**
     * 更新安全管理告警
     *
     * @param updateReqVO 更新信息
     */
    void updateEventAlarm(@Valid EventAlarmSaveReqVO updateReqVO);

    /**
     * 删除安全管理告警
     *
     * @param id 编号
     */
    void deleteEventAlarm(String id);

    /**
     * 获得安全管理告警
     *
     * @param id 编号
     * @return 安全管理告警
     */
    EventAlarmDO getEventAlarm(String id);

    /**
    * 获得所有安全管理告警列表
    *
    * @param pageReqVO 查询参数
    * @return 所有安全管理告警列表
    */
    List<EventAlarmDO> getAllEventAlarmList(EventAlarmPageReqVO pageReqVO);

    /**
     * 获得安全管理告警分页
     *
     * @param pageReqVO 分页查询
     * @return 安全管理告警分页
     */
    PageResult<EventAlarmDO> getEventAlarmPage(EventAlarmPageReqVO pageReqVO);
    
    /**
     * 标记安全告警记录为误报
     * @param ids id列表
     * @param suggest 处理意见
     * @return 结果(批量成功，批量失败)
     */
    Boolean markAsMistake(Collection<String> ids, String suggest);
    
    /**
     * 标记安全告警记录为手动消警
     * @param ids id列表
     * @param suggest 处理意见
     * @return 结果(批量成功，批量失败)
     */
    Boolean cancelAlarmRecord(Collection<String> ids, String suggest);
    
    /**
     * 标记安全告警记录为派单
     * @param ids id列表
     * @param suggest 处理意见
     * @param userId 用户ID
     * @param mobile 手机号
     * @return 结果(批量成功，批量失败)
     */
    Boolean sendAlarmOrder(Collection<String> ids, String suggest, Long userId, String mobile);
    
    /**
     * 提交工单处理
     */
    Boolean submitAlarmEventOrder(@Valid OrderHandleReqVO handleReqDTO);
}