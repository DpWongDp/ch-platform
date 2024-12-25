package com.sn.platform.module.building.service.checkorderdevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.checkorderdevice.vo.CheckDeviceExcelRespVO;
import com.sn.platform.module.building.controller.admin.checkorderdevice.vo.CheckOrderDeviceExcelRespVO;
import com.sn.platform.module.building.controller.admin.checkorderdevice.vo.CheckOrderDevicePageReqVO;
import com.sn.platform.module.building.controller.admin.checkorderdevice.vo.CheckOrderDeviceSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.checkorderdevice.CheckOrderDeviceDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 资产盘点设备 Service 接口
 *
 * @author 顺德农商行
 */
public interface CheckOrderDeviceService {

    /**
     * 创建资产盘点设备
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCheckOrderDevice(@Valid CheckOrderDeviceSaveReqVO createReqVO);

    /**
     * 更新资产盘点设备
     *
     * @param updateReqVO 更新信息
     */
    void updateCheckOrderDevice(@Valid CheckOrderDeviceSaveReqVO updateReqVO);

    /**
     * 删除资产盘点设备
     *
     * @param id 编号
     */
    void deleteCheckOrderDevice(Long id);

    /**
     * 获得资产盘点设备
     *
     * @param id 编号
     * @return 资产盘点设备
     */
    CheckOrderDeviceDO getCheckOrderDevice(Long id);

    /**
     * 获得资产盘点设备分页
     *
     * @param pageReqVO 分页查询
     * @return 资产盘点设备分页
     */
    PageResult<CheckOrderDeviceDO> getCheckOrderDevicePage(CheckOrderDevicePageReqVO pageReqVO);
    /**
     * 获得资产盘点设备分页-盘点记录
     *
     * @param pageReqVO 分页查询
     * @return 资产盘点设备分页
     */
    PageResult<CheckOrderDeviceDO> getCheckDevicePage(CheckOrderDevicePageReqVO pageReqVO);
    /**
     * 获得资产盘点设备列表
     *
     * @param pageReqVO 分页查询
     * @return 资产盘点设备列表
     */
    List<CheckDeviceExcelRespVO> getCheckOrderDeviceList(CheckOrderDevicePageReqVO pageReqVO);
    /**
     * 获得资产盘点设备分页-盘点记录
     *
     * @param pageReqVO 分页查询
     * @return 资产盘点设备分页
     */
    List<CheckOrderDeviceExcelRespVO> getCheckDeviceList(CheckOrderDevicePageReqVO pageReqVO);
}