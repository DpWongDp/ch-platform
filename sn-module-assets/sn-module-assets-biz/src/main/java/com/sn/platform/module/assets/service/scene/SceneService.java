package com.sn.platform.module.assets.service.scene;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.scene.vo.*;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.scene.SceneDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 生产设备场景管理 Service 接口
 *
 * @author 广西文船
 */
public interface SceneService {

    /**
     * 创建生产设备场景管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createScene(@Valid SceneCreateReqVO createReqVO);

    /**
     * 更新生产设备场景管理
     *
     * @param updateReqVO 更新信息
     */
    void updateScene(@Valid SceneUpdateReqVO updateReqVO);

    /**
     * 删除生产设备场景管理
     *
     * @param id 编号
     */
    void deleteScene(Long id);

    /**
    * 批量删除生产设备场景管理
    * @param ids ids
    */
    void deleteBatchScene(Set<Long> ids);

    /**
     * 获得生产设备场景管理
     *
     * @param id 编号
     * @return 生产设备场景管理
     */
    SceneDO getScene(Long id);

    /**
     * 获得生产设备场景管理列表
     *
     * @param ids 编号
     * @return 生产设备场景管理列表
     */
    List<SceneDO> getSceneList(Collection<Long> ids);

    /**
     * 获得生产设备场景管理分页
     *
     * @param pageReqVO 分页查询
     * @return 生产设备场景管理分页
     */
    PageResult<SceneDO> getScenePage(ScenePageReqVO pageReqVO);

    /**
     * 获得生产设备场景管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 生产设备场景管理列表
     */
    List<SceneDO> getSceneList(SceneExportReqVO exportReqVO);


    /**
    * 获得所有生产设备场景管理列表
    *
    * @return 生产设备场景管理列表
    */
    List<SceneDO> getAllSceneList();
    /**
     * 获得所有生产设备场景管理设备列表
     *
     * @return 生产设备场景管理设备列表
     */
    List<DeviceDO> getSceneDeviceList(Long id);
    /**
     * 创建生产设备场景关联设备管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Boolean createSceneDevice( CreateSceneDeviceReqVO createReqVO);
}
