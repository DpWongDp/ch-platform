package com.sn.platform.module.energy.service.location;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.location.vo.LocationListReqVO;
import com.sn.platform.module.energy.controller.admin.location.vo.LocationPageReqVO;
import com.sn.platform.module.energy.controller.admin.location.vo.LocationSaveReqVO;
import com.sn.platform.module.energy.controller.admin.location.vo.LocationTreeReqVO;
import com.sn.platform.module.energy.dal.dataobject.location.LocationDO;
import jakarta.validation.Valid;

import java.util.List;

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
    
    /**
     * 获得能源区域维度分页
     *
     * @param pageReqVO 分页查询
     * @return 能源区域维度分页
     */
    PageResult<LocationDO> getLocationPage(LocationPageReqVO pageReqVO);
    
    /**
     * 获得能源区域维度列表(树)
     *
     * @param treeReqVO 查询条件
     * @return 能源区域维度列表
     */
    List<LocationTreeReqVO> getLocationTree(@Valid LocationTreeReqVO treeReqVO);
}