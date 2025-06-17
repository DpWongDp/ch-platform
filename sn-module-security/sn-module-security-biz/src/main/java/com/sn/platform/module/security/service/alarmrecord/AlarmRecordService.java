package com.sn.platform.module.security.service.alarmrecord;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.api.alarm.dto.AlarmRecordBimDTO;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.AlarmRecordHandleReqVO;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.AlarmRecordPageReqVO;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.AlarmRecordRespVO;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.AlarmRecordSaveReqVO;
import com.sn.platform.module.security.dal.dataobject.alarmrecord.AlarmRecordDO;
import jakarta.validation.Valid;

import java.util.List;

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
     * 批量处理告警记录
     * @param handleReqVO 更新信息
     */
    void batchHandle(@Valid AlarmRecordHandleReqVO handleReqVO);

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
    AlarmRecordRespVO getAlarmRecord(String id);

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

    /**
     * 获得告警记录分页（带系统名称，BIM端使用）
     *
     * @param pageReqVO 分页查询
     * @return 告警记录分页
     */
    List<AlarmRecordBimDTO> getAlarmRecordPageForBim(AlarmRecordPageReqVO pageReqVO);

    /**
     * 获取告警记录总条数（带系统名称，BIM端使用）
     *
     * @return 告警记录总条数
     */
    Long countRecordListForBim(AlarmRecordPageReqVO reqVO);

}