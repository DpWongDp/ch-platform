package com.sn.platform.module.energy.service.metering;

import com.sn.platform.framework.common.util.page.EnergyPageResult;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.doc.PropertyDocument;
import com.sn.platform.module.assets.api.device.dto.ProductSimpleInfoDTO;
import com.sn.platform.module.energy.api.metering.dto.MeteringEnergyOverviewDataRespDTO;
import com.sn.platform.module.energy.controller.admin.carbonletout.vo.CarbonReduceTendencyCountVO;
import com.sn.platform.module.energy.controller.admin.carbonletout.vo.CountDeviceTypeVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 光伏系统 Service 接口
 *
 * @author 广西文船
 */
public interface MeteringPhotovoltaicService {

    /**
    * 根据时间与产品分类code统计时间段内汇总总数
    * @param productList 产品code
    * @param beginThisMonth 开始时间
    * @param endThisMonth 结束时间
    * @return {@link List< MeteringOverviewYearRespVO>}
    * @author ZHH
    */
    List<ElectricMeterDocument> meteringOverviewByType(List<ProductSimpleInfoDTO> productList, LocalDateTime beginThisMonth, LocalDateTime endThisMonth, String deviceId);


    /**
    * 获取所有碳排与减排等
    * @return {@link List< MeteringEnergyOverviewDataRespDTO>}
    * @author ZHH
    */
    List<MeteringEnergyOverviewDataRespDTO> getAllCarbonEmissions(LocalDateTime begin, LocalDateTime end);


    /**
     * 基础信息
     * @return {@link MeteringBaseInformationVO}
     * @author ZHH
     */
    MeteringBaseInformationVO basicInformation();

    /**
     * 发电量统计
     * @return {@link MeteringElectStaticVO}
     * @author ZHH
     */
    MeteringElectStaticVO electStatic();

    /**
     * 逆变器状态
     * @return {@link MeteringInverterStatusVO}
     * @author ZHH
     */
    MeteringInverterStatusVO inverterStatus(String productCode);

    /**
     * 气象信息
     * @return {@link MeteringWeatherStatusVO}
     * @author ZHH
     */
    MeteringWeatherStatusVO weatherInform();

    /**
    * 发电趋势
    * @param dateType year/month
    * @return {@link MeteringCommonProportionDataRespVO}
    * @author ZHH
    */
    MeteringCommonProportionDataRespVO electGenerateTrend(String dateType);

    /**
     * 等效发电时长
     * @param dateType year/month
     * @return {@link MeteringCommonProportionDataRespVO}
     * @author ZHH
     */
    MeteringCommonProportionDataRespVO equivalentElectHour(String dateType);

    /**
     * 发电收益
     * @param dateType year/month
     * @return {@link MeteringCommonProportionDataRespVO}
     * @author ZHH
     */
    MeteringCommonProportionDataRespVO powerGenerationRevenue(String dateType);

    /**
    * 查询时间段内物模型历史
     * 是否是本年、本月
    * @param deviceId 设备id
    * @param productList 产品模版codeList
	* @param beginThisMonth
	* @param endThisMonth
	* @param attr 物模型属性code
    * @return {@link List< PropertyDocument>}
    * @author ZHH
    */
    List<PropertyDocument> meteringUseSaleOverviewByType(boolean thisDate, String dateType, String deviceId, List<ProductSimpleInfoDTO> productList, LocalDateTime beginThisMonth, LocalDateTime endThisMonth, String attr);

    List<PropertyDocument> meteringUseSaleOverviewValueByType(String deviceId, List<ProductSimpleInfoDTO> productList, LocalDateTime beginThisMonth, LocalDateTime endThisMonth, String attr);

    /**
    * 发电统计列表
    * @param pageVO 参数请求vo
    * @return {@link MeteringPowerStaticVO}
    * @author ZHH
    */
    EnergyPageResult<MeteringPowerStaticVO> generationStatistics(MeteringEnergyPageReqVO pageVO);


    /**
     * 发电效益列表
     * @param pageVO 参数请求vo
     * @return {@link MeteringPowerStaticVO}
     * @author ZHH
     */
    EnergyPageResult<MeteringPowerBenefitStaticVO> electBenefitStatic(MeteringEnergyPageReqVO pageVO);

    List<MeteringPowerBenefitStaticVO> electBenefitStaticExport(MeteringEnergyPageReqVO pageVO);

    List<MeteringPowerStaticVO> generationStatisticsExport(MeteringEnergyPageReqVO exportReqVO);

    List<MeteringEquipmentMonitoringRespVO> equipmentMonitoring(MeteringEquipmentMonitoringVO equipmentMonitoringVO);

    MeteringPowerStaticVO generationStatisticsOverview(MeteringEnergyPageReqVO pageVO);

    MeteringPowerBenefitStaticVO electBenefitStaticOverview(MeteringEnergyPageReqVO pageVO);

    MeteringOverviewBaseInformationVO basicInformationOverview();

    MeteringCommonProportionDataRespVO electStaticOverview(String dateType);

    MeteringCommonProportionDataRespVO inverterStatusOverview(String dateType);

    MeteringOverviewChargeInformationVO chargeInform();

    /**
     * 报表-电、水、气本月用量统计
     * @param gasType 气类型
     * @return 结果
     */
    EnergyMonthElectWaterGasVO countEnergyToMonth(Integer gasType);

    /**
     * 报表-能耗分析
     * @param energyType 能源类型
     * @return 结果
     */
    EnergyExpendAnalyzeVO countExpendAnalyze(Integer energyType);

    /**
     * 报表-能耗趋势
     * @param reqVO 入参
     * @return 结果
     */
    CarbonReduceTendencyCountVO countExpendTendency(ExpendTendencyReqVO reqVO);

    /**
     * 报表-区域能耗排行
     * @param reqVO 入参
     * @return 结果
     */
    List<CountDeviceTypeVO> countExpendSpace(ExpendTendencyReqVO reqVO);

    /**
     * 报表-能效分析
     * @return 结果
     */
    EnergyExpendAnalyzeVO countExpendEfficiency();

    /**
     * 报表-能源费用分布
     * @param dateType 时间类型
     * @return 结果
     */
    List<CountDeviceTypeVO> countEnergyCost(String dateType);
}
