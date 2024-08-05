package com.sn.platform.module.energy.service.devicedrawing;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.devicedrawing.vo.*;
import com.sn.platform.module.energy.dal.dataobject.devicedrawing.DeviceDrawingDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 能源设备图纸关联 Service 接口
 *
 * @author 广西文船
 */
public interface DeviceDrawingService {

    /**
     * 创建能源设备图纸关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDeviceDrawing(@Valid DeviceDrawingCreateReqVO createReqVO);

    /**
     * 更新能源设备图纸关联
     *
     * @param updateReqVO 更新信息
     */
    void updateDeviceDrawing(@Valid DeviceDrawingUpdateReqVO updateReqVO);

    /**
     * 删除能源设备图纸关联
     *
     * @param id 编号
     */
    void deleteDeviceDrawing(Long id);

    /**
    * 批量删除能源设备图纸关联
    * @param ids ids
    */
    void deleteBatchDeviceDrawing(Set<Long> ids);

    /**
     * 获得能源设备图纸关联
     *
     * @param id 编号
     * @return 能源设备图纸关联
     */
    DeviceDrawingDO getDeviceDrawing(Long id);

    /**
     * 获得能源设备图纸关联列表
     *
     * @param ids 编号
     * @return 能源设备图纸关联列表
     */
    List<DeviceDrawingDO> getDeviceDrawingList(Collection<Long> ids);

    /**
     * 获得能源设备图纸关联分页
     *
     * @param pageReqVO 分页查询
     * @return 能源设备图纸关联分页
     */
    PageResult<DeviceDrawingRespVO> getDeviceDrawingPage(DeviceDrawingPageReqVO pageReqVO);

    /**
     * 获得能源设备图纸关联列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 能源设备图纸关联列表
     */
    List<DeviceDrawingDO> getDeviceDrawingList(DeviceDrawingExportReqVO exportReqVO);


    /**
    * 获得所有能源设备图纸关联列表
    *
    * @return 能源设备图纸关联列表
    */
    List<DeviceDrawingDO> getAllDeviceDrawingList();
    /**
     * 根据设备id获取点位图纸类型的文件
     *
     * @return 能源设备图纸关联列表
     */
    List<DeviceDrawingDO> getFileOnEnergyDeviceList( DeviceDrawingExportReqVO deviceId);
}
