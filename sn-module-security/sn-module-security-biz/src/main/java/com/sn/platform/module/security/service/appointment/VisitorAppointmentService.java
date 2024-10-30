package com.sn.platform.module.security.service.appointment;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.appointment.vo.AppointmentSaveReqVO;
import com.sn.platform.module.security.controller.admin.appointment.vo.VisitorAppointmentHandleReqVO;
import com.sn.platform.module.security.controller.admin.appointment.vo.VisitorAppointmentPageReqVO;
import com.sn.platform.module.security.dal.dataobject.appointment.VisitorAppointmentDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 访客预约 Service 接口
 *
 * @author 系统管理员
 */
public interface VisitorAppointmentService {

    /**
     * 创建访客预约
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createAppointment(@Valid AppointmentSaveReqVO createReqVO);

    /**
     * 更新访客预约
     *
     * @param updateReqVO 更新信息
     */
    void updateAppointment(@Valid AppointmentSaveReqVO updateReqVO);

    /**
     * 审批预约记录
     * @param reqVO 请求入参
     * @return 审批结果
     */
    Boolean approve(VisitorAppointmentHandleReqVO reqVO);

    /**
     * 删除访客预约
     *
     * @param id 编号
     */
    void deleteAppointment(String id);

    /**
     * 获得访客预约
     *
     * @param id 编号
     * @return 访客预约
     */
    VisitorAppointmentDO getAppointment(String id);

    /**
    * 获得所有访客预约列表
    *
    * @param pageReqVO 查询参数
    * @return 所有访客预约列表
    */
    List<VisitorAppointmentDO> getAllAppointmentList(VisitorAppointmentPageReqVO pageReqVO);

    /**
     * 获得访客预约分页
     *
     * @param pageReqVO 分页查询
     * @return 访客预约分页
     */
    PageResult<VisitorAppointmentDO> getAppointmentPage(VisitorAppointmentPageReqVO pageReqVO);

}