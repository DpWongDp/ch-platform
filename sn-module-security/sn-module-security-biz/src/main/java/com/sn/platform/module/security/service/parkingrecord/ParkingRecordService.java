package com.sn.platform.module.security.service.parkingrecord;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.req.*;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.resp.HomeParkingDayRespVO;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.resp.ParkingRecordStandardPageRespVO;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.resp.ParkingRecordTenantCountRespVO;
import com.sn.platform.module.security.controller.admin.parkingrecord.vo.resp.ParkingRecordTrendRespVO;
import com.sn.platform.module.security.dal.dataobject.parkingrecord.ParkingRecordDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 停车场过车记录 Service 接口
 *
 * @author 超级管理员
 */
public interface ParkingRecordService extends IService<ParkingRecordDO> {

    /**
     * 创建停车场过车记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createParkingRecord(@Valid ParkingRecordSaveReqVO createReqVO);

    /**
     * 更新停车场过车记录
     *
     * @param updateReqVO 更新信息
     */
    void updateParkingRecord(@Valid ParkingRecordSaveReqVO updateReqVO);

    /**
     * 删除停车场过车记录
     *
     * @param id 编号
     */
    void deleteParkingRecord(String id);

    /**
     * 获得停车场过车记录
     *
     * @param id 编号
     * @return 停车场过车记录
     */
    ParkingRecordDO getParkingRecord(String id);

    /**
    * 获得所有停车场过车记录列表
    *
    * @param pageReqVO 查询参数
    * @return 所有停车场过车记录列表
    */
    List<ParkingRecordDO> getAllParkingRecordList(ParkingRecordPageReqVO pageReqVO);

    /**
     * 获得停车场过车记录分页
     *
     * @param pageReqVO 分页查询
     * @return 停车场过车记录分页
     */
    PageResult<ParkingRecordDO> getParkingRecordPage(ParkingRecordPageReqVO pageReqVO);

    /**
     * 获得停车场标准过车记录分页
     * @param pageReqVO 分页查询信息
     * @return 停车场标准过车记录分页
     */
    PageResult<ParkingRecordStandardPageRespVO> getParkingRecordStandardPage(ParkingRecordStandardPageReqVO pageReqVO);

    /**
     * 获取各租户出入场统计信息
     * @param reqVO 时间范围
     * @return 进出场统计结果
     */
    List<ParkingRecordTenantCountRespVO> countTotalGroup(ParkingRecordCountReqVO reqVO);

    /**
     * 获取当前租户出入场统计信息
     * @param reqVO 时间范围
     * @return 进出场统计结果
     */
    ParkingRecordTenantCountRespVO countTotalPark(ParkingRecordCountReqVO reqVO);

    /**
     * 统计车辆通行记录趋势
     * @param reqVO 时间返回
     * @return 趋势统计结果
     */
    List<ParkingRecordTrendRespVO> statisticsRecordTrend(ParkingRecordStatisticsReqVO reqVO);

    /**
     * 统计车辆进场情况
     * @return 统计结果
     */
    HomeParkingDayRespVO  statisticsEnterRecordHome(String parkingCodes);

}