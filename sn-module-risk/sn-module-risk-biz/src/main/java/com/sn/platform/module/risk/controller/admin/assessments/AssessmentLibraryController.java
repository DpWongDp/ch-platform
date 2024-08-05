package com.sn.platform.module.risk.controller.admin.assessments;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.exception.ServiceException;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.risk.controller.admin.assessments.vo.*;
import com.sn.platform.module.risk.enums.RCountDateTypeEnum;
import com.sn.platform.module.risk.service.assessments.AssessmentsLibraryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;


/**
 * <h1>风险研判库</h1>
 * @author laona
 * @since 2023/12/18
 */
@Tag(name = "风险研判-风险研判库/报告")
@RestController
@RequestMapping("/risk/assessment/library")
@Validated
@RequiredArgsConstructor
public class AssessmentLibraryController {
    
    private final AssessmentsLibraryService libraryService;

     // 隐患排查治理-隐患数
     @GetMapping("/vulnerability-record/level/{type}/cnt")
     @Operation(summary = "隐患排查治理-隐患数")
     @Parameter(name = "type", description = "统计类型", example = "month", required = true)
     @Parameter(name = "datetime", description = "统计时间(13位时间戳)", example = "1702288733000", required = true)
     public CommonResult<VulnerabilityRecordCountRespVO> getRiskVulnerabilityCountStatistic(
             @PathVariable("type") String type,@RequestParam("datetime") Long datetime) {
         RCountDateTypeEnum dateType = validateAndGetMonth(type);
         return success(libraryService.getRiskVulnerabilityCountStatistic(dateType, LocalDateTimeUtil.of(datetime)));
     }

    // 隐患排查治理-隐患状态统计
    @GetMapping("/vulnerability-record/state/{type}/cnt")
    @Operation(summary = "隐患排查治理-隐患状态统计")
    @Parameter(name = "type", description = "统计类型", example = "month", required = true)
    @Parameter(name = "datetime", description = "统计时间(13位时间戳)", example = "1702288733000", required = true)
    public CommonResult<List<CommonDimensionVO>> getRiskVulnerabilityStateStatistic(
            @PathVariable("type") String type, @RequestParam("datetime") Long datetime) {
        RCountDateTypeEnum dateType = validateAndGetMonth(type);
        return success(libraryService.getRiskVulnerabilityStateStatistic(dateType, LocalDateTimeUtil.of(datetime)));
    }

    // 隐患排查治理-隐患类型
    @GetMapping("/vulnerability-record/type/{type}/cnt")
    @Operation(summary = "隐患排查治理-隐患类型")
    @Parameter(name = "type", description = "统计类型", example = "month", required = true)
    @Parameter(name = "datetime", description = "统计时间(13位时间戳)", example = "1702288733000", required = true)
    public CommonResult<VulnerabilityRecordCountRespVO> getRiskVulnerabilityTypeStatistic(
            @PathVariable("type") String type, @RequestParam("datetime") Long datetime) {
        RCountDateTypeEnum dateType = validateAndGetMonth(type);
        return success(libraryService.getRiskVulnerabilityTypeStatistic(dateType, LocalDateTimeUtil.of(datetime)));
    }

    // 隐患排查治理-本月隐患趋势
    @GetMapping("/vulnerability-record/trend/{type}/cnt")
    @Operation(summary = "本月隐患趋势")
    @Parameter(name = "type", description = "统计类型", example = "month", required = true)
    @Parameter(name = "datetime", description = "统计时间(13位时间戳)", example = "1702288733000", required = true)
    public CommonResult<VulnerabilityRecordTrendRespVO> getRiskVulnerabilityTrendStatistic(
            @PathVariable("type") String type, @RequestParam("datetime") Long datetime) {
        RCountDateTypeEnum dateType = validateAndGetMonth(type);
        return success(libraryService.getRiskVulnerabilityTrendStatistic(dateType, LocalDateTimeUtil.of(datetime)));
    }

    // 隐患排查治理-隐患发生频率
    @GetMapping("/vulnerability-record/frequent/{type}/cnt")
    @Operation(summary = "隐患发生频率")
    @Parameter(name = "type", description = "统计类型", example = "month", required = true)
    @Parameter(name = "datetime", description = "统计时间(13位时间戳)", example = "1702288733000", required = true)
    public CommonResult<VulnerabilityRecordFrequentRespVO> getRiskVulnerabilityFrequentStatistic(
            @PathVariable("type") String type, @RequestParam("datetime") Long datetime) {
        RCountDateTypeEnum dateType = validateAndGetMonth(type);
        return success(libraryService.getRiskVulnerabilityFrequentStatistic(dateType, LocalDateTimeUtil.of(datetime)));
    }

    // 隐患排查治理-隐患责任部门TOP10
    @GetMapping("/vulnerability-record/dept/{type}/top/10")
    @Operation(summary = "隐患责任部门TOP10")
    @Parameter(name = "type", description = "统计类型", example = "month", required = true)
    @Parameter(name = "datetime", description = "统计时间(13位时间戳)", example = "1702288733000", required = true)
    public CommonResult<List<VulnerabilityRecordTopRespVO>> getRiskVulnerabilityTopStatistic(
            @PathVariable("type") String type, @RequestParam("datetime") Long datetime) {
        RCountDateTypeEnum dateType = validateAndGetMonth(type);
        return success(libraryService.getRiskVulnerabilityTopStatistic(dateType, LocalDateTimeUtil.of(datetime)));
    }

    // 隐患排查治理-部门整改效率TOP10
    @GetMapping("/vulnerability-record/finish/{type}/top/10")
    @Operation(summary = "部门整改效率TOP10")
    @Parameter(name = "type", description = "统计类型", example = "month", required = true)
    @Parameter(name = "datetime", description = "统计时间(13位时间戳)", example = "1702288733000", required = true)
    public CommonResult<List<VulnerabilityRecordReformTopRespVO>> getRiskVulnerabilityReformTopStatistic(
            @PathVariable("type") String type, @RequestParam("datetime") Long datetime) {
        RCountDateTypeEnum dateType = validateAndGetMonth(type);
        return success(libraryService.getRiskVulnerabilityReformTopStatistic(dateType, LocalDateTimeUtil.of(datetime)));
    }

    // 风险辨识评估-本年度辨识范围及对象
    @GetMapping("/risk-info/count")
    @Operation(summary = "风险辨识评估-本年度辨识范围及对象")
    public CommonResult<RiskInfoCountRespVO> getRiskInfoCount(){
        return success(libraryService.getRiskInfoCountStatistic());
    }

    // 风险辨识评估-安全风险因素
    @GetMapping("/risk-factor/count")
    @Operation(summary = "风险辨识评估-安全风险因素")
    public CommonResult<List<RiskFactorCountVO>> getRiskFactorCount(){
        return success(libraryService.getRiskFactorCountStatistic());
    }

    // 风险辨识评估-风险等级分布
    @GetMapping("/risk-level/count")
    @Operation(summary = "风险辨识评估-风险等级分布")
    public CommonResult<RiskInfoLevelRespVO> getRiskLevelCount(){
        return success(libraryService.getRiskLevelCountStatistic());
    }

    // 风险辨识评估-可能导致事故或危害类型TOP10
    @GetMapping("/risk/accident-type/count")
    @Operation(summary = "风险辨识评估-可能导致事故或危害类型TOP10")
    public CommonResult<List<RiskAccidentCountVO>> getRiskAccidentTypeCount(){
         return success(libraryService.getRiskAccidentTypeCountStatistic());
    }

    // 风险辨识评估-作业场所风险数TOP10
    @GetMapping("/risk-station/count")
    @Operation(summary = "风险辨识评估-作业场所风险数TOP10")
    public CommonResult<List<RiskOperationCountVO>> getRiskOperationStationCount(){
        return success(libraryService.getRiskOperationStationCountStatistic());
    }
    
    /**
     * 校验并获取日期统计类型
     * @param dateType {@link RCountDateTypeEnum} 日期统计类型
     * @return 日期统计类型
     * @throws ServiceException 业务异常
     */
    private RCountDateTypeEnum validateAndGetMonth(String dateType) {
        if (StrUtil.isBlank(dateType)) {
            throw ServiceExceptionUtil.exception("日期类型:{date}不能为空");
        }
        RCountDateTypeEnum type = RCountDateTypeEnum.of(dateType);
        if (RCountDateTypeEnum.MONTH.equals(type)) {
            return type;
        }
        throw ServiceExceptionUtil.exception("只支持日期类型:month");
    }

}
