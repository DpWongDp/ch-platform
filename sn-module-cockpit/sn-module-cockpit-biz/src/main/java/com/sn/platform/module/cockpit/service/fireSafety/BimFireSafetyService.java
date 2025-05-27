package com.sn.platform.module.cockpit.service.fireSafety;

import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimResultVO;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.BaseCountDTO;
import com.sn.platform.module.security.api.alarm.dto.AlarmRecordSaveReqDTO;
import com.sn.platform.module.security.api.security.dto.AlarmRecordPageReqDTO;
import com.sn.platform.module.security.api.security.dto.BimAlarmQueryReqDTO;

import java.util.List;
import java.util.Map;

/**
 * BimFireSafetyService 接口定义了BIM驾驶舱-消防安全分析模块的业务逻辑方法。
 * 该接口提供了统计异常报警多发地点、获取值班人员信息、区域设备在线/离线状况统计、
 * 报警事件处理占比统计、报警记录占比统计以及子系统设备运行状态统计等功能。
 *
 */
public interface BimFireSafetyService {

    /**
     * 统计异常报警多发地点，根据区域编号和时间统计异常报警多发地点。
     *
     * @param interval 时间类型
     * @return 包含统计结果的 BimResultVO 对象
     */
    BimResultVO countByLocationParentCode(Integer interval);

    /**
     * 获取值班人员信息。
     *
     * @param countDTO 包含查询条件的参数对象
     * @return 包含值班人员信息的 BimResultVO 对象
     */
    BimResultVO findGroupsPersonList(BaseCountDTO countDTO);

    /**
     * 统计区域编码设备在线/离线状况，根据区域编号和报警类型统计消防报警情况。
     *
     * @param countDTO 包含统计条件的参数对象
     * @return 包含设备运行状态统计结果的 BimResultVO 对象
     */
    BimResultVO countDeviceRunStatusByDeviceTypes(BaseCountDTO countDTO);

    /**
     * 根据区域统计报警事件处理占比。
     *
     * @param countDTO 包含统计条件的参数对象
     * @return 包含报警事件处理占比统计结果的 BimResultVO 对象
     */
    BimResultVO countAlarmHandleRate(BaseCountDTO countDTO);

    /**
     * 根据区域编号统计报警记录占比。
     *
     * @param reqDTO 包含统计条件的请求对象
     * @return 包含报警记录占比统计结果的 BimResultVO 对象
     */
    BimResultVO countAlarmStatistics(BimAlarmQueryReqDTO reqDTO);

    /**
     * 统计子系统设备运行状态，根据区域编码统计各个子系统下设备运行状态。
     *
     * @param countDTO 包含统计条件的参数对象
     * @return 包含子系统设备运行状态统计结果的 BimResultVO 对象
     */
    BimResultVO countRunStatus(BaseCountDTO countDTO);

    /**
     * 统计今日、本月、本年告警数
     * @return 统计数据
     */
    BimResultVO countAlarmRecord();

    /**
     * 获取告警排行TOP5
     * @param type 类型 1：按产品分组 2：按位置分组
     * @return 统计数据
     */
    BimResultVO findAlarmTop5(Integer type);

    /**
     * 根据时间维度统计告警数
     * @param interval 时间维度
     * @return 统计结果
     */
    List<Map<String, Object>> findAlarmTrend(Integer interval);

    /**
     * 分页获取告警记录
     * @param reqDTO 请求参数
     * @return 分页结果
     */
    BimResultVO getAlarmRecordPage(AlarmRecordPageReqDTO reqDTO);

    /**
     * 获取告警记录详情
     * @param id 告警记录id
     * @return 告警记录信息
     */
    BimResultVO getAlarmRecord(String id);

    /**
     * 处理告警记录
     * @param alarmRecordSaveReqDTO 处理信息实体类
     * @return 处理结果
     */
    BimResultVO dealAlarmRecord(AlarmRecordSaveReqDTO alarmRecordSaveReqDTO);
}
