package com.sn.platform.module.security.service.alarmrecord;

import java.util.*;
import jakarta.validation.*;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.*;
import com.sn.platform.module.security.dal.dataobject.alarmrecord.AlarmRecordDO;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 告警记录 Service 接口
 *
 * @author 京广超管
 */
public interface AlarmRecordService extends IService<AlarmRecordDO> {

    /**
     * 创建告警记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createAlarmRecord(@Valid AlarmRecordSaveReqVO createReqVO);

    /**
     * 更新告警记录
     *
     * @param updateReqVO 更新信息
     */
    void updateAlarmRecord(@Valid AlarmRecordSaveReqVO updateReqVO);

    /**
     * 删除告警记录
     *
     * @param id 编号
     */
    void deleteAlarmRecord(String id);

    /**
     * 获得告警记录
     *
     * @param id 编号
     * @return 告警记录
     */
    AlarmRecordDO getAlarmRecord(String id);

    /**
    * 获得所有告警记录列表
    *
    * @param pageReqVO 查询参数
    * @return 所有告警记录列表
    */
    List<AlarmRecordDO> getAllAlarmRecordList(AlarmRecordPageReqVO pageReqVO);

    /**
     * 获得告警记录分页
     *
     * @param pageReqVO 分页查询
     * @return 告警记录分页
     */
    PageResult<AlarmRecordDO> getAlarmRecordPage(AlarmRecordPageReqVO pageReqVO);

}