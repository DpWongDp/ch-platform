package com.sn.platform.module.energy.service.location;

import java.util.*;
import jakarta.validation.*;
import com.sn.platform.module.energy.controller.admin.location.vo.*;
import com.sn.platform.module.energy.dal.dataobject.location.LocationDO;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 能源区域维度 Service 接口
 *
 * @author laona
 */
public interface LocationService extends IService<LocationDO> {

    /**
     * 创建能源区域维度
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createLocation(@Valid LocationSaveReqVO createReqVO);

    /**
     * 更新能源区域维度
     *
     * @param updateReqVO 更新信息
     */
    void updateLocation(@Valid LocationSaveReqVO updateReqVO);

    /**
     * 删除能源区域维度
     *
     * @param id 编号
     */
    void deleteLocation(String id);

    /**
     * 获得能源区域维度
     *
     * @param id 编号
     * @return 能源区域维度
     */
    LocationDO getLocation(String id);

    /**
    * 获得所有能源区域维度列表
    *
    * @param pageReqVO 查询参数
    * @return 所有能源区域维度列表
    */
    List<LocationDO> getAllLocationList(LocationPageReqVO pageReqVO);

    /**
     * 获得能源区域维度列表
     *
     * @param listReqVO 查询条件
     * @return 能源区域维度列表
     */
    List<LocationDO> getLocationList(LocationListReqVO listReqVO);

}