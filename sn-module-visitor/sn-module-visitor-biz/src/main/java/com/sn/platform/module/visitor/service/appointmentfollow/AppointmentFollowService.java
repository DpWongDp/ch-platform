package com.sn.platform.module.visitor.service.appointmentfollow;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.visitor.controller.admin.appointmentfollow.vo.AppointmentFollowPageReqVO;
import com.sn.platform.module.visitor.controller.admin.appointmentfollow.vo.AppointmentFollowSaveReqVO;
import com.sn.platform.module.visitor.dal.dataobject.appointmentfollow.AppointmentFollowDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 预约随访人员 Service 接口
 *
 * @author 系统管理员
 */
public interface AppointmentFollowService {

    /**
     * 创建预约随访人员
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createAppointmentFollow(@Valid AppointmentFollowSaveReqVO createReqVO);

    /**
     * 批量创建预约随访人员
     * @param createReqVOList 创建信息列表
     */
    void batchCreateAppointmentFollow(@Valid List<AppointmentFollowSaveReqVO> createReqVOList,
                                      String appointmentId);

    /**
     * 更新预约随访人员
     *
     * @param updateReqVO 更新信息
     */
    void updateAppointmentFollow(@Valid AppointmentFollowSaveReqVO updateReqVO);

    /**
     * 删除预约随访人员
     *
     * @param id 编号
     */
    void deleteAppointmentFollow(String id);

    /**
     * 获得预约随访人员
     *
     * @param id 编号
     * @return 预约随访人员
     */
    AppointmentFollowDO getAppointmentFollow(String id);

    /**
    * 获得所有预约随访人员列表
    *
    * @param pageReqVO 查询参数
    * @return 所有预约随访人员列表
    */
    List<AppointmentFollowDO> getAllAppointmentFollowList(AppointmentFollowPageReqVO pageReqVO);

    /**
     * 获得预约随访人员分页
     *
     * @param pageReqVO 分页查询
     * @return 预约随访人员分页
     */
    PageResult<AppointmentFollowDO> getAppointmentFollowPage(AppointmentFollowPageReqVO pageReqVO);

}