package com.sn.platform.module.cockpit.service.convenientPassage;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.ComeGo;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.EstateVisitorRegisterRecord;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.PageModel;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.req.ComeGoByDayReqVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.req.ComeGoByHourReqVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.resp.CarportStateRespVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.resp.CountByPassTypeRespVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.resp.ParkingComeGoStatisticsRespVO;
import com.sn.platform.module.security.api.parking.dto.resp.ParkingInfoListRespDTO;
import com.sn.platform.module.security.api.parking.dto.resp.ParkingRecordPageRespDTO;
import com.sn.platform.module.security.api.parking.dto.resp.VehicleCountRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoStatisticsRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.PersonnelAccessRespDTO;
import com.sn.platform.module.security.api.security.dto.AlarmChartRespDTO;
import com.sn.platform.module.security.api.security.dto.BimAlarmQueryReqDTO;

import java.util.List;
import java.util.Map;

/**
 * @author 94427
 * @version 1.0
 * @description: bim-便捷通行分析 Service 接口
 * @date 2025/1/3
 */
public interface BimConvenientPassageService {

    /**
     * 人员出入统计
     * 入参为null则查所有区域的统计信息
     * 如果不为null，则按指定区域code进行统计
     * @param enterDeviceIds 进闸机
     * @param exitDeviceIds 出闸机
     * @return 统计信息
     */
    ComeGoStatisticsRespDTO countComeGoStatistics(String enterDeviceIds, String exitDeviceIds);

    /**
     * 园区访客出入情况(1个月内按日统计)
     * @param reqVO 请求对象
     * @return 统计结果
     */
    List<Map<String,Object>> countComeGoByDay(ComeGoByDayReqVO reqVO);

    /**
     * 根据区域编码统计前台放行与预约来访的人数
     * @param deviceLocationCode 区域编码
     * @return 统计结果
     */
    CountByPassTypeRespVO countByPassType(String deviceLocationCode);

    /**
     * 获取所有停车场车位信息统计结果
     * @return 车位信息
     */
    CarportStateRespVO countCarportState();

    /**
     * 停车场出入情况
     * @return 统计结果
     */
    ParkingComeGoStatisticsRespVO countParkComeGoStatistics();

    /**
     * 人员通行记录出入情况统计(24小时)
     * @param reqVO 请求对象(包括:开始时间、结束时间、通行类型)
     * @return 统计结果
     */
    List<Map<String,Object>> accessCountComeGoByHour(ComeGoByHourReqVO reqVO);

    /**
     * 车辆通行记录出入情况统计(24小时)
     * @param reqVO 请求对象(包括:开始时间、结束时间、通行类型)
     * @return 统计结果
     */
    List<Map<String,Object>> parkingCountComeGoByHour(ComeGoByHourReqVO reqVO);

    /**
     * 分页获取访客信息
     * @param estateVisitorRegisterRecord 过滤信息(开始时间、结束时间、状态、手机号码、来访者姓名)
     * @param pageModel 分页信息(当前页码、记录条数)
     * @return 分页信息
     */
    PageModel<EstateVisitorRegisterRecord> visitorList(
            EstateVisitorRegisterRecord estateVisitorRegisterRecord, PageModel pageModel);

    /**
     * 分页查询车辆出入列表
     * @param comeGo 过滤信息(车辆唯一id、车牌号、记录条数、入场道闸设备编码、出场道闸设备编码)
     * @param pageModel 分页信息(当前页码、记录条数)
     * @return 分页信息
     */
    PageModel<ComeGo> comeGoList(ComeGo comeGo, PageModel pageModel);

    /**
     * 获取停车场使用情况列表
     * @return 停车场信息列表
     */
    List<ParkingInfoListRespDTO> countCarportStateList();

    /**
     * 按报警类型统计某年内的警报次数Echarts图表
     * @param reqDTO 查询条件类（开始时间、结束时间、警报类型以及租户编号）
     * @return 某年内的警报次数
     */
    AlarmChartRespDTO abnormalAlarmTrend(BimAlarmQueryReqDTO reqDTO);

    /**
     * 今日人员通行记录
     * @param pageModel 分页查询类
     * @return 人员通行记录
     */
    PageModel<PersonnelAccessRespDTO> statisticPersonList(PageModel pageModel);

    /**
     * 查看今日、本月、本年的车辆进出情况以及环比
     * @return 今日、本月、本年的车辆进出情况以及环比
     */
    VehicleCountRespDTO vehicleCount();

    /**
     * 分页获取通道编码下的车辆通行记录
     * @param deviceCode 设备通道编码
     * @param pageModel 分页查询参数
     * @return 车辆通行记录
     */
    PageResult<ParkingRecordPageRespDTO> getVehicleRecordByDeviceCode(PageModel pageModel, String deviceCode);
}
