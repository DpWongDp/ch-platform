package com.sn.platform.module.cockpit.service.Integrative;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.date.Month;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.util.date.DateUtils;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.cockpit.controller.admin.integrative.vo.resp.*;
import com.sn.platform.module.cockpit.util.FlyRiseCockpitUtils;
import com.sn.platform.module.cockpit.util.bo.*;
import com.sn.platform.module.system.api.tenant.TenantApi;
import com.sn.platform.module.system.api.tenant.dto.TenantRespDTO;
import com.sn.platform.module.system.api.tenant.dto.TenantSimpleRespDTO;
import com.sn.platform.module.system.enums.tenant.TenantTypeEnum;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 综合驾驶舱Service实现类
 * @date 2024/11/21
 */
@Slf4j
@Service
@Validated
public class IntegrativeServiceImpl implements IntegrativeService{

    @Resource
    private FlyRiseCockpitUtils flyRiseCockpitUtils;

    @Resource
    private TenantApi tenantApi;

    @Override
    public IntegrativeGroupOverviewRespVO getGroupOverview() {
        //响应数据预处理
        IntegrativeGroupOverviewRespVO respVO = IntegrativeGroupOverviewRespVO.of();
        ParkCountAndAreaRespBO parkCountAndArea = flyRiseCockpitUtils.getParkCountAndArea();
        if (ObjectUtil.isNull(parkCountAndArea) || CollUtil.isEmpty(parkCountAndArea.getData())){
            return respVO;
        }
        ParkCountAndAreaRespBO.ParkCountAndAreaData data = parkCountAndArea.getData().get(0);
        //园区数量、建筑面积、园区总面积
        respVO.setOperatingPark(data.getParkCount());
        respVO.setFloorArea(data.getParkFloorArea());
        respVO.setTotalArea(data.getParkArea());
        //可租售面积、出租率
        RentedAreaRateRespBO rentedAreaRate = flyRiseCockpitUtils.getRentedAreaRate();
        if (ObjectUtil.isNull(rentedAreaRate) || CollUtil.isEmpty(rentedAreaRate.getData())){
            return respVO;
        }
        List<BigDecimal> totalAreaList = new ArrayList<>();
        List<BigDecimal> rentedAreaList = new ArrayList<>();
        List<BigDecimal> emptyAreaList = new ArrayList<>();
        BigDecimal rate = BigDecimal.ZERO;
        List<RentedAreaRateRespBO.RentedAreaRateData> dataList = rentedAreaRate.getData();
        dataList.forEach(
                rateData -> {
                    Optional.ofNullable(rateData.getAreaCovered()).ifPresent(totalAreaList::add);
                    Optional.ofNullable(rateData.getRentedArea()).ifPresent(rentedAreaList::add);
                    Optional.ofNullable(rateData.getEmptyArea()).ifPresent(emptyAreaList::add);
                }
        );
        BigDecimal totalArea = totalAreaList.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal rentedArea = rentedAreaList.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal emptyArea = emptyAreaList.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        if (!NumberUtil.equals(totalArea,BigDecimal.ZERO)){
            rate = NumberUtil.div(rentedArea,totalArea, 4, RoundingMode.HALF_UP);
        }
        respVO.setRentableArea(emptyArea);
        respVO.setOccupancyRate(rate);
        //在园企业数
        ParkEnterpriseRespBO parkEnterprise = flyRiseCockpitUtils.getParkEnterprise();
        if (ObjectUtil.isNull(parkEnterprise) || CollUtil.isEmpty(parkEnterprise.getData())){
            return respVO;
        }
        ParkEnterpriseRespBO.EnterpriseData enterpriseData = parkEnterprise.getData().get(0);
        respVO.setEnterprise(enterpriseData.getEnterpriseCount());
        //TODO：创新型中小企业数、专精特新小巨人企业数
        return respVO;
    }

    @Override
    public IntegrativeGroupSigningRespVO getSigningContract() {
        List<String[]> dateList = generateDateList();
        IntegrativeGroupSigningRespVO respVO = IntegrativeGroupSigningRespVO.of();
        //统一使用BigDecimal接收
        List<Integer> completedList = new ArrayList<>();
        dateList.forEach(
                date -> {
                    //请求
                    SigningContractRespBO signing = flyRiseCockpitUtils.getSigningContract(date[0], date[1],null);
                    if (ObjectUtil.isNotNull(signing) || ObjectUtil.isNotNull(signing.getData())){
                        SigningContractRespBO.SigningContractData data = signing.getData().get(0);
                        completedList.add(data.getContratCount());
                        respVO.setTotal(Optional.ofNullable(data.getPlanContractCount()).orElse(0));
                    }
                }
        );
        int completed = completedList.stream().mapToInt(Integer::intValue).sum();
        respVO.setCompleted(completed);
        respVO.setUncompleted(respVO.getTotal() - completed);
        respVO.setData(completedList);
        return respVO;
    }

    @Override
    public IntegrativeGroupLeaseOrSaleRespVO getLeaseContract() {
        List<String[]> dateList = generateDateList();
        IntegrativeGroupLeaseOrSaleRespVO respVO = IntegrativeGroupLeaseOrSaleRespVO.of();
        List<BigDecimal> completedList = new ArrayList<>();
        dateList.forEach(
                date -> {
                    //请求
                    LeaseAndSaleContractRespBO lease = flyRiseCockpitUtils.getLeaseContract(date[0], date[1],null);
                    if (ObjectUtil.isNotNull(lease) || ObjectUtil.isNotNull(lease.getData())){
                        LeaseAndSaleContractRespBO.LeaseContractData data = lease.getData().get(0);
                        completedList.add(Optional.ofNullable(data.getContractAmount()).orElse(BigDecimal.ZERO));
                        respVO.setTotal(Optional.ofNullable(data.getPlanContractAmount()).orElse(BigDecimal.ZERO));
                    }
                }
        );
        BigDecimal completed = completedList.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        respVO.setCompleted(completed);
        respVO.setUncompleted(NumberUtil.mul(respVO.getTotal(),completed));
        respVO.setData(completedList);
        return respVO;
    }

    @Override
    public IntegrativeGroupLeaseOrSaleRespVO getSaleContract() {
        List<String[]> dateList = generateDateList();
        IntegrativeGroupLeaseOrSaleRespVO respVO = IntegrativeGroupLeaseOrSaleRespVO.of();
        List<BigDecimal> completedList = new ArrayList<>();
        dateList.forEach(
                date -> {
                    //请求
                    LeaseAndSaleContractRespBO lease = flyRiseCockpitUtils.getSaleContract(date[0], date[1],null);
                    if (ObjectUtil.isNotNull(lease) || ObjectUtil.isNotNull(lease.getData())){
                        LeaseAndSaleContractRespBO.LeaseContractData data = lease.getData().get(0);
                        completedList.add(Optional.ofNullable(data.getContractAmount()).orElse(BigDecimal.ZERO));
                        respVO.setTotal(Optional.ofNullable(data.getPlanContractAmount()).orElse(BigDecimal.ZERO));
                    }
                }
        );
        BigDecimal completedSum = completedList.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        respVO.setCompleted(completedSum);
        respVO.setUncompleted(NumberUtil.mul(respVO.getTotal(),completedSum));
        respVO.setData(completedList);
        return respVO;
    }

    @Override
    public IntegrativeGroupPropertyRespVO getPropertyInformation() {
        //根据集团租户获取园区租户列表
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            log.error("集团侧-获取物业经营租赁信息，当前集团租户id不存在！");
            return null;
        }
        //当天的时间字符串
        String nowDateTime = LocalDateTimeUtil.now().format(DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY));
        //去年最后一天的时间字符串
        LocalDateTime lastLocalDateTime = LocalDateTimeUtil.now().minusYears(1).withMonth(12).withDayOfMonth(31);
        String lastDateTime = lastLocalDateTime.format(DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY));
        List<TenantSimpleRespDTO> parkList = tenantApi.getParkList(TenantContextHolder.getTenantId()).getCheckedData();
        List<IntegrativeGroupPropertyRespVO.LeaseDetailData> parkDetailList = new ArrayList<>();
        //今年各园区出租合同份数集合
        List<Integer> nowContractCountList = new ArrayList<>();
        //今年各园区已租面积数集合
        List<BigDecimal> nowAreaCountList = new ArrayList<>();
        //去年各园区出租合同份数集合
        List<Integer> lastContractCountList = new ArrayList<>();
        //去年各园区已租面积数集合
        List<BigDecimal> lastAreaCountList = new ArrayList<>();
        parkList.forEach(
                park -> {
                    //每个园区需要单独查
                    IntegrativeGroupPropertyRespVO.LeaseDetailData parkData = IntegrativeGroupPropertyRespVO.getData(park.getName());
                    //今年的租赁情况
                    PropertyInformationRespBO propertyInformation = flyRiseCockpitUtils.getPropertyInformation(nowDateTime, park.getThirdId());
                    //去年的租赁情况
                    PropertyInformationRespBO lastProperty = flyRiseCockpitUtils.getPropertyInformation(lastDateTime, park.getThirdId());
                    //今年
                    if (ObjectUtil.isNull(propertyInformation) || ObjectUtil.isNull(propertyInformation.getData())
                    || CollUtil.isEmpty(propertyInformation.getData().getSummary())){
                        //无数据
                        parkDetailList.add(parkData);
                        nowContractCountList.add(0);
                        nowAreaCountList.add(BigDecimal.ZERO);
                    }else{
                        PropertyInformationRespBO.PropertyData.Summary summary = propertyInformation.getData().getSummary().get(0);
                        Optional.ofNullable(summary.getNewCount()).ifPresent(parkData::setNewSignature);
                        Optional.ofNullable(summary.getRenewal()).ifPresent(parkData::setRenewSignature);
                        Optional.ofNullable(summary.getTerminationCount()).ifPresent(parkData::setReturnSignature);
                        Optional.ofNullable(summary.getNewArea()).ifPresent(parkData::setNewArea);
                        Optional.ofNullable(summary.getRenewalArea()).ifPresent(parkData::setRenewArea);
                        Optional.ofNullable(summary.getTerminationArea()).ifPresent(parkData::setReturnArea);
                        parkDetailList.add(parkData);
                        Integer contractCount = Optional.ofNullable(summary.getRentaledContractCount()).orElse(0);
                        nowContractCountList.add(contractCount);
                        BigDecimal areaCount = Optional.ofNullable(summary.getRentaledArea()).orElse(BigDecimal.ZERO);
                        nowAreaCountList.add(areaCount);
                    }
                    //去年
                    if (ObjectUtil.isNull(lastProperty) || ObjectUtil.isNull(lastProperty.getData())
                            || CollUtil.isEmpty(lastProperty.getData().getSummary())){
                        lastContractCountList.add(0);
                        lastAreaCountList.add(BigDecimal.ZERO);
                    }else{
                        PropertyInformationRespBO.PropertyData.Summary lastSummary = lastProperty.getData().getSummary().get(0);
                        Integer lastContractCount = Optional.ofNullable(lastSummary.getRentaledContractCount()).orElse(0);
                        lastContractCountList.add(lastContractCount);
                        BigDecimal lastAreaCount = Optional.ofNullable(lastSummary.getRentaledArea()).orElse(BigDecimal.ZERO);
                        lastAreaCountList.add(lastAreaCount);
                    }
                }
        );
        IntegrativeGroupPropertyRespVO respVO = IntegrativeGroupPropertyRespVO.of(parkDetailList);
        //数据处理
        //本年出租合同份数
        int nowContractTotal = nowContractCountList.stream().mapToInt(Integer::intValue).sum();
        //本年已租面积
        BigDecimal nowAreaTotal = nowAreaCountList.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        //总新签份数
        int newSignatureCount = parkDetailList
                .stream()
                .mapToInt(IntegrativeGroupPropertyRespVO.LeaseDetailData::getNewSignature)
                .sum();
        //总续签份数
        int renewSignatureCount = parkDetailList
                .stream()
                .mapToInt(IntegrativeGroupPropertyRespVO.LeaseDetailData::getRenewSignature)
                .sum();
        //总退租份数
        int returnSignatureCount = parkDetailList
                .stream()
                .mapToInt(IntegrativeGroupPropertyRespVO.LeaseDetailData::getReturnSignature)
                .sum();
        //新签面积总数
        BigDecimal newAreaCount = parkDetailList
                .stream()
                .map(IntegrativeGroupPropertyRespVO.LeaseDetailData::getNewArea)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        //续签面积总数
        BigDecimal renewAreaCount = parkDetailList
                .stream()
                .map(IntegrativeGroupPropertyRespVO.LeaseDetailData::getRenewArea)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        //退租面积总数
        BigDecimal returnAreaCount = parkDetailList.stream()
                .map(IntegrativeGroupPropertyRespVO.LeaseDetailData::getReturnArea)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        //租赁合同净增长
        //去年出租合同份数
        int lastContractTotal = lastContractCountList
                .stream()
                .mapToInt(Integer::intValue)
                .sum();
        lastContractTotal = (lastContractTotal == 0) ? 1 : lastContractTotal;
        BigDecimal countNetGrowth = BigDecimal.valueOf(
                NumberUtil.div(
                        (nowContractTotal - lastContractTotal),
                        lastContractTotal,
                        4,
                        RoundingMode.HALF_UP)
        );
        //租赁面积净增长
        //去年已租面积
        BigDecimal lastAreaTotal = lastAreaCountList
                .stream()
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        lastAreaTotal = (lastAreaTotal.compareTo(BigDecimal.ZERO) == 0) ? BigDecimal.ONE : lastAreaTotal;
        BigDecimal areaNetGrowth = NumberUtil.div(
                NumberUtil.sub(nowAreaTotal, lastAreaTotal),
                lastAreaTotal,
                4,
                RoundingMode.HALF_UP
        );
        //返回值设置
        respVO.setRentalContractTotal(nowContractTotal);
        respVO.setCountNetGrowth(countNetGrowth);
        respVO.setNewSignatureCount(newSignatureCount);
        respVO.setRenewSignatureCount(renewSignatureCount);
        respVO.setReturnSignatureCount(returnSignatureCount);
        respVO.setRentalAreaTotal(nowAreaTotal);
        respVO.setAreaNetGrowth(areaNetGrowth);
        respVO.setNewAreaCount(newAreaCount);
        respVO.setRenewAreaCount(renewAreaCount);
        respVO.setReturnAreaCount(returnAreaCount);
        return respVO;
    }

    @Override
    public IntegrativeGroupEngineeringRespVO getGroupEngineer() {
        IntegrativeGroupEngineeringRespVO respVO = IntegrativeGroupEngineeringRespVO.of();
        if (ObjectUtil.isNull(TenantContextHolder.getTenantId())){
            log.error("集团侧-获取工程项目信息(所有园区)，当前集团租户id不存在！");
            return respVO;
        }
        List<TenantSimpleRespDTO> parkList = tenantApi.getParkList(TenantContextHolder.getTenantId()).getCheckedData();
        if (CollUtil.isEmpty(parkList)){
            log.error("集团侧-获取工程项目信息(所有园区)，当前集团租户旗下不存在有效园区！");
            return respVO;
        }
        parkList.forEach(
                park -> {
                    //查询完成情况
                    ProjectCompleteRespBO projectComplete = flyRiseCockpitUtils.getProjectComplete(park.getThirdId());
                    if (ObjectUtil.isNotNull(projectComplete) && ObjectUtil.isNotNull(projectComplete.getData())){
                        ProjectCompleteRespBO.CompleteData completeData = projectComplete.getData();
                        //工程项目数
                        Optional.ofNullable(completeData.getRadioListTotal())
                                .ifPresent(value -> respVO.setProjectTotal(respVO.getProjectTotal() + value));
                        //已完成数
                        Optional.ofNullable(completeData.getCompleted())
                                .ifPresent(value -> respVO.getFinish().setCompleted(respVO.getFinish().getCompleted() + value));
                        //未完成数
                        Optional.ofNullable(completeData.getImmature())
                                .ifPresent(value -> respVO.getFinish().setUncompleted(respVO.getFinish().getUncompleted() + value));
                        //总数
                        Optional.ofNullable(completeData.getRadioListTotal())
                                .ifPresent(value -> respVO.getFinish().setTotal(respVO.getFinish().getTotal() + value));
                    }
                    //查询逾期情况
                    ProjectOverdueRespBO projectOverdue = flyRiseCockpitUtils.getProjectOverdue(park.getThirdId());
                    if (ObjectUtil.isNotNull(projectOverdue) && ObjectUtil.isNotNull(projectOverdue.getData())){
                        ProjectOverdueRespBO.OverdueData overdueData = projectOverdue.getData();
                        //已逾期数
                        Optional.ofNullable(overdueData.getProjectFinishNum())
                                .ifPresent(value -> respVO.getOverdue().setCompleted(respVO.getOverdue().getCompleted() + value));
                        //未逾期数
                        Optional.ofNullable(overdueData.getProjectNotOverdueNum())
                                .ifPresent(value -> respVO.getOverdue().setUncompleted(respVO.getOverdue().getUncompleted() + value));
                        //总数
                        Optional.ofNullable(overdueData.getProjectNum())
                                .ifPresent(value -> respVO.getOverdue().setTotal(respVO.getOverdue().getTotal() + value));
                    }
                    //查询销售情况
                    ProjectInvestmentRespBO projectInvestment = flyRiseCockpitUtils.getProjectInvestment(park.getThirdId());
                    if (ObjectUtil.isNotNull(projectInvestment) && ObjectUtil.isNotNull(projectInvestment.getData())){
                        ProjectInvestmentRespBO.InvestmentData investmentData = projectInvestment.getData();
                        //计划投资总额
                        Optional.ofNullable(investmentData.getAllInvestTotal())
                                .ifPresent(value -> respVO.setInvestmentTotal(NumberUtil.add(respVO.getInvestmentTotal(),value)));
                        //已完成金额
                        Optional.ofNullable(investmentData.getAllCumulativeInvestTotal())
                                .ifPresent(value -> respVO.getInvestment().setCompleted(NumberUtil.add(respVO.getInvestment().getCompleted(),value)));
                        //未完成金额
                        Optional.ofNullable(investmentData.getAllImmatureInvestTotal())
                                .ifPresent(value -> respVO.getInvestment().setUncompleted(NumberUtil.add(respVO.getInvestment().getUncompleted(),value)));
                        //总金额
                        Optional.ofNullable(investmentData.getAllInvestTotal())
                                .ifPresent(value -> respVO.getInvestment().setTotal(NumberUtil.add(respVO.getInvestment().getTotal(),value)));
                    }
                }
        );
        return respVO;
    }

    @Override
    public IntegrativeGroupEngineeringRespVO getParkEngineer(Long tenantId) {
        IntegrativeGroupEngineeringRespVO respVO = IntegrativeGroupEngineeringRespVO.of();
        //获取当前园区第三方id
        TenantRespDTO tenant = tenantApi.getTenantById(tenantId).getCheckedData();
        if (ObjectUtil.isNull(tenant) || ObjectUtil.isNull(tenant.getThirdId()) || !TenantTypeEnum.PARK.getValue().equals(tenant.getType())){
            log.error("当前租户信息无效，不处理！租户id:[{}]",tenantId);
            return respVO;
        }
        String thirdId = tenant.getThirdId();
        //1.完成情况
        ProjectCompleteRespBO projectComplete = flyRiseCockpitUtils.getProjectComplete(thirdId);
        if (ObjectUtil.isNull(projectComplete) || ObjectUtil.isNull(projectComplete.getData())){
            return respVO;
        }
        ProjectCompleteRespBO.CompleteData completeData = projectComplete.getData();
        //工程项目总数
        Optional.ofNullable(completeData.getRadioListTotal())
                .ifPresent(respVO::setProjectTotal);
        //已完成数
        Optional.ofNullable(completeData.getCompleted())
                .ifPresent(respVO.getFinish()::setCompleted);
        //未完成数
        Optional.ofNullable(completeData.getImmature())
                .ifPresent(respVO.getFinish()::setUncompleted);
        //总数
        Optional.ofNullable(completeData.getRadioListTotal())
                .ifPresent(respVO.getFinish()::setTotal);
        //2.逾期情况
        ProjectOverdueRespBO projectOverdue = flyRiseCockpitUtils.getProjectOverdue(thirdId);
        if (ObjectUtil.isNull(projectOverdue) || ObjectUtil.isNull(projectOverdue.getData())){
            return respVO;
        }
        ProjectOverdueRespBO.OverdueData overdueData = projectOverdue.getData();
        //已逾期数
        Optional.ofNullable(overdueData.getProjectFinishNum())
                .ifPresent(respVO.getOverdue()::setCompleted);
        //未逾期数
        Optional.ofNullable(overdueData.getProjectNotOverdueNum())
                .ifPresent(respVO.getOverdue()::setUncompleted);
        //总数
        Optional.ofNullable(overdueData.getProjectNum())
                .ifPresent(respVO.getOverdue()::setTotal);
        //3.投资情况
        ProjectInvestmentRespBO projectInvestment = flyRiseCockpitUtils.getProjectInvestment(thirdId);
        if (ObjectUtil.isNull(projectInvestment) || ObjectUtil.isNull(projectInvestment.getData())){
            return respVO;
        }
        ProjectInvestmentRespBO.InvestmentData investmentData = projectInvestment.getData();
        //计划投资总额
        Optional.ofNullable(investmentData.getAllInvestTotal())
                .ifPresent(respVO::setInvestmentTotal);
        //已完成金额
        Optional.ofNullable(investmentData.getAllCumulativeInvestTotal())
                .ifPresent(respVO.getInvestment()::setCompleted);
        //未完成金额
        Optional.ofNullable(investmentData.getAllImmatureInvestTotal())
                .ifPresent(respVO.getInvestment()::setUncompleted);
        //总金额
        Optional.ofNullable(investmentData.getAllInvestTotal())
                .ifPresent(respVO.getInvestment()::setTotal);
        return respVO;
    }

    @Override
    public List<IntegrativeGroupLandRespVO> getGroupLand(Long tenantId) {
        List<IntegrativeGroupLandRespVO> respList = new ArrayList<>();
        String thirdId = null;
        //没有入参则默认查集团全部数值
        if (ObjectUtil.isNotNull(tenantId)){
            //获取园区第三方id
            //根据租户id查租户信息，判断类型是否是园区类型，获取到第三方id
            TenantRespDTO tenant = tenantApi.getTenantById(tenantId).getCheckedData();
            if (ObjectUtil.isNotNull(tenant) && TenantTypeEnum.PARK.getValue().equals(tenant.getType())){
                thirdId = tenant.getThirdId();
            }
        }
        //使用第三方id查相关信息
        LandSpaceRespBO landSpace = flyRiseCockpitUtils.getLandSpace(thirdId);
        if (ObjectUtil.isNull(landSpace) || CollUtil.isEmpty(landSpace.getData())){
            return respList;
        }
        //响应数据处理
        List<LandSpaceRespBO.LandData> landDataList = landSpace.getData();
        respList = landDataList.stream().map(
                data -> IntegrativeGroupLandRespVO.builder()
                        .landName(data.getLandNatureName())
                        .count(data.getCount())
                        .area(data.getSum()).build()
        ).toList();
        return respList;
    }

    @Override
    public IntegrativeParkContractRespVO getParkContract() {
        //响应数据预处理
        IntegrativeParkContractRespVO respVO = IntegrativeParkContractRespVO.of();
        //时间处理
        //今年的第一天
        String startTime = LocalDateTimeUtils.getYear().format(DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY));
        String endTime = LocalDateTimeUtil.now().format(DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY));
        //获取园区第三方id
        TenantRespDTO tenant = tenantApi.getTenantById(TenantContextHolder.getTenantId()).getCheckedData();
        if (ObjectUtil.isNull(tenant) || ObjectUtil.isNull(tenant.getThirdId()) || !TenantTypeEnum.PARK.getValue().equals(tenant.getType())){
            log.error("当前租户无效，不处理！租户id:[{}]",TenantContextHolder.getTenantId());
            return respVO;
        }
        String thirdId = tenant.getThirdId();
        //招商签约数量
        SigningContractRespBO signingContract = flyRiseCockpitUtils.getSigningContract(startTime, endTime, thirdId);
        if (ObjectUtil.isNotNull(signingContract) || ObjectUtil.isNotNull(signingContract.getData())){
            SigningContractRespBO.SigningContractData signingData = signingContract.getData().get(0);
            //总数
            Optional.ofNullable(signingData.getPlanContractCount()).ifPresent(respVO::setSigningTotal);
            //已完成数
            Optional.ofNullable(signingData.getContratCount()).ifPresent(respVO::setSigningCompleted);
            //未完成数
            Optional.ofNullable(signingData.getDiff()).ifPresent(respVO::setSigningUncompleted);
        }
        //租赁合同签约额
        LeaseAndSaleContractRespBO leaseContract = flyRiseCockpitUtils.getLeaseContract(startTime, endTime, thirdId);
        if (ObjectUtil.isNotNull(leaseContract) || ObjectUtil.isNotNull(leaseContract.getData())){
            LeaseAndSaleContractRespBO.LeaseContractData leaseData = leaseContract.getData().get(0);
            //总数
            Optional.ofNullable(leaseData.getPlanContractAmount()).ifPresent(respVO::setLeaseTotal);
            //已完成数
            Optional.ofNullable(leaseData.getContractAmount()).ifPresent(respVO::setLeaseCompleted);
            //未完成数
            Optional.ofNullable(leaseData.getDiff()).ifPresent(respVO::setLeaseUncompleted);
        }
        //销售合同签约额
        LeaseAndSaleContractRespBO saleContract = flyRiseCockpitUtils.getSaleContract(startTime, endTime, thirdId);
        if (ObjectUtil.isNotNull(saleContract) || ObjectUtil.isNotNull(saleContract.getData())){
            LeaseAndSaleContractRespBO.LeaseContractData saleData = saleContract.getData().get(0);
            //总数
            Optional.ofNullable(saleData.getPlanContractAmount()).ifPresent(respVO::setSaleTotal);
            //已完成数
            Optional.ofNullable(saleData.getContractAmount()).ifPresent(respVO::setSaleCompleted);
            //未完成数
            Optional.ofNullable(saleData.getDiff()).ifPresent(respVO::setSaleUncompleted);
        }
        return respVO;
    }

    @Override
    public IntegrativeParkPropertyRespVO getParkProperty() {
        //响应数据预处理
        IntegrativeParkPropertyRespVO respVO = IntegrativeParkPropertyRespVO.of();
        //当天的时间字符串
        String nowDateTime = LocalDateTimeUtil.now().format(DateTimeFormatter.ofPattern(DateUtils.FORMAT_YEAR_MONTH_DAY));
        //获取园区第三方id
        TenantRespDTO tenant = tenantApi.getTenantById(TenantContextHolder.getTenantId()).getCheckedData();
        if (ObjectUtil.isNull(tenant) || ObjectUtil.isNull(tenant.getThirdId()) || !TenantTypeEnum.PARK.getValue().equals(tenant.getType())){
            log.error("当前租户无效，不处理！租户id:[{}]",TenantContextHolder.getTenantId());
            return respVO;
        }
        String thirdId = tenant.getThirdId();
        PropertyInformationRespBO propertyInformation = flyRiseCockpitUtils.getPropertyInformation(nowDateTime, thirdId);
        if (ObjectUtil.isNotNull(propertyInformation) && ObjectUtil.isNotNull(propertyInformation.getData())
        && CollUtil.isNotEmpty(propertyInformation.getData().getSummary())){
            PropertyInformationRespBO.PropertyData.Summary summary = propertyInformation.getData().getSummary().get(0);
            //本年出租合同份数
            Optional.ofNullable(summary.getRentaledContractCount()).ifPresent(respVO::setRentalContractTotal);
            //新签份数
            Optional.ofNullable(summary.getNewCount()).ifPresent(respVO::setNewSignature);
            //续签份数
            Optional.ofNullable(summary.getRenewal()).ifPresent(respVO::setRenewSignature);
            //退租份数
            Optional.ofNullable(summary.getTerminationCount()).ifPresent(respVO::setReturnSignature);
            //本年已租面积
            Optional.ofNullable(summary.getRentaledArea()).ifPresent(respVO::setRentalAreaTotal);
            //新签面积数
            Optional.ofNullable(summary.getNewArea()).ifPresent(respVO::setNewArea);
            //续签面积数
            Optional.ofNullable(summary.getRenewalArea()).ifPresent(respVO::setRenewArea);
            //退租面积数
            Optional.ofNullable(summary.getTerminationArea()).ifPresent(respVO::setReturnArea);
        }
        return respVO;
    }

    @Override
    public IntegrativeParkOperationalRespVO getParkOperational() {
        //响应数据预处理
        IntegrativeParkOperationalRespVO respVO = IntegrativeParkOperationalRespVO.of();
        //获取园区第三方id
        Long tenantId = TenantContextHolder.getTenantId();
        TenantRespDTO tenant = tenantApi.getTenantById(tenantId).getCheckedData();
        if (ObjectUtil.isNull(tenant) || ObjectUtil.isNull(tenant.getThirdId()) || !TenantTypeEnum.PARK.getValue().equals(tenant.getType())){
            log.error("当前租户无效，不处理！租户id:[{}]",TenantContextHolder.getTenantId());
            return respVO;
        }
        String thirdId = tenant.getThirdId();
        //查询
        OperationalAnalysisRespBO operationalAnalysis = flyRiseCockpitUtils.getOperationalAnalysis(CollUtil.newArrayList(thirdId));
        if (ObjectUtil.isNotNull(operationalAnalysis) && CollUtil.isNotEmpty(operationalAnalysis.getData())){
            //获取当前年和当前月
            LocalDate now = LocalDate.now();
            int year = now.getYear();
            int month = now.getMonthValue();
            //数据处理
            List<OperationalAnalysisRespBO.OperationalData> dataList = operationalAnalysis.getData();
            //本月数据
            OperationalAnalysisRespBO.OperationalData current = dataList.stream()
                    .filter(data -> (data.getYear() == year) && (data.getMonth() == month))
                    .findFirst()
                    .orElse(null);
            if (ObjectUtil.isNotNull(current)){
                Optional.ofNullable(current.getAmount()).ifPresent(respVO::setReceivable);
                Optional.ofNullable(current.getReceivedAmount()).ifPresent(respVO::setReceived);
                Optional.ofNullable(current.getRate()).ifPresent(respVO::setRecoveryRate);
                respVO.setUncollected(NumberUtil.sub(respVO.getReceivable(),respVO.getReceived()));
            }
            //统计数据
            BigDecimal receivableTotal = dataList.stream()
                    .map(OperationalAnalysisRespBO.OperationalData::getAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal receivedTotal = dataList.stream()
                    .map(OperationalAnalysisRespBO.OperationalData::getReceivedAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            respVO.setReceivableTotal(receivableTotal);
            respVO.setReceivedTotal(receivedTotal);
            respVO.setUncollectedTotal(NumberUtil.sub(respVO.getReceivableTotal(),respVO.getReceivedTotal()));
            //计算回收率
            if (NumberUtil.equals(respVO.getReceivableTotal(),BigDecimal.ZERO)){
                respVO.setRecoveryTotalRate(BigDecimal.ZERO);
            }else {
                respVO.setRecoveryTotalRate(
                        NumberUtil.div(
                                respVO.getReceivedTotal(),
                                respVO.getReceivableTotal(),
                                4,
                                RoundingMode.HALF_UP
                        )
                );
            }
        }
        return respVO;
    }

    private List<String[]> generateDateList(){
        int year = DateUtil.year(DateUtil.date());
        List<String[]> dataList = new ArrayList<>();
        for(Month month : Month.values()){
            if (month.getValue() == 12){
                //未知月份
                break;
            }
            int monthValue = month.getValue() + 1;
            String formatMonth = String.format("%02d", monthValue);
            DateTime startOfMonth = DateUtil.beginOfMonth(DateUtil.parse(year + "-" + formatMonth + "-01"));
            DateTime endOfMonth = DateUtil.endOfMonth(startOfMonth);
            String startTime = DateUtil.format(startOfMonth, DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND);
            String endTime = DateUtil.format(endOfMonth, DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND);
            dataList.add(new String[]{startTime,endTime});
        }
        return dataList;
    }
}
