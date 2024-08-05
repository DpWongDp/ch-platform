package com.sn.platform.module.assets.service.devicerunlogs;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.devicerunlogs.vo.DeviceRunLogsCreateReqVO;
import com.sn.platform.module.assets.controller.admin.devicerunlogs.vo.DeviceRunLogsExportReqVO;
import com.sn.platform.module.assets.controller.admin.devicerunlogs.vo.DeviceRunLogsPageReqVO;
import com.sn.platform.module.assets.controller.admin.devicerunlogs.vo.DeviceRunLogsUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.devicemodelhis.DeviceModelHisDO;
import com.sn.platform.module.assets.dal.dataobject.devicerunlogs.DeviceRunLogsDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 设备运行时长日志记录 Service 接口
 *
 * @author 超级管理员
 */
public interface DeviceRunLogsService {

    /**
     * 创建设备运行时长日志记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDeviceRunLogs(@Valid DeviceRunLogsCreateReqVO createReqVO);

    /**
     * 更新设备运行时长日志记录
     *
     * @param updateReqVO 更新信息
     */
    void updateDeviceRunLogs(@Valid DeviceRunLogsUpdateReqVO updateReqVO);

    /**
     * 删除设备运行时长日志记录
     *
     * @param id 编号
     */
    void deleteDeviceRunLogs(Long id);

    /**
    * 批量删除设备运行时长日志记录
    * @param ids ids
    */
    void deleteBatchDeviceRunLogs(Set<Long> ids);

    /**
     * 获得设备运行时长日志记录
     *
     * @param id 编号
     * @return 设备运行时长日志记录
     */
    DeviceRunLogsDO getDeviceRunLogs(Long id);

    /**
     * 获得设备运行时长日志记录列表
     *
     * @param ids 编号
     * @return 设备运行时长日志记录列表
     */
    List<DeviceRunLogsDO> getDeviceRunLogsList(Collection<Long> ids);

    /**
     * 获得设备运行时长日志记录分页
     *
     * @param pageReqVO 分页查询
     * @return 设备运行时长日志记录分页
     */
    PageResult<DeviceRunLogsDO> getDeviceRunLogsPage(DeviceRunLogsPageReqVO pageReqVO);

    /**
     * 获得设备运行时长日志记录列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 设备运行时长日志记录列表
     */
    List<DeviceRunLogsDO> getDeviceRunLogsList(DeviceRunLogsExportReqVO exportReqVO);


    /**
    * 获得所有设备运行时长日志记录列表
    *
    * @return 设备运行时长日志记录列表
    */
    List<DeviceRunLogsDO> getAllDeviceRunLogsList();

    /**
     * 创建设备设备运行时长日志记录列表
     *
     * @param deviceDO 创建信息
     * @param deviceId 设备id
     * @return 编号
     */
    void createDeviceRunLogs(@Valid DeviceModelHisDO deviceDO, Long deviceId);
}
