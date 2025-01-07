package com.sn.platform.module.cockpit.service.convenientPassage;

import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.req.ComeGoByDayReqVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.req.ComeGoByHourReqVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.resp.CarportStateRespVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.resp.CountByPassTypeRespVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.resp.ParkingComeGoStatisticsRespVO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoStatisticsRespDTO;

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
     * @param deviceLocationCode 区域编码
     * @return 统计信息
     */
    ComeGoStatisticsRespDTO countComeGoStatistics(String deviceLocationCode);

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
     * @return
     */
    List<Map<String,Object>> accessCountComeGoByHour(ComeGoByHourReqVO reqVO);

}
