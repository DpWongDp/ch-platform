package com.sn.platform.module.assets.service.devicemodelhis;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mq.rocketmq.message.DeviceMessage;
import com.sn.platform.module.assets.api.driver.model.LatestWeatherStation;
import com.sn.platform.module.assets.controller.admin.devicemodelhis.vo.*;
import com.sn.platform.module.assets.dal.dataobject.devicemodelhis.DeviceModelHisDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 设备历史数据关联 Service 接口
 *
 * @author 广西文船
 */
public interface DeviceModelHisService {

    /**
     * 创建设备历史数据关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDeviceModelHis(@Valid DeviceModelHisCreateReqVO createReqVO);

    /**
     * 更新设备历史数据关联
     *
     * @param updateReqVO 更新信息
     */
    void updateDeviceModelHis(@Valid DeviceModelHisUpdateReqVO updateReqVO);

    /**
     * 删除设备历史数据关联
     *
     * @param id 编号
     */
    void deleteDeviceModelHis(Long id);

    /**
    * 批量删除设备历史数据关联
    * @param ids ids
    */
    void deleteBatchDeviceModelHis(Set<Long> ids);

    /**
     * 获得设备历史数据关联
     *
     * @param id 编号
     * @return 设备历史数据关联
     */
    DeviceModelHisDO getDeviceModelHis(Long id);

    /**
     * 获得设备历史数据关联列表
     *
     * @param ids 编号
     * @return 设备历史数据关联列表
     */
    List<DeviceModelHisDO> getDeviceModelHisList(Collection<Long> ids);

    /**
     * 获得设备历史数据关联分页
     *
     * @param pageReqVO 分页查询
     * @return 设备历史数据关联分页
     */
    PageResult<DeviceModelHisDO> getDeviceModelHisPage(DeviceModelHisPageReqVO pageReqVO);

    /**
     * 获得设备历史数据关联列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 设备历史数据关联列表
     */
    List<DeviceModelHisDO> getDeviceModelHisList(DeviceModelHisExportReqVO exportReqVO);


    /**
    * 获得所有设备历史数据关联列表
    *
    * @return 设备历史数据关联列表
    */
    List<DeviceModelHisDO> getAllDeviceModelHisList();
    /**
     * 获得所有设备历史数据关联列表
     *
     * @return 设备历史数据关联列表
     */
    DeviceModelHisStatisticRespVO deviceRunStatistics(String deviceCode);

    /**
     * 运行状态统计
     * @param deviceCode 设备Code
     * @param type 类型
     * @return 结果
     */
    List<DeviceRunStatusRespVO> deviceRunStatus(String deviceCode,String type);

    /**
     * 运行趋势
     *
     * @return 运行趋势
     */
    List<DeviceModelHisDeviceRespVO> deviceRunTrend(String deviceCode, String date,String modelType);

    /**
     * 运行趋势(根据所传入的时间)
     *
     * @return 运行趋势(根据所传入的时间)
     */
    List<DeviceModelHisDeviceRespVO> deviceRunTrendByDate(String deviceCode, String startTime,String endTime,String modelType);

    /**
     * 定时查询气象站属性汇总存入数据
     */
    List<LatestWeatherStation> insertWeatherDataJob(boolean insert);
    /**
     * 创建设备历史数据关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    void createModelHis(@Valid DeviceMessage createReqVO);
}
