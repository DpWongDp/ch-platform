package com.sn.platform.module.cockpit.service.bim;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimDimensionVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimMultiDimensionVO;
import com.sn.platform.module.maintenance.api.rotaduty.MaintenanceApi;
import com.sn.platform.module.maintenance.api.rotaduty.dto.RotaDutyReqDTO;
import com.sn.platform.module.maintenance.api.rotaduty.dto.RotaDutyRespDTO;
import com.sn.platform.module.risk.api.riskinfo.RiskInfoApi;
import com.sn.platform.module.risk.api.riskinfo.dto.RiskLevelCountDTO;
import com.sn.platform.module.risk.api.vulnerabilityrecord.VulnerabilityRecordApi;
import com.sn.platform.module.risk.api.vulnerabilityrecord.dto.*;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.security.api.security.dto.SecurityTrafficRecordRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author LLD
 * @since 2024/1/11
 */
@Service
@Slf4j
public class BimSecurityPostureServiceImpl implements BimSecurityPostureService{

    @Resource
    private RiskInfoApi riskInfoApi;
    @Resource
    private SecurityApi securityApi;
    @Resource
    private VulnerabilityRecordApi vulnerabilityRecordApi;
    @Resource
    private MaintenanceApi maintenanceApi;

    @Override
    public List<Long> getRiskControl() {
        List<Long> result = new ArrayList<>();
        RiskLevelCountDTO data = new RiskLevelCountDTO();
        try {
            data = riskInfoApi.getRiskLevelCount().getCheckedData();
        }catch (Exception e){
            log.warn("获取风险等级失败！错误信息：[{}]", e.getMessage());
        }
        result.add(data.getOneLevelTotal());
        result.add(data.getTwoLevelTotal());
        result.add(data.getThreeLevelTotal());
        result.add(data.getFourLevelTotal());
        result.add(data.getFiveLevelTotal());
        return result;
    }

    @Override
    public JSONObject getTrafficRecord() {
        CommonResult<SecurityTrafficRecordRespDTO> trafficRecord = securityApi.getTrafficRecord();
        return (JSONObject) JSON.toJSON(trafficRecord.getCheckedData());
    }


    @Override
    public List<BimDimensionVO> getSecuritySituation() {
        CommonResult<List<SecuritySituationRespDTO>> commonResult = vulnerabilityRecordApi.getSecuritySituation();
        List<SecuritySituationRespDTO> respData = commonResult.getCheckedData();
        LocalDateTime[] todayLocalDateTimes = LocalDateTimeUtils.today();
        respData.add(SecuritySituationRespDTO.of(
                "AI 告警",
                Optional.ofNullable(securityApi.countAlarmByToday())
                        .map(CommonResult::getCheckedData)
                        .orElse(BigDecimal.ZERO),
                "个"
        ));
        return respData
                .stream()
                .map(r -> BimDimensionVO.of(r.getName(), r.getValue(), r.getUnit()))
                .collect(Collectors.toList());
    }

    @Override
    public List<BimDimensionVO> getVulnerabilityRecordByType() {
        // 数据源：安全生产（随手拍隐患+检查隐患）
        // 隐患类型+对应今日新增数量(不分处理状态）
        VulnerabilityRecordReqDTO reqDTO = new VulnerabilityRecordReqDTO();
        reqDTO.setCreateTime(LocalDateTimeUtils.today());
        CommonResult<List<VulnerabilityRecordByTypeRespDTO>> commonResult
                = vulnerabilityRecordApi.countInspectRecordByType(reqDTO);
        return commonResult.getCheckedData()
                .stream()
                .map(r -> BimDimensionVO.of(r.getDimension(), r.getValue(), StrUtil.EMPTY))
                .collect(Collectors.toList());
    }

    @Override
    public List<BigDecimal> getVulnerabilityHanding() {
        // 数据源：安全生产（随手拍隐患+检查隐患）
        // 隐患状态+对应今日数量(不分处理状态）
        // 审核中、无隐患、待整改、待验收、已整改、待再整改、待复查
        VulnerabilityRecordReqDTO reqDTO = new VulnerabilityRecordReqDTO();
        reqDTO.setCreateTime(LocalDateTimeUtils.today());
        CommonResult<VulnerabilityRecordRespDTO> commonResult = vulnerabilityRecordApi.countInspectRecord(reqDTO);
        VulnerabilityRecordRespDTO respDTO = commonResult.getCheckedData();
        Map<String, Object> recordRespMap = BeanUtil.beanToMap(respDTO);
        return CollUtil.newLinkedList(
                BigDecimal.valueOf((Long) recordRespMap.getOrDefault("judging", 0L)),
                BigDecimal.valueOf((Long) recordRespMap.getOrDefault("vulnerabilityNotExists", 0L)),
                BigDecimal.valueOf((Long) recordRespMap.getOrDefault("reformWaiting", 0L)),
                BigDecimal.valueOf((Long) recordRespMap.getOrDefault("acceptWaiting", 0L)),
                BigDecimal.valueOf((Long) recordRespMap.getOrDefault("reformDone", 0L)),
                BigDecimal.valueOf((Long) recordRespMap.getOrDefault("reformAgain", 0L)),
                BigDecimal.valueOf((Long) recordRespMap.getOrDefault("reviewNeed", 0L))
        );
    }

    @Override
    public BimMultiDimensionVO getVulnerabilityTrendByPastYear() {
        // 数据源：安全生产（随手拍隐患+检查隐患）
        // 近1月(不分处理状态）
        BimMultiDimensionVO result = new BimMultiDimensionVO();
        CommonResult<VulnerabilityRecordTrendRespDTO> commonResult = vulnerabilityRecordApi.countVulnerabilityRecordByPastYear();
        VulnerabilityRecordTrendRespDTO trendRespDTO = commonResult.getCheckedData();
        List<VulnerabilityRecordTrendRespDTO.CommonDimensionVO> casualPhotoList = trendRespDTO.getCasualPhotoList();
        List<VulnerabilityRecordTrendRespDTO.CommonDimensionVO> inspectList = trendRespDTO.getInspectList();
        // xData
        LinkedList<String> xData = casualPhotoList.stream()
                .map(VulnerabilityRecordTrendRespDTO.CommonDimensionVO::getDimension)
                .collect(Collectors.toCollection(LinkedList::new));
        LinkedList<BigDecimal> casualPhotoOrderedList = casualPhotoList.stream()
                .map(VulnerabilityRecordTrendRespDTO.CommonDimensionVO::getValue)
                .collect(Collectors.toCollection(LinkedList::new));
        LinkedList<BigDecimal> inspectRecordOrderedList = inspectList.stream()
                .map(VulnerabilityRecordTrendRespDTO.CommonDimensionVO::getValue)
                .collect(Collectors.toCollection(LinkedList::new));
        Map<String, List<BigDecimal>> chartdata = new HashMap<>(2);
        chartdata.put("随手拍", casualPhotoOrderedList);
        chartdata.put("安全检查", inspectRecordOrderedList);
        result.setChartdata(chartdata);
        result.setXData(xData);
        return result;
    }

    @Override
    public List<List<String>> getDutyData() {
        List<List<String>> result = new ArrayList<>();
        RotaDutyReqDTO reqVO = new RotaDutyReqDTO();
        LocalDateTime[] time = new LocalDateTime[2];
        time[0] = LocalDateTimeUtil.beginOfDay(LocalDateTime.now());
        time[1] =  LocalDateTimeUtil.endOfDay(LocalDateTime.now());
        reqVO.setDutyTime(time);
        CommonResult<List<RotaDutyRespDTO>> list = maintenanceApi.findList(reqVO);
        List<RotaDutyRespDTO> checkedData = list.getCheckedData();
        if (checkedData.size() > 0) {
            for (RotaDutyRespDTO checkedDatum : checkedData) {
                List<String> data = new ArrayList<>();
                data.add(checkedDatum.getDutyUserName());
                data.add(checkedDatum.getDutyUserDepartment());
                data.add(checkedDatum.getDutyUserNumber());
                result.add(data);
            }
        }
        return result;
    }

    @Override
    public BimMultiDimensionVO getVulnerabilityHandingStatus() {
        // 数据源：安全生产（随手拍隐患+检查隐患）
        // 隐患状态+对应今日数量(不分处理状态）
        // 审核中、无隐患、待整改、待验收、已整改、待再整改、待复查
        VulnerabilityRecordReqDTO reqDTO = new VulnerabilityRecordReqDTO();
        reqDTO.setCreateTime(LocalDateTimeUtils.today());
        CommonResult<VulnerabilityRecordRespDTO> commonResult = vulnerabilityRecordApi.countInspectRecord(reqDTO);
        VulnerabilityRecordRespDTO respDTO = commonResult.getCheckedData();
        Map<String, Object> recordRespMap = BeanUtil.beanToMap(respDTO);

        BimMultiDimensionVO result = new BimMultiDimensionVO();
        // xData
        LinkedList<String> xData = CollUtil.newLinkedList("待整改","待验收","已整改","待再整改","待复查");
        LinkedList<BigDecimal> hiddenDangerList = CollUtil.newLinkedList(
                BigDecimal.valueOf((Long) recordRespMap.getOrDefault("reformWaiting", 0L)),
                BigDecimal.valueOf((Long) recordRespMap.getOrDefault("acceptWaiting", 0L)),
                BigDecimal.valueOf((Long) recordRespMap.getOrDefault("reformDone", 0L)),
                BigDecimal.valueOf((Long) recordRespMap.getOrDefault("reformAgain", 0L)),
                BigDecimal.valueOf((Long) recordRespMap.getOrDefault("reviewNeed", 0L)));
        Map<String, List<BigDecimal>> chartdata = new HashMap<>(2);
        chartdata.put("隐患数", hiddenDangerList);
        result.setChartdata(chartdata);
        result.setXData(xData);
        return result;
    }
}
