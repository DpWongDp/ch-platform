package com.sn.platform.module.security.service.alarmhandler;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.alarmhandler.vo.AlarmHandlerPageReqVO;
import com.sn.platform.module.security.controller.admin.alarmhandler.vo.AlarmHandlerSaveReqVO;
import com.sn.platform.module.security.dal.dataobject.alarmhandler.AlarmHandlerDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 告警处理人 Service 接口
 *
 * @author 系统管理员
 */
public interface AlarmHandlerService extends IService<AlarmHandlerDO> {

    /**
     * 创建告警处理人
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createAlarmHandler(@Valid AlarmHandlerSaveReqVO createReqVO);

    /**
     * 更新告警处理人
     *
     * @param updateReqVO 更新信息
     */
    void updateAlarmHandler(@Valid AlarmHandlerSaveReqVO updateReqVO);

    /**
     * 删除告警处理人
     *
     * @param id 编号
     */
    void deleteAlarmHandler(String id);

    /**
     * 获得告警处理人
     *
     * @param id 编号
     * @return 告警处理人
     */
    AlarmHandlerDO getAlarmHandler(String id);

    /**
    * 获得所有告警处理人列表
    *
    * @param pageReqVO 查询参数
    * @return 所有告警处理人列表
    */
    List<AlarmHandlerDO> getAllAlarmHandlerList(AlarmHandlerPageReqVO pageReqVO);

    /**
     * 获得告警处理人分页
     *
     * @param pageReqVO 分页查询
     * @return 告警处理人分页
     */
    PageResult<AlarmHandlerDO> getAlarmHandlerPage(AlarmHandlerPageReqVO pageReqVO);

}