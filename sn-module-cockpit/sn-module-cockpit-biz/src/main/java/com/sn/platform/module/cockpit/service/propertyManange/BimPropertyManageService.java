package com.sn.platform.module.cockpit.service.propertyManange;

import com.sn.platform.module.assets.api.device.dto.DeviceStatisticsRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceSubSystemRespDTO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.DeviceAlarmVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.EstateAccessControl;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.PageModel;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.req.ComeGoByHourReqVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.propertyManager.req.PersonnelComeGoByDayReqVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.propertyManager.resp.CountChildrenDeviceRespVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.propertyManager.resp.CountDeviceStatusRespVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.propertyManager.resp.FinishRateRespVO;
import com.sn.platform.module.maintenance.api.repairorder.dto.req.BaseCountDTO;

import java.util.List;
import java.util.Map;

/**
 * BimPropertyManageService 接口定义了BIM驾驶舱-物业管理运营分析模块的业务逻辑方法。
 * 该接口提供了车辆出入统计、访客出入统计、资产出入库查询、人员通行记录查询、
 * 能耗统计、会议室使用情况分析、设备维修任务查询、设备在线趋势分析、
 * 设备故障率统计、设备运行状态统计、警报列表查询、设备在线状况查询
 * 以及子区域设备总数查询等功能。
 *
 */
public interface BimPropertyManageService {

    /**
     * 车辆出入按天的月统计
     * @param reqVO 参数(包括:开始时间、结束时间、通行类型)
     * @return 统计结果
     */
    List<Map<String, Object>> countComeGoByDay(ComeGoByHourReqVO reqVO);

    /**
     * 统计访客出入情况，按天进行月度统计。
     * @param reqVO 参数(包括:开始时间、结束时间、通行类型、区域编码、通行方式)
     * @return 统计结果
     */
    List<Map<String, Object>> personnelCountComeGoByDay(PersonnelComeGoByDayReqVO reqVO);

    /**
     * 根据条件查询资产出入库情况。
     *
     * @param countDTO 包含查询条件的参数对象
     * @return JSON格式的资产出入库列表字符串
     */
    String findMixStorageList(BaseCountDTO countDTO);

    /**
     * 查询实时人员信息，按通行时间排序返回人员通行记录。
     *
     * @param pageModel 分页参数模型
     * @return 分页结果
     */
    PageModel<EstateAccessControl> accessControlList(PageModel<?> pageModel);

    /**
     * 根据区域编号按月统计能耗，返回某一年每月的电或水能耗总数。
     *
     * @param countDTO 包含统计条件的参数对象
     * @return JSON格式的能耗统计结果字符串
     */
    String countLocationByMonth(BaseCountDTO countDTO);

    /**
     * 根据条件查询会议室使用情况列表。
     *
     * @param pageModel 分页参数模型
     * @return JSON格式的会议室使用情况列表字符串
     */
    String meetingRoomList(PageModel<?> pageModel);

    /**
     * 查询会议室使用占比，根据条件返回会议室使用的比例信息。
     *
     * @return JSON格式的会议室使用占比结果字符串
     */
    String findRoomProportion();

    /**
     * 查询设备维修任务，针对园区、房建、洞库的设备维修任务进行统计。
     * @param deviceLocationCode 区域编码(1为园区根区域编码;F是房建;D是洞库)
     * @return 统计结果
     */
    Map<String,FinishRateRespVO> finishRateByDeviceLocationId(String deviceLocationCode);

    /**
     * 查询设备在线趋势，统计某月内园区、房建、洞库的设备在线情况。
     *
     * @param countDTO 包含统计条件的参数对象
     * @return JSON格式的设备在线趋势图数据字符串
     */
    String countDeviceStatusRate(BaseCountDTO countDTO);

    /**
     * 查询维保巡检完成率，统计某月内园区、房建、洞库的设备工单修复完成情况。
     * @param interval 时间维度
     * @param orderType 工单类型（1：维保，2：巡检）
     * @return 统计结果
     */
    List<Map<String, Object>> countOrderFinishRateByDay(Integer interval, Integer orderType);

    /**
     * 查询设备修复完成率，统计某月内园区、房建、洞库的设备工单修复完成情况。
     * @param interval 时间维度
     * @return 统计结果
     */
    List<Map<String, Object>> countFinishRateByDay(Integer interval);

    /**
     * 根据区域编码统计所有子系统下设备的运行状态，包括在线、离线、运行、停止、故障、报警等状态。
     *
     * @param deviceLocationCode 区域编码
     * @return 统计结果
     */
    CountDeviceStatusRespVO countAllRunStatus(String deviceLocationCode);

    /**
     * 根据条件查询设备故障警报列表，并按照最新时间降序排序。
     *
     * @param vo 包含警报查询条件的视图对象
     * @param pageModel 分页参数模型
     * @return JSON格式的警报列表分页结果字符串
     */
    String alarmList(DeviceAlarmVO vo, PageModel<DeviceAlarmVO> pageModel);

    /**
     * 根据系统分类编码和区域编号统计所有子系统下设备的在线状况。
     *
     * @param categoryCode 系统分类编码
     * @param deviceLocationCode 设备所在区域编码
     * @return JSON格式的设备在线状况统计结果字符串
     */
    String countDeviceOnlineRate(String categoryCode, String deviceLocationCode);

    /**
     * 查询父级区域下一级各区域的设备总数，根据区域编码统计所有其下一层子区域下的设备总数。
     * @param deviceLocationCode 区域编码
     * @return 统计结果list
     */
     List<CountChildrenDeviceRespVO> countChildrenDevice(String deviceLocationCode);

    /**
     * 按照租户ID，查询对应的设备在离线数量。
     * @param deviceLocationCode 区域编码
     * @return 设备在离线数量
     */
     DeviceStatisticsRespDTO countDeviceStatusSpecifiedTenant(String deviceLocationCode);


     /**
     * 统计子系统设备在离线数量（按子系统分组）
     * @return 设备在离线数量
     */
     String countSubSystemDevice();
}
