package com.sn.platform.module.assets.service.devicespacerelation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.devicespacerelation.vo.DeviceSpaceRelationCreateReqVO;
import com.sn.platform.module.assets.controller.admin.devicespacerelation.vo.DeviceSpaceRelationExportReqVO;
import com.sn.platform.module.assets.controller.admin.devicespacerelation.vo.DeviceSpaceRelationPageReqVO;
import com.sn.platform.module.assets.controller.admin.devicespacerelation.vo.DeviceSpaceRelationUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.devicespacerelation.DeviceSpaceRelationDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 设备空间关系 Service 接口
 *
 * @author ZHH
 */
public interface DeviceSpaceRelationService {

    /**
     * 创建设备空间关系
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDeviceSpaceRelation(@Valid DeviceSpaceRelationCreateReqVO createReqVO);

    /**
     * 更新设备空间关系
     *
     * @param updateReqVO 更新信息
     */
    void updateDeviceSpaceRelation(@Valid DeviceSpaceRelationUpdateReqVO updateReqVO);

    /**
     * 删除设备空间关系
     *
     * @param id 编号
     */
    void deleteDeviceSpaceRelation(Long id);

    /**
    * 批量删除设备空间关系
    * @param ids ids
    */
    void deleteBatchDeviceSpaceRelation(Set<Long> ids);

    /**
     * 获得设备空间关系
     *
     * @param id 编号
     * @return 设备空间关系
     */
    DeviceSpaceRelationDO getDeviceSpaceRelation(Long id);

    /**
     * 获得设备空间关系列表
     *
     * @param ids 编号
     * @return 设备空间关系列表
     */
    List<DeviceSpaceRelationDO> getDeviceSpaceRelationList(Collection<Long> ids);

    /**
     * 获得设备空间关系分页
     *
     * @param pageReqVO 分页查询
     * @return 设备空间关系分页
     */
    PageResult<DeviceSpaceRelationDO> getDeviceSpaceRelationPage(DeviceSpaceRelationPageReqVO pageReqVO);

    /**
     * 获得设备空间关系列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 设备空间关系列表
     */
    List<DeviceSpaceRelationDO> getDeviceSpaceRelationList(DeviceSpaceRelationExportReqVO exportReqVO);

}
