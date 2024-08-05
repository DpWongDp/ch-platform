package com.sn.platform.module.assets.service.scenedevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.scenedevice.vo.SceneDeviceCreateReqVO;
import com.sn.platform.module.assets.controller.admin.scenedevice.vo.SceneDeviceExportReqVO;
import com.sn.platform.module.assets.controller.admin.scenedevice.vo.SceneDevicePageReqVO;
import com.sn.platform.module.assets.controller.admin.scenedevice.vo.SceneDeviceUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.scenedevice.SceneDeviceDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 生产设备场景关联设备管理 Service 接口
 *
 * @author 广西文船
 */
public interface SceneDeviceService {

    /**
     * 创建生产设备场景关联设备管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSceneDevice(@Valid SceneDeviceCreateReqVO createReqVO);

    /**
     * 更新生产设备场景关联设备管理
     *
     * @param updateReqVO 更新信息
     */
    void updateSceneDevice(@Valid SceneDeviceUpdateReqVO updateReqVO);

    /**
     * 删除生产设备场景关联设备管理
     *
     * @param id 编号
     */
    void deleteSceneDevice(Long id);

    /**
    * 批量删除生产设备场景关联设备管理
    * @param ids ids
    */
    void deleteBatchSceneDevice(Set<Long> ids);

    /**
     * 获得生产设备场景关联设备管理
     *
     * @param id 编号
     * @return 生产设备场景关联设备管理
     */
    SceneDeviceDO getSceneDevice(Long id);

    /**
     * 获得生产设备场景关联设备管理列表
     *
     * @param ids 编号
     * @return 生产设备场景关联设备管理列表
     */
    List<SceneDeviceDO> getSceneDeviceList(Collection<Long> ids);

    /**
     * 获得生产设备场景关联设备管理分页
     *
     * @param pageReqVO 分页查询
     * @return 生产设备场景关联设备管理分页
     */
    PageResult<SceneDeviceDO> getSceneDevicePage(SceneDevicePageReqVO pageReqVO);

    /**
     * 获得生产设备场景关联设备管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 生产设备场景关联设备管理列表
     */
    List<SceneDeviceDO> getSceneDeviceList(SceneDeviceExportReqVO exportReqVO);


    /**
    * 获得所有生产设备场景关联设备管理列表
    *
    * @return 生产设备场景关联设备管理列表
    */
    List<SceneDeviceDO> getAllSceneDeviceList();

}
