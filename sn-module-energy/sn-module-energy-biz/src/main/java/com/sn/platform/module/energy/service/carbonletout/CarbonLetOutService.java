package com.sn.platform.module.energy.service.carbonletout;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbonletout.vo.*;
import com.sn.platform.module.energy.dal.dataobject.carbonletout.CarbonLetOutDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 碳排放管理 Service 接口
 *
 * @author 超级管理员
 */
public interface CarbonLetOutService {

    /**
     * 创建碳排放管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCarbonLetOut(@Valid CarbonLetOutCreateReqVO createReqVO);

    /**
     * 更新碳排放管理
     *
     * @param updateReqVO 更新信息
     */
    void updateCarbonLetOut(@Valid CarbonLetOutUpdateReqVO updateReqVO);

    /**
     * 删除碳排放管理
     *
     * @param id 编号
     */
    void deleteCarbonLetOut(Long id);

    /**
    * 批量删除碳排放管理
    * @param ids ids
    */
    void deleteBatchCarbonLetOut(Set<Long> ids);

    /**
     * 获得碳排放管理
     *
     * @param id 编号
     * @return 碳排放管理
     */
    CarbonLetOutDO getCarbonLetOut(Long id);

    /**
     * 获得碳排放管理列表
     *
     * @param ids 编号
     * @return 碳排放管理列表
     */
    List<CarbonLetOutDO> getCarbonLetOutList(Collection<Long> ids);

    /**
     * 获得碳排放管理分页
     *
     * @param pageReqVO 分页查询
     * @return 碳排放管理分页
     */
    PageResult<CarbonLetOutDO> getCarbonLetOutPage(CarbonLetOutPageReqVO pageReqVO);

    /**
     * 获得碳排放管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 碳排放管理列表
     */
    List<CarbonLetOutDO> getCarbonLetOutList(CarbonLetOutExportReqVO exportReqVO);

    /**
    * 获得所有碳排放管理列表
    * @return 碳排放管理列表
    */
    List<CarbonLetOutDO> getAllCarbonLetOutList();

    /**
     * 报表-根据能源类型统计饼图
     * @param vo 入参
     * @return 结果
     */
    CountToEnergyVO countToEnergyType(CarbonLetOutCountVO vo);

    /**
     * 报表-根据范围类型统计饼图
     * @param vo 入参
     * @return 结果
     */
    CountToRadiusVO countToRadiusType(CarbonLetOutCountVO vo);

    /**
     * 报表-设备排放分布条形图
     * @param vo 入参
     * @return 结果
     */
    List<CountDeviceTypeVO> countDeviceDistribute(CarbonLetOutCountVO vo);

    /**
     * 报表-设备排放对比条形图
     * @param vo 入参
     * @return 结果
     */
    List<CountDeviceTypeCompareVO> countDeviceCompare(CarbonLetOutCountVO vo);

    /**
     * 报表-能源排放对比条形图
     * @param vo 入参
     * @return 结果
     */
    List<CountDeviceTypeCompareVO> countEnergyCompare(CarbonLetOutCountVO vo);

    /**
     * 碳排放设备数据生成任务
     * 按月统计
     */
    void carbonLetOutDeviceJob();
}
