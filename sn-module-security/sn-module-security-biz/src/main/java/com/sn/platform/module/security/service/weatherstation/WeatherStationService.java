package com.sn.platform.module.security.service.weatherstation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.weatherstation.vo.WeatherStationCreateReqVO;
import com.sn.platform.module.security.controller.admin.weatherstation.vo.WeatherStationExportReqVO;
import com.sn.platform.module.security.controller.admin.weatherstation.vo.WeatherStationPageReqVO;
import com.sn.platform.module.security.controller.admin.weatherstation.vo.WeatherStationUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.weatherstation.WeatherStationDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 气象站属性记录 Service 接口
 *
 * @author 超级管理员
 */
public interface WeatherStationService {

    /**
     * 创建气象站属性记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createWeatherStation(@Valid WeatherStationCreateReqVO createReqVO);

    /**
     * 更新气象站属性记录
     *
     * @param updateReqVO 更新信息
     */
    void updateWeatherStation(@Valid WeatherStationUpdateReqVO updateReqVO);

    /**
     * 删除气象站属性记录
     *
     * @param id 编号
     */
    void deleteWeatherStation(Long id);

    /**
    * 批量删除气象站属性记录
    * @param ids ids
    */
    void deleteBatchWeatherStation(Set<Long> ids);

    /**
     * 获得气象站属性记录
     *
     * @param id 编号
     * @return 气象站属性记录
     */
    WeatherStationDO getWeatherStation(Long id);

    /**
     * 获得气象站属性记录列表
     *
     * @param ids 编号
     * @return 气象站属性记录列表
     */
    List<WeatherStationDO> getWeatherStationList(Collection<Long> ids);

    /**
     * 获得气象站属性记录分页
     *
     * @param pageReqVO 分页查询
     * @return 气象站属性记录分页
     */
    PageResult<WeatherStationDO> getWeatherStationPage(WeatherStationPageReqVO pageReqVO);

    /**
     * 获得气象站属性记录列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 气象站属性记录列表
     */
    List<WeatherStationDO> getWeatherStationList(WeatherStationExportReqVO exportReqVO);


    /**
    * 获得所有气象站属性记录列表
    *
    * @return 气象站属性记录列表
    */
    List<WeatherStationDO> getAllWeatherStationList();

}
