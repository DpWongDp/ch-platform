package com.sn.platform.module.energy.service.metering;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.devicelevel.vo.DeviceLevelPageReqVO;
import com.sn.platform.module.energy.controller.admin.devicelevel.vo.DeviceLevelRespVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.*;
import com.sn.platform.module.energy.dal.dataobject.metering.MeteringDO;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 电表,水表,气表用能 Service 接口
 *
 * @author tester11
 */
public interface MeteringService {

    /**
     * 创建电表,水表,气表用能
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createMetering(@Valid MeteringCreateReqVO createReqVO);

    /**
     * 更新电表,水表,气表用能
     *
     * @param updateReqVO 更新信息
     */
    void updateMetering(@Valid MeteringUpdateReqVO updateReqVO);
    /**
     * 批量更新电表,水表,气表用能
     *
     * @param updateReqVOList 更新信息
     */
    void updateBatchMetering(@Valid List<MeteringUpdateReqVO> updateReqVOList);

    /**
     * 删除电表,水表,气表用能
     *
     * @param id 编号
     */
    void deleteMetering(Long id);

    /**
    * 批量删除电表,水表,气表用能
    * @param ids ids
    */
    void deleteBatchMetering(Set<Long> ids);

    /**
     * 获得电表,水表,气表用能
     *
     * @param id 编号
     * @return 电表,水表,气表用能
     */
    MeteringDO getMetering(Long id);

    /**
     * 获得电表,水表,气表用能列表
     *
     * @param ids 编号
     * @return 电表,水表,气表用能列表
     */
    List<MeteringDO> getMeteringList(Collection<Long> ids);

    /**
     * 获得电表,水表,气表用能分页
     *
     * @param pageReqVO 分页查询
     * @return 电表,水表,气表用能分页
     */
    PageResult<MeteringDO> getMeteringPage(MeteringPageReqVO pageReqVO);

    /**
     * 获得电表,水表,气表用能列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 电表,水表,气表用能列表
     */
    List<MeteringDO> getMeteringList(MeteringExportReqVO exportReqVO);


    /**
    * 获得所有电表,水表,气表用能列表
    *
    * @return 电表,水表,气表用能列表
    */
    List<MeteringDO> getAllMeteringList();
    /**
     * 能源统计
     *
     * @param deviceCode 设备编号
     * @return
     */
    List<MeteringStatisticsRespVO> meteringStatistics(String deviceCode);
    /**
     * 能耗分析
     *
     * @param dateType 日期类型
     * @return
     */
    List<MeteringDeviceRespVO> meteringConsumptionAnalysis(String dateType, String deviceCode);
    /**
     * 实时抄表
     *
     * @param reqVO 请求参数
     * @return
     */
    PageResult<DeviceLevelRespVO> meteringDeviceReport(DeviceLevelPageReqVO reqVO);

    /**
     * 实时抄表 （从redis获取数据）
     *
     * @param reqVO 请求参数
     * @return
     */
    PageResult<DeviceLevelRespVO> meteringDeviceReportFromRedis(DeviceLevelPageReqVO reqVO);


    /**
     * 区域(电,水,气)对比-饼图,排名
     *
     * @param reqVO 请求参数
     * @return
     */
    List<MeteringTypeOrderlyRespVO> meteringTypeComparisonOrderly( MeteringComparisonReqVO reqVO);
    /**
     * 区域(电,水,气)对比-能耗趋势
     *
     * @param reqVO 请求参数
     * @return
     */
    List<MeteringTypeOrderlyRespVO> meteringTypeComparisonTrend( MeteringComparisonReqVO reqVO);
    /**
     * 历史抄表
     *
     * @param reqVO 请求参数
     * @return
     */
    List<DeviceLevelRespVO> meteringDeviceReportHistory(DeviceReportHistoryReqVO reqVO);

    /**
     * 历史抄表
     * 与上面历史抄表接口meteringDeviceReportHistory()的区别是用量统计的不同
     * @param reqVO 请求参数
     * @return
     */
    List<DeviceLevelRespVO> meteringDeviceUsageReportHistory(DeviceReportHistoryReqVO reqVO);

    /**
     * 区域用能
     *
     * @param reqVO 请求参数
     * @return
     */
    MeteringDeviceRegionRespVO meteringDeviceRegion( MeteringDeviceRegionReqVO reqVO);
    /**
     * 能源流向分析
     *
     * @param reqVO 请求参数
     * @return
     */
    MeteringEnergyRespVO meteringEnergyFlow(MeteringEnergyFlowReqVO reqVO);
    /**
     * 碳排放分解
     *
     * @param reqVO 请求参数
     * @return
     */
    MeteringEnergyRespVO meteringCarbonDecomposition(MeteringEnergyFlowReqVO reqVO);
    /**
     * 设备(电,水,气)对比-饼图,排名
     *
     * @param reqVO 请求参数
     * @return
     */
    List<MeteringTypeOrderlyRespVO> meteringTypeDeviceOrderly( MeteringComparisonReqVO reqVO);
    /**
     * 设备(电,水,气)对比-能耗趋势
     *
     * @param reqVO 请求参数
     * @return
     */
    List<MeteringTypeOrderlyRespVO> meteringTypeDeviceTrend( MeteringComparisonReqVO reqVO);
    /**
     * 重点区域用能
     *
     * @param reqVO 请求参数
     * @return
     */
    MeteringDeviceRegionRespVO meteringDeviceKeynote( MeteringDeviceReqVO reqVO);
    /**
     * 重点工艺用能
     *
     * @param reqVO 请求参数
     * @return
     */
    MeteringDeviceRegionRespVO meteringDeviceTechnology(@RequestBody MeteringDeviceReqVO reqVO);
    /**
     * 实时抄表-导出
     *
     * @param reqVO 请求参数
     * @return
     */
    void meteringDeviceExport( DeviceLevelPageReqVO reqVO, HttpServletResponse response);
    /**
     * 历史抄表-导出
     *
     * @param reqVO 请求参数
     * @return
     */
    void meteringHistoryExportExcel( DeviceReportHistoryReqVO reqVO, HttpServletResponse response);
    /**
     * 历史抄表-导出
     * 与上面历史抄表-导出功能接口meteringHistoryExportExcel()的区别是用量统计的不同
     * @param reqVO 请求参数
     * @return
     */
    void meteringHistoryUsageExportExcel(DeviceReportHistoryReqVO reqVO, HttpServletResponse response);
    /**
     * 历史抄表数据导入
     * @param file Excel文件
     */
    void meteringHistoryImport(MultipartFile file) throws Exception;
    /**
     * 区域抄表-导出
     *
     * @param reqVO 请求参数
     * @return
     */
    void meteringDeviceRegionExportExcel( MeteringDeviceRegionReqVO reqVO, HttpServletResponse response);
    /**
     * 重点设备抄表-导出
     *
     * @param reqVO 请求参数
     * @return
     */
    void meteringDeviceKeynoteExportExcel( MeteringDeviceReqVO reqVO, HttpServletResponse response);
    /**
     * 重点工艺抄表-导出
     *
     * @param reqVO 请求参数
     * @return
     */
    void meteringDeviceTechnologyExportExcel( MeteringDeviceReqVO reqVO, HttpServletResponse response);

    /**
     * 检验表的数据
     * @param entity
     */
    void checkWaterMeteringData(MeteringDO entity);
    
    /**
     * 获取水电气表的历史记录
     * @param historyReqVO 水电气表历史读数 VO
     * @return 历史记录
     */
    PageResult<MeteringHistoryRespVO> getEnergyMeteringHistoryPage(@Valid MeteringHistoryReqVO historyReqVO);

    /**
     * 下载历史抄表导入模板
     *
     * @param response 响应
     * @throws IOException 写入文件异常
     */
    void downloadTemplate(HttpServletResponse response) throws IOException;

    /**
     * 实时能耗数据（BIM）
     *
     * @param reqVO 请求参数
     * @return
     */
    PageResult<DeviceLevelRespVO> mixEnergyList(DeviceLevelPageReqVO reqVO);
}
