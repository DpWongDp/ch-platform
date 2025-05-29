package com.sn.platform.module.maintenance.service.overtimeremindconfig;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.overtimeremindconfig.vo.OvertimeRemindConfigPageReqVO;
import com.sn.platform.module.maintenance.controller.admin.overtimeremindconfig.vo.OvertimeRemindConfigSaveReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.overtimeremindconfig.OvertimeRemindConfigDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 工单超时配置 Service 接口
 *
 * @author 超级管理员
 */
public interface OvertimeRemindConfigService extends IService<OvertimeRemindConfigDO> {

    /**
     * 创建工单超时配置
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOvertimeRemindConfig(@Valid OvertimeRemindConfigSaveReqVO createReqVO);

    /**
     * 更新工单超时配置
     *
     * @param updateReqVO 更新信息
     */
    void updateOvertimeRemindConfig(@Valid OvertimeRemindConfigSaveReqVO updateReqVO);

    /**
     * 删除工单超时配置
     *
     * @param id 编号
     */
    void deleteOvertimeRemindConfig(Long id);

    /**
     * 获得工单超时配置
     *
     * @param id 编号
     * @return 工单超时配置
     */
    OvertimeRemindConfigDO getOvertimeRemindConfig(Long id);

    /**
    * 获得所有工单超时配置列表
    *
    * @param pageReqVO 查询参数
    * @return 所有工单超时配置列表
    */
    List<OvertimeRemindConfigDO> getAllOvertimeRemindConfigList(OvertimeRemindConfigPageReqVO pageReqVO);

    /**
     * 获得工单超时配置分页
     *
     * @param pageReqVO 分页查询
     * @return 工单超时配置分页
     */
    PageResult<OvertimeRemindConfigDO> getOvertimeRemindConfigPage(OvertimeRemindConfigPageReqVO pageReqVO);

}