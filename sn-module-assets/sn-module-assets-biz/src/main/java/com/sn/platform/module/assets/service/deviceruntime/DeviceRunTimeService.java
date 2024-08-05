package com.sn.platform.module.assets.service.deviceruntime;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.deviceruntime.vo.DeviceRunTimeCreateReqVO;
import com.sn.platform.module.assets.controller.admin.deviceruntime.vo.DeviceRunTimeExportReqVO;
import com.sn.platform.module.assets.controller.admin.deviceruntime.vo.DeviceRunTimePageReqVO;
import com.sn.platform.module.assets.controller.admin.deviceruntime.vo.DeviceRunTimeUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.deviceruntime.DeviceRunTimeDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 设备运行时长记录 Service 接口
 *
 * @author 超级管理员
 */
public interface DeviceRunTimeService {

    /**
     * 创建设备运行时长记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDeviceRunTime(@Valid DeviceRunTimeCreateReqVO createReqVO);

    /**
     * 更新设备运行时长记录
     *
     * @param updateReqVO 更新信息
     */
    void updateDeviceRunTime(@Valid DeviceRunTimeUpdateReqVO updateReqVO);

    /**
     * 删除设备运行时长记录
     *
     * @param id 编号
     */
    void deleteDeviceRunTime(Long id);

    /**
    * 批量删除设备运行时长记录
    * @param ids ids
    */
    void deleteBatchDeviceRunTime(Set<Long> ids);

    /**
     * 获得设备运行时长记录
     *
     * @param id 编号
     * @return 设备运行时长记录
     */
    DeviceRunTimeDO getDeviceRunTime(Long id);

    /**
     * 获得设备运行时长记录列表
     *
     * @param ids 编号
     * @return 设备运行时长记录列表
     */
    List<DeviceRunTimeDO> getDeviceRunTimeList(Collection<Long> ids);

    /**
     * 获得设备运行时长记录分页
     *
     * @param pageReqVO 分页查询
     * @return 设备运行时长记录分页
     */
    PageResult<DeviceRunTimeDO> getDeviceRunTimePage(DeviceRunTimePageReqVO pageReqVO);

    /**
     * 获得设备运行时长记录列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 设备运行时长记录列表
     */
    List<DeviceRunTimeDO> getDeviceRunTimeList(DeviceRunTimeExportReqVO exportReqVO);


    /**
    * 获得所有设备运行时长记录列表
    *
    * @return 设备运行时长记录列表
    */
    List<DeviceRunTimeDO> getAllDeviceRunTimeList();

    /**
     * 公共处理需要处理的数据
     * @param list 待处理数据
     * @param type 处理数据类型
     */
    void handleAllData(List<String> list,String type);

}
