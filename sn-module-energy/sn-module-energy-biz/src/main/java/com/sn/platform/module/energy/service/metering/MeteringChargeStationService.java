package com.sn.platform.module.energy.service.metering;

import com.sn.platform.framework.common.util.page.EnergyPageResult;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import com.sn.platform.framework.es.doc.PropertyDocument;
import com.sn.platform.module.assets.api.device.dto.ProductSimpleInfoDTO;
import com.sn.platform.module.energy.api.metering.dto.MeteringEnergyOverviewDataRespDTO;
import com.sn.platform.module.energy.controller.admin.metering.vo.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 充电桩系统 Service 接口
 *
 * @author 广西文船
 */
public interface MeteringChargeStationService {

    /**
    * 根据时间与产品分类code统计时间段内汇总总数
    * @param productList 产品code
    * @param beginThisMonth 开始时间
    * @param endThisMonth 结束时间
    * @return {@link List< MeteringOverviewYearRespVO>}
    * @author ZHH
    */
    List<ElectricMeterDocument> meteringOverviewByType(List<ProductSimpleInfoDTO> productList, LocalDateTime beginThisMonth, LocalDateTime endThisMonth);


    /**
    * 获取所有碳排与减排等
    * @param begin
	* @param end
    * @return {@link List< MeteringEnergyOverviewDataRespDTO>}
    * @author ZHH
    */
    List<MeteringEnergyOverviewDataRespDTO> getAllCarbonEmissions(LocalDateTime begin, LocalDateTime end);


    /**
     * 基础信息
     * @return {@link MeteringChargeBaseInformationVO}
     * @author ZHH
     */
    MeteringChargeBaseInformationVO basicInformation();

    /**
     * 充电量统计
     * @return {@link MeteringElectStaticVO}
     * @author ZHH
     */
    MeteringElectStaticVO electStatic();

    /**
     * 充电桩状态
     * @return {@link MeteringChargeStatusVO}
     * @author ZHH
     */
    MeteringChargeStatusVO charge(String productCode);

    /**
     * 气象信息
     * @return {@link MeteringWeatherStatusVO}
     * @author ZHH
     */
    MeteringWeatherStatusVO weatherInform();

    /**
    * 充电趋势
    * @param dateType year/month
    * @return {@link MeteringCommonProportionDataRespVO}
    * @author ZHH
    */
    MeteringCommonProportionDataRespVO chargeTrend(String dateType);

    /**
     * 充电时长
     * @param dateType year/month
     * @return {@link MeteringCommonProportionDataRespVO}
     * @author ZHH
     */
    MeteringCommonProportionDataRespVO chargeElectHour(String dateType);

    /**
     * 发电收益
     * @param dateType year/month
     * @return {@link MeteringCommonProportionDataRespVO}
     * @author ZHH
     */
    MeteringCommonProportionDataRespVO powerChargeRevenue(String dateType);

    /**
    * 查询时间段内物模型历史
    * @param deviceId 设备id
    * @param productList 产品模版codeList
	* @param beginThisMonth
	* @param endThisMonth
	* @param attr 物模型属性code
    * @return {@link List< PropertyDocument>}
    * @author ZHH
    */
    List<PropertyDocument> meteringUseSaleOverviewByType(String deviceId, List<ProductSimpleInfoDTO> productList, LocalDateTime beginThisMonth, LocalDateTime endThisMonth, String attr);

    /**
    * 发电统计列表
    * @param pageVO 参数请求vo
    * @return {@link MeteringChargeStaticVO}
    * @author ZHH
    */
    EnergyPageResult<MeteringChargeStaticVO> chargeStatistics(MeteringChargePageReqVO pageVO);


    /**
     * 发电效益列表
     * @param pageVO 参数请求vo
     * @return {@link MeteringPowerStaticVO}
     * @author ZHH
     */
    EnergyPageResult<MeteringChargeBenefitStaticVO> electBenefitStatic(MeteringChargePageReqVO pageVO);

    List<MeteringChargeBenefitStaticVO> electBenefitStaticExport(MeteringChargePageReqVO pageVO);

    List<MeteringChargeStaticVO> chargeStatisticsExport(MeteringChargePageReqVO exportReqVO);

    List<MeteringChargeMonitoringRespVO> equipmentMonitoring(MeteringEquipmentMonitoringVO equipmentMonitoringVO);

    /**
     * 近30天充电TOP5
     *
     * @param productCode 产品模版编码
     * @return {@link List<MeteringChargeTopVO>}
     * @author ZHH
     */
    List<MeteringChargeTopVO> chargePastTop5(String productCode);

    MeteringChargeStaticVO chargeStatisticsOverview(MeteringChargePageReqVO pageVO);

    MeteringChargeBenefitStaticVO electBenefitStaticOverview(MeteringChargePageReqVO pageVO);

    List<MeteringChargeFeeTopVO> electBenefitStaticTop(MeteringChargePageReqVO pageVO);
}
