package com.sn.platform.module.energy.service.analysisprocess;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.enums.CountTypeEnum;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.DateStrUtil;
import com.sn.platform.module.energy.controller.admin.analysisprocess.vo.*;
import com.sn.platform.module.energy.controller.admin.standard.vo.StandardExportReqVO;
import com.sn.platform.module.energy.convert.analysisprocess.AnalysisProcessConvert;
import com.sn.platform.module.energy.dal.dataobject.analysisprocess.AnalysisProcessDO;
import com.sn.platform.module.energy.dal.dataobject.standard.StandardDO;
import com.sn.platform.module.energy.dal.mysql.analysisprocess.AnalysisProcessMapper;
import com.sn.platform.module.energy.enums.DictTypeConstants;
import com.sn.platform.module.energy.enums.EnergyTypeConstants;
import com.sn.platform.module.energy.enums.QuantityTypeConstants;
import com.sn.platform.module.energy.service.standard.StandardService;
import com.sn.platform.module.security.enums.security.DateTypeEnum;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataReqDTO;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.ANALYSIS_PROCESS_NOT_EXISTS;

/**
 * 产品、工艺能耗统计 Service 实现类
 *
 * @author ZHH
 */
@Service
@Validated
public class AnalysisProcessServiceImpl implements AnalysisProcessService {

    @Resource
    private AnalysisProcessMapper analysisProcessMapper;

    @Resource
    private StandardService standardService;

    @Resource
    private DictDataApi dictDataApi;

    @Override
    public Long createAnalysisProcess(AnalysisProcessCreateReqVO createReqVO) {
        // 插入
        AnalysisProcessDO analysisProcess = AnalysisProcessConvert.INSTANCE.convert(createReqVO);
        analysisProcessMapper.insert(analysisProcess);
        // 返回
        return analysisProcess.getId();
    }

    @Override
    public void updateAnalysisProcess(AnalysisProcessUpdateReqVO updateReqVO) {
        // 校验存在
        validateAnalysisProcessExists(updateReqVO.getId());
        // 更新
        AnalysisProcessDO updateObj = AnalysisProcessConvert.INSTANCE.convert(updateReqVO);
        analysisProcessMapper.updateById(updateObj);
    }

    @Override
    public void deleteAnalysisProcess(Long id) {
        // 校验存在
        validateAnalysisProcessExists(id);
        // 删除
        analysisProcessMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private AnalysisProcessDO validateAnalysisProcessExists(Long id) {
        AnalysisProcessDO result = analysisProcessMapper.selectById(id);
        if (result == null) {
            throw exception(ANALYSIS_PROCESS_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchAnalysisProcess(Set<Long> ids) {
        // 校验存在
        validateAnalysisProcessExists(ids);
        // 删除
        analysisProcessMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<AnalysisProcessDO> validateAnalysisProcessExists(Set<Long> ids) {
        List<AnalysisProcessDO> resultList = analysisProcessMapper
            .selectList(AnalysisProcessDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(AnalysisProcessDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            ANALYSIS_PROCESS_NOT_EXISTS.getCode(),
            ANALYSIS_PROCESS_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public AnalysisProcessDO getAnalysisProcess(Long id) {
        return analysisProcessMapper.selectById(id);
    }

    @Override
    public List<AnalysisProcessDO> getAnalysisProcessList(Collection<Long> ids) {
        return analysisProcessMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<AnalysisProcessGroupPageVO> getAnalysisProcessPage(AnalysisProcessPageReqVO pageReqVO) throws ParseException {
        pageReqVO.setMeasureTime(changeTime(pageReqVO.getStartTime(), pageReqVO.getEndTime()));
        IPage<AnalysisProcessGroupPageVO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
        analysisProcessMapper.selectPageSql(page, pageReqVO);
        return new PageResult<>(page.getRecords(), page.getTotal());
    }

    @Override
    public List<AnalysisProcessGroupPageVO> getAnalysisProcessList(AnalysisProcessExportReqVO exportReqVO) throws ParseException {
        exportReqVO.setMeasureTime(changeTime(exportReqVO.getStartTime(), exportReqVO.getEndTime()));
        return analysisProcessMapper.selectListSql(exportReqVO);
    }

    @Override
    public List<AnalysisProcessGroupPageVO> getAllAnalysisProcessList() {
        return analysisProcessMapper.selectListSql(new AnalysisProcessExportReqVO());
    }

    @Override
    public  List<AnalysisProductEnergyStatisticsRespVO> productEnergyStatistics(AnalysisProductEnergyStatisticsReqVO productStatisticsReqVO) throws ParseException {
        productStatisticsReqVO.setMeasureTime(changeTime(productStatisticsReqVO.getStartTime(), productStatisticsReqVO.getEndTime()));
        LocalDateTime endTime = productStatisticsReqVO.getMeasureTime()[1];
        LocalDateTime startTime = productStatisticsReqVO.getMeasureTime()[0];
        List<Map<String, Object>> countTimeList = new ArrayList<>();
        if (DateTypeEnum.MONTH.getTrendType().equals(productStatisticsReqVO.getDataType())) {
            countTimeList = DateStrUtil.generateDimensionByTypeAndDateType(CountTypeEnum.MONTH.getCode(), null, null, startTime, endTime, true);
        }
        if (DateTypeEnum.YEAR.getTrendType().equals(productStatisticsReqVO.getDataType())) {
            countTimeList = DateStrUtil.generateDimensionByTypeAndDateType(CountTypeEnum.YEAR.getCode(), null, null, startTime, endTime, true);
        }
        if (DateTypeEnum.WEEK.getTrendType().equals(productStatisticsReqVO.getDataType())) {
            countTimeList = DateStrUtil.generateDimensionByTypeAndDateType(CountTypeEnum.DAY.getCode(), null, null, startTime, endTime, true);
        }
        List<AnalysisIconXYRespVO> data = analysisProcessMapper.productEnergyStatistics(productStatisticsReqVO);
        return ObtainStatisticalResults(countTimeList, data, true);
    }

    @Override
    public   List<AnalysisProductEnergyStatisticsRespVO> workmanshipEnergyStatistics(AnalysisWorkmanShipEnergyStatisticsReqVO workmanShipEnergyStatisticsReqVO) throws ParseException {
        workmanShipEnergyStatisticsReqVO.setMeasureTime(changeTime(workmanShipEnergyStatisticsReqVO.getStartTime(), workmanShipEnergyStatisticsReqVO.getEndTime()));
        LocalDateTime endTime = workmanShipEnergyStatisticsReqVO.getMeasureTime()[1];
        LocalDateTime startTime = workmanShipEnergyStatisticsReqVO.getMeasureTime()[0];
        List<Map<String, Object>> countTimeList = new ArrayList<>();
        if (DateTypeEnum.MONTH.getTrendType().equals(workmanShipEnergyStatisticsReqVO.getDataType())) {
            countTimeList = DateStrUtil.generateDimensionByTypeAndDateType(CountTypeEnum.MONTH.getCode(), null, null, startTime, endTime, true);
        }
        if (DateTypeEnum.YEAR.getTrendType().equals(workmanShipEnergyStatisticsReqVO.getDataType())) {
            countTimeList = DateStrUtil.generateDimensionByTypeAndDateType(CountTypeEnum.YEAR.getCode(), null, null, startTime, endTime, true);
        }
        if (DateTypeEnum.WEEK.getTrendType().equals(workmanShipEnergyStatisticsReqVO.getDataType())) {
            countTimeList = DateStrUtil.generateDimensionByTypeAndDateType(CountTypeEnum.DAY.getCode(), null, null, startTime, endTime, true);
        }
        List<AnalysisIconXYRespVO> data = analysisProcessMapper.workmanshipEnergyStatistics(workmanShipEnergyStatisticsReqVO);

        return ObtainStatisticalResults(countTimeList, data, false);
    }

    @Override
    public List<AnalysisFxProductEnergyRespVO> fxProductEnergyStatistics(AnalysisProductEnergyStatisticsReqVO productStatisticsReqVO) throws ParseException {
        productStatisticsReqVO.setMeasureTime(changeTime(productStatisticsReqVO.getStartTime(), productStatisticsReqVO.getEndTime()));
        LocalDateTime endTime = productStatisticsReqVO.getMeasureTime()[1];
        LocalDateTime startTime = productStatisticsReqVO.getMeasureTime()[0];
        List<AnalysisIconFxXYRespVO> now = analysisProcessMapper.fxProductEnergyStatistics(productStatisticsReqVO);
        String timeShow = null;
        if (DateTypeEnum.MONTH.getTrendType().equals(productStatisticsReqVO.getDataType())) {
            timeShow = startTime.format(DateTimeFormatter.ofPattern("yyyy-MM"));
            startTime = startTime.plusMonths(1);
            endTime = endTime.plusMonths(1);
        }
        if (DateTypeEnum.YEAR.getTrendType().equals(productStatisticsReqVO.getDataType())) {
            timeShow = startTime.format(DateTimeFormatter.ofPattern("yyyy"));
            startTime = startTime.plusYears(1);
            endTime = endTime.plusYears(1);
        }
        if (DateTypeEnum.WEEK.getTrendType().equals(productStatisticsReqVO.getDataType())) {
            timeShow = endTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))+"~"+startTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            startTime = startTime.plusDays(7);
            endTime = endTime.plusDays(7);
        }
        productStatisticsReqVO.getMeasureTime()[0] = startTime;
        productStatisticsReqVO.getMeasureTime()[1] = endTime;
        List<AnalysisIconFxXYRespVO> pass = analysisProcessMapper.fxProductEnergyStatistics(productStatisticsReqVO);
        return ObtainFxStatisticalResults(now, pass, false, timeShow);
    }

    @Override
    public List<AnalysisFxProductEnergyRespVO> fxWorkmanshipEnergyStatistics(AnalysisWorkmanShipEnergyStatisticsReqVO workmanShipReqVO) throws ParseException {
        workmanShipReqVO.setMeasureTime(changeTime(workmanShipReqVO.getStartTime(), workmanShipReqVO.getEndTime()));
        LocalDateTime endTime = workmanShipReqVO.getMeasureTime()[1];
        LocalDateTime startTime = workmanShipReqVO.getMeasureTime()[0];
        List<AnalysisIconFxXYRespVO> now = analysisProcessMapper.fxWorkmanshipEnergyStatistics(workmanShipReqVO);
        String timeShow = null;
        if (DateTypeEnum.MONTH.getTrendType().equals(workmanShipReqVO.getDataType())) {
            timeShow = startTime.format(DateTimeFormatter.ofPattern("yyyy-MM"));
            startTime = startTime.plusMonths(1);
            endTime = endTime.plusMonths(1);
        }
        if (DateTypeEnum.YEAR.getTrendType().equals(workmanShipReqVO.getDataType())) {
            timeShow = startTime.format(DateTimeFormatter.ofPattern("yyyy"));
            startTime = startTime.plusYears(1);
            endTime = endTime.plusYears(1);
        }
        if (DateTypeEnum.WEEK.getTrendType().equals(workmanShipReqVO.getDataType())) {
            timeShow = endTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))+"~"+startTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            startTime = startTime.plusDays(7);
            endTime = endTime.plusDays(7);
        }
        workmanShipReqVO.getMeasureTime()[0] = startTime;
        workmanShipReqVO.getMeasureTime()[1] = endTime;
        List<AnalysisIconFxXYRespVO> pass = analysisProcessMapper.fxWorkmanshipEnergyStatistics(workmanShipReqVO);
        return ObtainFxGyStatisticalResults(now, pass, true, timeShow);
    }

    private List<AnalysisProductEnergyStatisticsRespVO> ObtainStatisticalResults(List<Map<String, Object>> zero, List<AnalysisIconXYRespVO> notZero, boolean flag) {
        List<AnalysisProductEnergyStatisticsRespVO> respVOS = new ArrayList<>();
        for (EnergyTypeConstants energyTypeConstants : EnergyTypeConstants.values()) {
            AnalysisProductEnergyStatisticsRespVO energyStatisticsRespVO = new AnalysisProductEnergyStatisticsRespVO();
            List<AnalysisIconYRespVO> dataList = new ArrayList<>();
            if (zero.size() > 0) {
                zero.forEach(time -> {
                    AnalysisIconYRespVO data = new AnalysisIconYRespVO();
                    data.setName(String.valueOf(time.get(DateStrUtil.START_TIME_STR)));
                    data.setValue(BigDecimal.ZERO);
                    if (notZero.size() > 0) {
                        notZero.forEach(t -> {
                            if (t.getName().equals(time.get(DateStrUtil.START_TIME_STR))) {
                                if (EnergyTypeConstants.GAS.getKey().equals(energyTypeConstants.getKey())) {
                                    data.setValue(t.getGasValue());
                                }
                                if (EnergyTypeConstants.ELECT.getKey().equals(energyTypeConstants.getKey())) {
                                    data.setValue(t.getElectValue());
                                }
                                if (EnergyTypeConstants.WATER.getKey().equals(energyTypeConstants.getKey())) {
                                    data.setValue(t.getWaterValue());
                                }
                            }
                        });
                    }
                    dataList.add(data);
                });
            }
            energyStatisticsRespVO.setTitle(energyTypeConstants.getTitleTemp1());
            if (flag) {
                energyStatisticsRespVO.setTitle(energyTypeConstants.getTitle());
            }
            energyStatisticsRespVO.setData(dataList);
            respVOS.add(energyStatisticsRespVO);
        }
        return respVOS;
    }

    private List<AnalysisFxProductEnergyRespVO> ObtainFxStatisticalResults(List<AnalysisIconFxXYRespVO> nowNotZero, List<AnalysisIconFxXYRespVO> passNotZero, boolean flag, String timeShow) {
        List<AnalysisFxProductEnergyRespVO> respVOS = new ArrayList<>();
        for (EnergyTypeConstants energyTypeConstants : EnergyTypeConstants.values()) {
            AnalysisFxProductEnergyRespVO analysisFxProductEnergyRespVO = new AnalysisFxProductEnergyRespVO();
            analysisFxProductEnergyRespVO.setTitle(energyTypeConstants.getTitleTemp());
            if (flag) {
                analysisFxProductEnergyRespVO.setTitle(energyTypeConstants.getTitleTemp1());
            }
            List<AnalysisIconFxYRespVO> te = new ArrayList<>();
            for (QuantityTypeConstants quantityTypeConstants : QuantityTypeConstants.values()) {

                AnalysisIconFxYRespVO analysisIconFxYRespVO = new AnalysisIconFxYRespVO();
                analysisIconFxYRespVO.setName(quantityTypeConstants.getValue());
                analysisIconFxYRespVO.setTime(timeShow);
                analysisIconFxYRespVO.setDesc(energyTypeConstants.getTitleTemp());
                if (flag) {
                    analysisIconFxYRespVO.setDesc(energyTypeConstants.getTitleTemp1());
                }
                if (EnergyTypeConstants.GAS.getKey().equals(energyTypeConstants.getKey())) {
                    analysisIconFxYRespVO.setValue(BigDecimal.ZERO);
                }
                if (EnergyTypeConstants.ELECT.getKey().equals(energyTypeConstants.getKey())) {
                    analysisIconFxYRespVO.setValue(BigDecimal.ZERO);
                }
                if (EnergyTypeConstants.WATER.getKey().equals(energyTypeConstants.getKey())) {
                    analysisIconFxYRespVO.setValue(BigDecimal.ZERO);
                }
                analysisIconFxYRespVO.setQuantityType(quantityTypeConstants.getKey());
                analysisIconFxYRespVO.setYoy(BigDecimal.ZERO);
                analysisIconFxYRespVO.setBenchmark(BigDecimal.ZERO);
                analysisIconFxYRespVO.setDistance(BigDecimal.ZERO);
                if (nowNotZero.size() > 0) {
                    List<AnalysisIconFxXYRespVO> collect = nowNotZero.stream().filter(now -> now.getQuantityType().equals(quantityTypeConstants.getKey())).collect(Collectors.toList());
                    if (collect.size() > 0) {
                        StandardExportReqVO reqVO = new StandardExportReqVO();
                        reqVO.setStatus(1);
                        if (EnergyTypeConstants.GAS.getKey().equals(energyTypeConstants.getKey())) {
                            analysisIconFxYRespVO.setValue(collect.get(0).getGasValue());
                            reqVO.setStandardName(EnergyTypeConstants.GAS.getTitleTemp().concat("基准值"));
                        }
                        if (EnergyTypeConstants.ELECT.getKey().equals(energyTypeConstants.getKey())) {
                            analysisIconFxYRespVO.setValue(collect.get(0).getElectValue());
                            reqVO.setStandardName(EnergyTypeConstants.ELECT.getTitleTemp().concat("基准值"));
                        }
                        if (EnergyTypeConstants.WATER.getKey().equals(energyTypeConstants.getKey())) {
                            analysisIconFxYRespVO.setValue(collect.get(0).getWaterValue());
                            reqVO.setStandardName(EnergyTypeConstants.WATER.getTitleTemp().concat("基准值"));
                        }
                        dealFxYData(analysisIconFxYRespVO, reqVO);
                        List<AnalysisIconFxXYRespVO> pass = passNotZero.stream().filter(now -> now.getQuantityType().equals(quantityTypeConstants.getKey())).collect(Collectors.toList());
                        dealYoyData(energyTypeConstants, analysisIconFxYRespVO, pass);
                    }
                }
                te.add(analysisIconFxYRespVO);
            }
            analysisFxProductEnergyRespVO.setData(te);
            respVOS.add(analysisFxProductEnergyRespVO);
        }
        return respVOS;
    }

    private void dealYoyData(EnergyTypeConstants energyTypeConstants, AnalysisIconFxYRespVO analysisIconFxYRespVO, List<AnalysisIconFxXYRespVO> pass) {
        if (pass.size() > 0) {
            if (EnergyTypeConstants.GAS.getKey().equals(energyTypeConstants.getKey())) {
                analysisIconFxYRespVO.setYoy(rate(analysisIconFxYRespVO.getValue(), pass.get(0).getWaterValue()));
            }
            if (EnergyTypeConstants.ELECT.getKey().equals(energyTypeConstants.getKey())) {
                analysisIconFxYRespVO.setYoy(rate(analysisIconFxYRespVO.getValue(), pass.get(0).getWaterValue()));
            }
            if (EnergyTypeConstants.WATER.getKey().equals(energyTypeConstants.getKey())) {
                analysisIconFxYRespVO.setYoy(rate(analysisIconFxYRespVO.getValue(), pass.get(0).getWaterValue()));
            }
        }
    }

    private void dealFxYData(AnalysisIconFxYRespVO analysisIconFxYRespVO, StandardExportReqVO reqVO) {
        List<StandardDO> list = standardService.getStandardList(reqVO);
        if (list.size() > 0) {
            analysisIconFxYRespVO.setBenchmark(BigDecimal.valueOf(list.get(0).getStandardValue()));
            analysisIconFxYRespVO.setDistance(BigDecimal.valueOf(list.get(0).getStandardValue()).subtract(analysisIconFxYRespVO.getValue()).abs());
        }
    }

    private List<AnalysisFxProductEnergyRespVO> ObtainFxGyStatisticalResults(List<AnalysisIconFxXYRespVO> nowNotZero, List<AnalysisIconFxXYRespVO> passNotZero, boolean flag, String timeShow) {
        List<AnalysisFxProductEnergyRespVO> respVOS = new ArrayList<>();
        for (EnergyTypeConstants energyTypeConstants : EnergyTypeConstants.values()) {
            AnalysisFxProductEnergyRespVO analysisFxProductEnergyRespVO = new AnalysisFxProductEnergyRespVO();
            analysisFxProductEnergyRespVO.setTitle(energyTypeConstants.getTitleTemp());
            if (flag) {
                analysisFxProductEnergyRespVO.setTitle(energyTypeConstants.getTitleTemp1());
            }
            List<AnalysisIconFxYRespVO> te = new ArrayList<>();
            DictDataReqDTO dictDataReqDTO=new DictDataReqDTO();
            dictDataReqDTO.setDictType(DictTypeConstants.PROCESS_TYPE);
            CommonResult<List<DictDataRespDTO>> result = dictDataApi.getDictList(dictDataReqDTO);
            List<DictDataRespDTO> checkedData = result.getCheckedData();
            for (DictDataRespDTO processTypeConstants : checkedData) {

                AnalysisIconFxYRespVO analysisIconFxYRespVO = new AnalysisIconFxYRespVO();
                analysisIconFxYRespVO.setName(processTypeConstants.getLabel());
                analysisIconFxYRespVO.setTime(timeShow);
                analysisIconFxYRespVO.setDesc(energyTypeConstants.getTitleTemp());
                if (flag) {
                    analysisIconFxYRespVO.setDesc(energyTypeConstants.getTitleTemp1());
                }
                if (EnergyTypeConstants.GAS.getKey().equals(energyTypeConstants.getKey())) {
                    analysisIconFxYRespVO.setValue(BigDecimal.ZERO);
                }
                if (EnergyTypeConstants.ELECT.getKey().equals(energyTypeConstants.getKey())) {
                    analysisIconFxYRespVO.setValue(BigDecimal.ZERO);
                }
                if (EnergyTypeConstants.WATER.getKey().equals(energyTypeConstants.getKey())) {
                    analysisIconFxYRespVO.setValue(BigDecimal.ZERO);
                }
                analysisIconFxYRespVO.setProcessType(Integer.valueOf(processTypeConstants.getValue()));
                analysisIconFxYRespVO.setYoy(BigDecimal.ZERO);
                analysisIconFxYRespVO.setBenchmark(BigDecimal.ZERO);
                analysisIconFxYRespVO.setDistance(BigDecimal.ZERO);
                if (nowNotZero.size() > 0) {
                    List<AnalysisIconFxXYRespVO> collect = nowNotZero.stream().filter(now -> now.getProcessType().equals(Integer.valueOf(processTypeConstants.getValue()))).collect(Collectors.toList());
                    if (collect.size() > 0) {
                        StandardExportReqVO reqVO = new StandardExportReqVO();
                        reqVO.setStatus(1);
                        if (EnergyTypeConstants.GAS.getKey().equals(energyTypeConstants.getKey())) {
                            analysisIconFxYRespVO.setValue(collect.get(0).getGasValue());
                            reqVO.setStandardName(EnergyTypeConstants.GAS.getTitleTemp1().concat("基准值"));
                        }
                        if (EnergyTypeConstants.ELECT.getKey().equals(energyTypeConstants.getKey())) {
                            analysisIconFxYRespVO.setValue(collect.get(0).getElectValue());
                            reqVO.setStandardName(EnergyTypeConstants.ELECT.getTitleTemp1().concat("基准值"));
                        }
                        if (EnergyTypeConstants.WATER.getKey().equals(energyTypeConstants.getKey())) {
                            analysisIconFxYRespVO.setValue(collect.get(0).getWaterValue());
                            reqVO.setStandardName(EnergyTypeConstants.WATER.getTitleTemp1().concat("基准值"));
                        }
                        dealFxYData(analysisIconFxYRespVO, reqVO);
                        List<AnalysisIconFxXYRespVO> pass = passNotZero.stream().filter(now -> now.getProcessType().equals(Integer.valueOf(processTypeConstants.getValue()))).collect(Collectors.toList());
                        dealYoyData(energyTypeConstants, analysisIconFxYRespVO, pass);
                    }
                }
                te.add(analysisIconFxYRespVO);
            }
            analysisFxProductEnergyRespVO.setData(te);
            respVOS.add(analysisFxProductEnergyRespVO);
        }
        return respVOS;
    }

    /**
     * <h2>环比/同比计算逻辑</h2>
     * <p/>
     * 同比是以上年同期为基期相比较，即本期某一时间段与上年某一时间段相比， 可以理解为今年第 n 月与去年第 n 月的比较。
     * 计算公式：同比增长率＝（本期数－同期数）／同期数×100%
     * <p/>
     * 环比是与上一个相邻统计周期相比较，表明统计指标逐期的发展变化 , 可以理解为第 n 月与第 n-1 月的比较。
     * 计算公式：环比增长率 =（本期数－上期数）／上期数 ×100%
     * <p/>
     * 返回两位小数的百分比数值，例如 0.01 == 0.01%
     * @return 非法则为0，否则返回百分比数值部分
     */
    private BigDecimal rate(BigDecimal current, BigDecimal previous) {
        if (BigDecimal.ZERO.equals(previous)) {
            if(current.compareTo(BigDecimal.ZERO) > 0){
                return BigDecimal.valueOf(100);
            }
            return BigDecimal.ZERO;
        }
        try {
            current = Optional.ofNullable(current).orElse(BigDecimal.ZERO);
            return current.subtract(previous)
                    .multiply(BigDecimal.valueOf(100))
                    .divide(previous, 2, RoundingMode.HALF_UP);
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }
    public LocalDateTime[] changeTime(String start, String end) throws ParseException {
        LocalDateTime startParse = LocalDateTime.parse(start, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        LocalDateTime endParse = LocalDateTime.parse(end, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        LocalDateTime[] time = new LocalDateTime[2];
        time[0] = startParse;
        time[1] = endParse;
        return time;
    }
}
