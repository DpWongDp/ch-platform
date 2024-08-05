package com.sn.platform.module.energy.service.carbonneutralizeelectricity;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo.CarbonNeutralizeElectricityCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo.CarbonNeutralizeElectricityExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo.CarbonNeutralizeElectricityPageReqVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo.CarbonNeutralizeElectricityUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbonneutralizeelectricity.CarbonNeutralizeElectricityDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 碳中和-充电/光伏 Service 接口
 *
 * @author 超级管理员
 */
public interface CarbonNeutralizeElectricityService {

    /**
     * 创建碳中和-充电/光伏
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCarbonNeutralizeElectricity(@Valid CarbonNeutralizeElectricityCreateReqVO createReqVO);

    /**
     * 更新碳中和-充电/光伏
     *
     * @param updateReqVO 更新信息
     */
    void updateCarbonNeutralizeElectricity(@Valid CarbonNeutralizeElectricityUpdateReqVO updateReqVO);

    /**
     * 删除碳中和-充电/光伏
     *
     * @param id 编号
     */
    void deleteCarbonNeutralizeElectricity(Long id);

    /**
    * 批量删除碳中和-充电/光伏
    * @param ids ids
    */
    void deleteBatchCarbonNeutralizeElectricity(Set<Long> ids);

    /**
     * 获得碳中和-充电/光伏
     *
     * @param id 编号
     * @return 碳中和-充电/光伏
     */
    CarbonNeutralizeElectricityDO getCarbonNeutralizeElectricity(Long id);

    /**
     * 获得碳中和-充电/光伏列表
     *
     * @param ids 编号
     * @return 碳中和-充电/光伏列表
     */
    List<CarbonNeutralizeElectricityDO> getCarbonNeutralizeElectricityList(Collection<Long> ids);

    /**
     * 获得碳中和-充电/光伏分页
     *
     * @param pageReqVO 分页查询
     * @return 碳中和-充电/光伏分页
     */
    PageResult<CarbonNeutralizeElectricityDO> getCarbonNeutralizeElectricityPage(CarbonNeutralizeElectricityPageReqVO pageReqVO);

    /**
     * 获得碳中和-充电/光伏列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 碳中和-充电/光伏列表
     */
    List<CarbonNeutralizeElectricityDO> getCarbonNeutralizeElectricityList(CarbonNeutralizeElectricityExportReqVO exportReqVO);


    /**
    * 获得所有碳中和-充电/光伏列表
    *
    * @return 碳中和-充电/光伏列表
    */
    List<CarbonNeutralizeElectricityDO> getAllCarbonNeutralizeElectricityList();

    /**
     * 碳中和-光伏减排\充电减排数据生成任务
     */
    void solarPowerAndChargingDataJob();

}
