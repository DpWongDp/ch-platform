package com.sn.platform.module.cockpit.service.operational;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.cockpit.controller.admin.operational.vo.resp.*;
import com.sn.platform.module.cockpit.util.FlyRiseCockpitUtils;
import com.sn.platform.module.cockpit.util.bo.*;
import com.sn.platform.module.system.api.tenant.TenantApi;
import com.sn.platform.module.system.api.tenant.dto.TenantRespDTO;
import com.sn.platform.module.system.api.tenant.dto.TenantSimpleRespDTO;
import com.sn.platform.module.system.enums.tenant.TenantTypeEnum;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 运营驾驶舱接口实现类
 * @date 2024/11/26
 */
@Service
@Slf4j
public class OperationalServiceImpl implements OperationalService {

    @Resource
    private TenantApi tenantApi;

    @Resource
    private FlyRiseCockpitUtils flyRiseCockpitUtils;

    @Override
    public OperationalGroupSigningRespVO getGroupSigning(String startTime, String endTime) {
        //获取园区列表
        List<TenantSimpleRespDTO> parkList = tenantApi.getParkList(TenantContextHolder.getTenantId()).getCheckedData();
        if (CollUtil.isEmpty(parkList)) {
            log.error("运营驾驶舱(集团侧)-获取各租户招商签约指标详情,当前租户不存在有效园区！租户id:[{}]", TenantContextHolder.getTenantId());
            return null;
        }
        List<OperationalGroupSigningRespVO.SigningData> dataList = new ArrayList<>();
        parkList.forEach(
                park -> {
                    OperationalGroupSigningRespVO.SigningData tenantSigning = OperationalGroupSigningRespVO.getData(park.getName());
                    SigningContractRespBO signingContract = flyRiseCockpitUtils.getSigningContract(
                            startTime,
                            endTime,
                            park.getThirdId()
                    );
                    if (ObjectUtil.isNotNull(signingContract) && CollUtil.isNotEmpty(signingContract.getData())) {
                        SigningContractRespBO.SigningContractData signing = signingContract.getData().get(0);
                        //已完成数
                        Optional.ofNullable(signing.getContratCount()).ifPresent(tenantSigning::setCompleted);
                        //未完成数
                        Optional.ofNullable(signing.getDiff()).ifPresent(tenantSigning::setUncompleted);
                        //指标数
                        Optional.ofNullable(signing.getPlanContractCount()).ifPresent(tenantSigning::setIndicator);
                        //完成率
                        Optional.ofNullable(signing.getContratCountRatioPlan()).ifPresent(tenantSigning::setRate);
                        dataList.add(tenantSigning);
                    }
                }
        );
        OperationalGroupSigningRespVO respVO = OperationalGroupSigningRespVO.of(dataList);
        //处理总数
        //总完成数
        int completedTotal = dataList.stream()
                .map(OperationalGroupSigningRespVO.SigningData::getCompleted)
                .mapToInt(Integer::intValue)
                .sum();
        respVO.setCompletedTotal(completedTotal);
        //总未完成数
        int uncompletedTotal = dataList.stream()
                .map(OperationalGroupSigningRespVO.SigningData::getUncompleted)
                .mapToInt(Integer::intValue)
                .sum();
        respVO.setUncompletedTotal(uncompletedTotal);
        //指标总数
        int indicatorTotal = dataList.stream()
                .map(OperationalGroupSigningRespVO.SigningData::getIndicator)
                .mapToInt(Integer::intValue)
                .sum();
        respVO.setIndicatorTotal(indicatorTotal);
        //总完成率
        if (respVO.getCompletedTotal() == 0) {
            respVO.setTotalRate(BigDecimal.ZERO);
        } else {
            respVO.setTotalRate(NumberUtil.div(respVO.getCompletedTotal(), respVO.getIndicatorTotal()));
        }
        return respVO;
    }

    @Override
    public OperationalGroupLeaseOrSaleRespVO getGroupLease(String startTime, String endTime) {
        //获取园区列表
        List<TenantSimpleRespDTO> parkList = tenantApi.getParkList(TenantContextHolder.getTenantId()).getCheckedData();
        if (CollUtil.isEmpty(parkList)) {
            log.error("运营驾驶舱(集团侧)-获取各租户租赁合同指标详情,当前租户不存在有效园区！租户id:[{}]", TenantContextHolder.getTenantId());
            return null;
        }
        List<OperationalGroupLeaseOrSaleRespVO.LeaseOrSaleData> dataList = new ArrayList<>();
        parkList.forEach(
                park -> {
                    OperationalGroupLeaseOrSaleRespVO.LeaseOrSaleData tenantLease = OperationalGroupLeaseOrSaleRespVO
                            .getData(park.getName());
                    LeaseOrSaleContractRespBO leaseContract = flyRiseCockpitUtils.getLeaseContract(
                            startTime,
                            endTime,
                            park.getThirdId()
                    );
                    if (ObjectUtil.isNotNull(leaseContract) && CollUtil.isNotEmpty(leaseContract.getData())) {
                        LeaseOrSaleContractRespBO.LeaseContractData lease = leaseContract.getData().get(0);
                        //已完成数
                        Optional.ofNullable(lease.getContractAmount()).ifPresent(tenantLease::setCompleted);
                        //未完成数
                        Optional.ofNullable(lease.getDiff()).ifPresent(tenantLease::setUncompleted);
                        //指标数
                        Optional.ofNullable(lease.getPlanContractAmount()).ifPresent(tenantLease::setIndicator);
                        //完成率
                        Optional.ofNullable(lease.getContratCountRatioPlan()).ifPresent(tenantLease::setRate);
                        dataList.add(tenantLease);
                    }
                }
        );
        OperationalGroupLeaseOrSaleRespVO respVO = OperationalGroupLeaseOrSaleRespVO.of(dataList);
        //处理总数
        //总完成数
        BigDecimal completedTotal = dataList.stream()
                .map(OperationalGroupLeaseOrSaleRespVO.LeaseOrSaleData::getCompleted)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        respVO.setCompletedTotal(completedTotal);
        //总未完成数
        BigDecimal uncompletedTotal = dataList.stream()
                .map(OperationalGroupLeaseOrSaleRespVO.LeaseOrSaleData::getUncompleted)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        respVO.setUncompletedTotal(uncompletedTotal);
        //指标总数
        BigDecimal indicatorTotal = dataList.stream()
                .map(OperationalGroupLeaseOrSaleRespVO.LeaseOrSaleData::getIndicator)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        respVO.setIndicatorTotal(indicatorTotal);
        //总完成率
        if (NumberUtil.equals(respVO.getIndicatorTotal(), BigDecimal.ZERO)) {
            respVO.setTotalRate(BigDecimal.ZERO);
        } else {
            respVO.setTotalRate(
                    NumberUtil.div(
                            respVO.getCompletedTotal(),
                            respVO.getIndicatorTotal(),
                            4,
                            RoundingMode.HALF_UP)
            );
        }
        return respVO;
    }

    @Override
    public OperationalGroupLeaseOrSaleRespVO getGroupSave(String startTime, String endTime) {
        //获取园区列表
        List<TenantSimpleRespDTO> parkList = tenantApi.getParkList(TenantContextHolder.getTenantId()).getCheckedData();
        if (CollUtil.isEmpty(parkList)) {
            log.error("运营驾驶舱(集团侧)-获取各租户销售合同指标详情,当前租户不存在有效园区！租户id:[{}]", TenantContextHolder.getTenantId());
            return null;
        }
        List<OperationalGroupLeaseOrSaleRespVO.LeaseOrSaleData> dataList = new ArrayList<>();
        parkList.forEach(
                park -> {
                    OperationalGroupLeaseOrSaleRespVO.LeaseOrSaleData tenantLease = OperationalGroupLeaseOrSaleRespVO
                            .getData(park.getName());
                    LeaseOrSaleContractRespBO leaseContract = flyRiseCockpitUtils.getSaleContract(
                            startTime,
                            endTime,
                            park.getThirdId()
                    );
                    if (ObjectUtil.isNotNull(leaseContract) && CollUtil.isNotEmpty(leaseContract.getData())) {
                        LeaseOrSaleContractRespBO.LeaseContractData lease = leaseContract.getData().get(0);
                        //已完成数
                        Optional.ofNullable(lease.getContractAmount()).ifPresent(tenantLease::setCompleted);
                        //未完成数
                        Optional.ofNullable(lease.getDiff()).ifPresent(tenantLease::setUncompleted);
                        //指标数
                        Optional.ofNullable(lease.getPlanContractAmount()).ifPresent(tenantLease::setIndicator);
                        //完成率
                        Optional.ofNullable(lease.getContratCountRatioPlan()).ifPresent(tenantLease::setRate);
                        dataList.add(tenantLease);
                    }
                }
        );
        OperationalGroupLeaseOrSaleRespVO respVO = OperationalGroupLeaseOrSaleRespVO.of(dataList);
        //处理总数
        //总完成数
        BigDecimal completedTotal = dataList.stream()
                .map(OperationalGroupLeaseOrSaleRespVO.LeaseOrSaleData::getCompleted)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        respVO.setCompletedTotal(completedTotal);
        //总未完成数
        BigDecimal uncompletedTotal = dataList.stream()
                .map(OperationalGroupLeaseOrSaleRespVO.LeaseOrSaleData::getUncompleted)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        respVO.setUncompletedTotal(uncompletedTotal);
        //指标总数
        BigDecimal indicatorTotal = dataList.stream()
                .map(OperationalGroupLeaseOrSaleRespVO.LeaseOrSaleData::getIndicator)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        respVO.setIndicatorTotal(indicatorTotal);
        //总完成率
        if (NumberUtil.equals(respVO.getIndicatorTotal(), BigDecimal.ZERO)) {
            respVO.setTotalRate(BigDecimal.ZERO);
        } else {
            respVO.setTotalRate(
                    NumberUtil.div(
                            respVO.getCompletedTotal(),
                            respVO.getIndicatorTotal(),
                            4,
                            RoundingMode.HALF_UP)
            );
        }
        return respVO;
    }

    @Override
    public OperationalGroupAreaRespVO getGroupArea() {
        OperationalGroupAreaRespVO respVO = new OperationalGroupAreaRespVO();
        RentedAreaRateRespBO rentedAreaRate = flyRiseCockpitUtils.getRentedAreaRate();
        if (ObjectUtil.isNotNull(rentedAreaRate) && CollUtil.isNotEmpty(rentedAreaRate.getData())) {
            List<RentedAreaRateRespBO.RentedAreaRateData> dataList = rentedAreaRate.getData();
            List<OperationalGroupAreaRespVO.AreaData> areaDataList = new ArrayList<>();
            dataList.forEach(
                    rateData -> {
                        OperationalGroupAreaRespVO.AreaData areaData = OperationalGroupAreaRespVO
                                .getData(rateData.getPurposeDesc());
                        //总面积
                        Optional.ofNullable(rateData.getAreaCovered()).ifPresent(areaData::setTotalArea);
                        //已出租面积
                        Optional.ofNullable(rateData.getRentedArea()).ifPresent(areaData::setLeasedArea);
                        //空置面积
                        Optional.ofNullable(rateData.getEmptyArea()).ifPresent(areaData::setVacantArea);
                        areaDataList.add(areaData);
                    }
            );
            respVO.setData(areaDataList);
        }
        return respVO;
    }

    @Override
    public OperationalGroupRentRespVO getGroupRentMonth() {
        //拼接租户第三方id集合
        List<TenantSimpleRespDTO> parkList = tenantApi.getParkList(TenantContextHolder.getTenantId()).getCheckedData();
        if (CollUtil.isEmpty(parkList)) {
            log.error("运营驾驶舱(集团侧)-获取租金收缴情况(本月),当前租户不存在有效园区！租户id:[{}]", TenantContextHolder.getTenantId());
            return null;
        }
        //获取当前月
        LocalDate now = LocalDate.now();
        int year = now.getYear();
        int month = now.getMonthValue();
        //每个园区单独查
        List<OperationalGroupRentRespVO.TenantRentData> dataList = new ArrayList<>();
        parkList.forEach(
                park -> {
                    //数据准备
                    OperationalGroupRentRespVO.TenantRentData tenantRentData = OperationalGroupRentRespVO
                            .getData(park.getName());
                    OperationalAnalysisRespBO operationalAnalysis = flyRiseCockpitUtils
                            .getOperationalAnalysis(CollUtil.newArrayList(park.getThirdId()));
                    if (ObjectUtil.isNotNull(operationalAnalysis) && CollUtil.isNotEmpty(operationalAnalysis.getData())) {
                        List<OperationalAnalysisRespBO.OperationalData> operationalList = operationalAnalysis.getData();
                        OperationalAnalysisRespBO.OperationalData current = operationalList.stream()
                                .filter(data -> (data.getYear() == year) && (data.getMonth() == month))
                                .findFirst()
                                .orElse(null);
                        if (ObjectUtil.isNotNull(current)) {
                            //应收
                            Optional.ofNullable(current.getAmount()).ifPresent(tenantRentData::setReceivable);
                            //实收
                            Optional.ofNullable(current.getReceivedAmount()).ifPresent(tenantRentData::setReceived);
                            //租金回收率
                            Optional.ofNullable(current.getRate()).ifPresent(tenantRentData::setRecoveryRate);
                            //未收
                            tenantRentData.setUncollected(
                                    NumberUtil.sub(tenantRentData.getReceivable(), tenantRentData.getReceived())
                            );
                        }
                    }
                    dataList.add(tenantRentData);
                }
        );
        OperationalGroupRentRespVO respVO = OperationalGroupRentRespVO.of(dataList);
        //总数
        //总应收租金
        BigDecimal receivableTotal = dataList.stream()
                .map(OperationalGroupRentRespVO.TenantRentData::getReceivable)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        respVO.setReceivableTotal(receivableTotal);
        //总实收租金
        BigDecimal receivedTotal = dataList.stream()
                .map(OperationalGroupRentRespVO.TenantRentData::getReceived)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        respVO.setReceivedTotal(receivedTotal);
        //总未收租金
        respVO.setUncollectedTotal(
                NumberUtil.sub(respVO.getReceivableTotal(), respVO.getReceivedTotal())
        );
        //总租金回收率
        if (NumberUtil.equals(respVO.getReceivableTotal(), BigDecimal.ZERO)) {
            respVO.setRecoveryRateTotal(BigDecimal.ZERO);
        } else {
            respVO.setRecoveryRateTotal(
                    NumberUtil.div(
                            respVO.getReceivedTotal(),
                            respVO.getReceivableTotal(),
                            4,
                            RoundingMode.HALF_UP
                    )
            );
        }
        return respVO;
    }

    @Override
    public OperationalGroupRentRespVO getGroupRentYear() {
        //拼接租户第三方id集合
        List<TenantSimpleRespDTO> parkList = tenantApi.getParkList(TenantContextHolder.getTenantId()).getCheckedData();
        if (CollUtil.isEmpty(parkList)) {
            log.error("运营驾驶舱(集团侧)-获取租金收缴情况(本月),当前租户不存在有效园区！租户id:[{}]", TenantContextHolder.getTenantId());
            return null;
        }
        //获取当前月
        LocalDate now = LocalDate.now();
        int year = now.getYear();
        int month = now.getMonthValue();
        //每个园区单独查
        List<OperationalGroupRentRespVO.TenantRentData> dataList = new ArrayList<>();
        parkList.forEach(
                park -> {
                    //数据准备
                    OperationalGroupRentRespVO.TenantRentData tenantRentData = OperationalGroupRentRespVO
                            .getData(park.getName());
                    OperationalAnalysisRespBO operationalAnalysis = flyRiseCockpitUtils
                            .getOperationalAnalysis(CollUtil.newArrayList(park.getThirdId()));
                    if (ObjectUtil.isNotNull(operationalAnalysis) && CollUtil.isNotEmpty(operationalAnalysis.getData())) {
                        List<OperationalAnalysisRespBO.OperationalData> operationalList = operationalAnalysis.getData();
                        List<OperationalAnalysisRespBO.OperationalData> currentList = operationalList.stream()
                                .filter(data -> (data.getYear() == year) && (data.getMonth() <= month))
                                .toList();
                        if (CollUtil.isNotEmpty(currentList)) {
                            //应收
                            BigDecimal receivable = currentList.stream()
                                    .map(OperationalAnalysisRespBO.OperationalData::getAmount)
                                    .reduce(BigDecimal.ZERO, BigDecimal::add);
                            tenantRentData.setReceivable(receivable);
                            //实收
                            BigDecimal received = currentList.stream()
                                    .map(OperationalAnalysisRespBO.OperationalData::getReceivedAmount)
                                    .reduce(BigDecimal.ZERO, BigDecimal::add);
                            tenantRentData.setReceived(received);
                            //租金回收率
                            if (NumberUtil.equals(tenantRentData.getReceivable(), BigDecimal.ZERO)) {
                                tenantRentData.setRecoveryRate(BigDecimal.ZERO);
                            } else {
                                tenantRentData.setRecoveryRate(
                                        NumberUtil.div(
                                                tenantRentData.getReceived(),
                                                tenantRentData.getReceivable(),
                                                4,
                                                RoundingMode.HALF_UP
                                        )
                                );
                            }
                            //未收
                            tenantRentData.setUncollected(
                                    NumberUtil.sub(tenantRentData.getReceivable(), tenantRentData.getReceived())
                            );
                        }
                    }
                    dataList.add(tenantRentData);
                }
        );
        OperationalGroupRentRespVO respVO = OperationalGroupRentRespVO.of(dataList);
        //总数
        //总应收租金
        BigDecimal receivableTotal = dataList.stream()
                .map(OperationalGroupRentRespVO.TenantRentData::getReceivable)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        respVO.setReceivableTotal(receivableTotal);
        //总实收租金
        BigDecimal receivedTotal = dataList.stream()
                .map(OperationalGroupRentRespVO.TenantRentData::getReceived)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        respVO.setReceivedTotal(receivedTotal);
        //总未收租金
        respVO.setUncollectedTotal(
                NumberUtil.sub(respVO.getReceivableTotal(), respVO.getReceivedTotal())
        );
        //总租金回收率
        if (NumberUtil.equals(respVO.getReceivableTotal(), BigDecimal.ZERO)) {
            respVO.setRecoveryRateTotal(BigDecimal.ZERO);
        } else {
            respVO.setRecoveryRateTotal(
                    NumberUtil.div(
                            respVO.getReceivedTotal(),
                            respVO.getReceivableTotal(),
                            4,
                            RoundingMode.HALF_UP
                    )
            );
        }
        return respVO;
    }

    @Override
    public OperationalGroupReceivableRatioRespVO getGroupReceivableRatio(Long tenantId) {
        //响应数据预处理
        OperationalGroupReceivableRatioRespVO respVO = OperationalGroupReceivableRatioRespVO.of();
        //TODO:业务逻辑待补充！
        return null;
    }

    @Override
    public List<OperationalRentTopRespVO> getGroupRentTop() {
        //拼接租户第三方id集合
        List<TenantSimpleRespDTO> parkList = tenantApi.getParkList(TenantContextHolder.getTenantId()).getCheckedData();
        if (CollUtil.isEmpty(parkList)) {
            log.error("运营驾驶舱(集团侧)-租金回收TOP10,当前租户不存在有效园区！租户id:[{}]", TenantContextHolder.getTenantId());
            return null;
        }
        //查询所有园区的租金回收率
        //查询本年1月到当前月的信息
        //日期处理
        LocalDate now = LocalDate.now();
        int year = now.getYear();
        int month = now.getMonthValue();
        //响应数据准备
        List<OperationalRentTopRespVO> rentList = new ArrayList<>();
        parkList.forEach(
                park -> {
                    OperationalRentTopRespVO itemData = OperationalRentTopRespVO.of(park.getName());
                    OperationalAnalysisRespBO operationalAnalysis = flyRiseCockpitUtils
                            .getOperationalAnalysis(CollUtil.newArrayList(park.getThirdId()));
                    if (ObjectUtil.isNotNull(operationalAnalysis) && CollUtil.isNotEmpty(operationalAnalysis.getData())) {
                        List<OperationalAnalysisRespBO.OperationalData> analysisData = operationalAnalysis.getData();
                        List<OperationalAnalysisRespBO.OperationalData> currentList = analysisData.stream()
                                .filter(data -> (data.getYear() == year) && (data.getMonth() <= month))
                                .toList();
                        //统计总数
                        //总应收
                        BigDecimal receivableTotal = currentList.stream()
                                .map(OperationalAnalysisRespBO.OperationalData::getAmount)
                                .reduce(BigDecimal.ZERO, BigDecimal::add);
                        //总实收
                        BigDecimal receivedTotal = currentList.stream()
                                .map(OperationalAnalysisRespBO.OperationalData::getReceivedAmount)
                                .reduce(BigDecimal.ZERO, BigDecimal::add);
                        //计算租金回收率
                        if (!NumberUtil.equals(receivableTotal, BigDecimal.ZERO)) {
                            itemData.setRecoveryRate(
                                    NumberUtil.div(
                                            receivedTotal,
                                            receivableTotal,
                                            4,
                                            RoundingMode.HALF_UP
                                    )
                            );
                        }
                    }
                    rentList.add(itemData);
                }
        );
        //排序，截取前10
        return rentList.stream()
                .sorted(Comparator.comparing(OperationalRentTopRespVO::getRecoveryRate).reversed())
                .limit(10)
                .toList();
    }

    @Override
    public OperationalParkContractRespVO getParkContract(String startTime, String endTime) {
        //响应数据预处理
        OperationalParkContractRespVO respVO = OperationalParkContractRespVO.of();
        //获取园区第三方id
        TenantRespDTO tenant = tenantApi.getTenantById(TenantContextHolder.getTenantId()).getCheckedData();
        if (ObjectUtil.isNull(tenant) || ObjectUtil.isNull(tenant.getThirdId())
                || !TenantTypeEnum.PARK.getValue().equals(tenant.getType())) {
            log.error("运营驾驶舱(园区侧)-获取招商总览信息，当前租户无效，不处理！租户id:[{}]", TenantContextHolder.getTenantId());
            return respVO;
        }
        String thirdId = tenant.getThirdId();
        //招商签约数量
        SigningContractRespBO signingContract = flyRiseCockpitUtils.getSigningContract(startTime, endTime, thirdId);
        if (ObjectUtil.isNotNull(signingContract) || ObjectUtil.isNotNull(signingContract.getData())) {
            SigningContractRespBO.SigningContractData signingData = signingContract.getData().get(0);
            //总数
            Optional.ofNullable(signingData.getPlanContractCount()).ifPresent(respVO::setSigningTotal);
            //已完成数
            Optional.ofNullable(signingData.getContratCount()).ifPresent(respVO::setSigningCompleted);
            //未完成数
            Optional.ofNullable(signingData.getDiff()).ifPresent(respVO::setSigningUncompleted);
        }
        //租赁合同签约额
        LeaseOrSaleContractRespBO leaseContract = flyRiseCockpitUtils.getLeaseContract(startTime, endTime, thirdId);
        if (ObjectUtil.isNotNull(leaseContract) || ObjectUtil.isNotNull(leaseContract.getData())) {
            LeaseOrSaleContractRespBO.LeaseContractData leaseData = leaseContract.getData().get(0);
            //总数
            Optional.ofNullable(leaseData.getPlanContractAmount()).ifPresent(respVO::setLeaseTotal);
            //已完成数
            Optional.ofNullable(leaseData.getContractAmount()).ifPresent(respVO::setLeaseCompleted);
            //未完成数
            Optional.ofNullable(leaseData.getDiff()).ifPresent(respVO::setLeaseUncompleted);
        }
        //销售合同签约额
        LeaseOrSaleContractRespBO saleContract = flyRiseCockpitUtils.getSaleContract(startTime, endTime, thirdId);
        if (ObjectUtil.isNotNull(saleContract) || ObjectUtil.isNotNull(saleContract.getData())) {
            LeaseOrSaleContractRespBO.LeaseContractData saleData = saleContract.getData().get(0);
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
    public OperationalParkOverviewRespVO getParkOverview() {
        //获取当前园区的第三方id
        TenantRespDTO tenant = tenantApi.getTenantById(TenantContextHolder.getTenantId()).getCheckedData();
        if (ObjectUtil.isNull(tenant) || ObjectUtil.isNull(tenant.getThirdId())
                || !TenantTypeEnum.PARK.getValue().equals(tenant.getType())) {
            log.error("运营驾驶舱(园区侧)-获取运营总览信息，当前租户无效，不处理！租户id:[{}]", TenantContextHolder.getTenantId());
            throw exception("运营总览-获取当前租户第三方id失败！");
        }
        String thirdId = tenant.getThirdId();
        //日期处理
        LocalDate now = LocalDate.now();
        int year = now.getYear();
        int month = now.getMonthValue();
        //响应数据预处理
        List<OperationalParkOverviewRespVO.ItemData> dataList = new ArrayList<>();
        //1.租金
        //1.1 租金数据预处理
        OperationalParkOverviewRespVO.ItemData rentData = OperationalParkOverviewRespVO.getData("租金");
        OperationalAnalysisRespBO operationalAnalysis = flyRiseCockpitUtils
                .getOperationalAnalysis(CollUtil.newArrayList(thirdId));
        if (ObjectUtil.isNotNull(operationalAnalysis) && CollUtil.isNotEmpty(operationalAnalysis.getData())) {
            List<OperationalAnalysisRespBO.OperationalData> operationalList = operationalAnalysis.getData();
            //有效数据
            List<OperationalAnalysisRespBO.OperationalData> currentList = operationalList.stream()
                    .filter(data -> (data.getYear() == year) && (data.getMonth() <= month))
                    .toList();
            if (CollUtil.isNotEmpty(currentList)) {
                //应收
                BigDecimal receivable = currentList.stream()
                        .map(OperationalAnalysisRespBO.OperationalData::getAmount)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);
                rentData.setReceivable(
                        NumberUtil.div(
                                receivable,
                                10000,
                                2,
                                RoundingMode.HALF_UP
                        )
                );
                //实收
                BigDecimal received = currentList.stream()
                        .map(OperationalAnalysisRespBO.OperationalData::getReceivedAmount)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);
                rentData.setReceived(
                        NumberUtil.div(
                                received,
                                10000,
                                2,
                                RoundingMode.HALF_UP
                        )
                );
            }
        }
        dataList.add(rentData);
        //物管

        //水费
        //电费
        return null;
    }

    @Override
    public OperationalParkCollectionRespVO getParkCollection() {
        //获取当前园区的第三方id
        TenantRespDTO tenant = tenantApi.getTenantById(TenantContextHolder.getTenantId()).getCheckedData();
        if (ObjectUtil.isNull(tenant) || ObjectUtil.isNull(tenant.getThirdId())
                || !TenantTypeEnum.PARK.getValue().equals(tenant.getType())) {
            log.error("运营驾驶舱(园区侧)-获取租金考核信息，当前租户无效，不处理！租户id:[{}]", TenantContextHolder.getTenantId());
            throw exception("租金考核-获取当前租户第三方id失败！");
        }
        String thirdId = tenant.getThirdId();
        //获取当前月份及当前年
        LocalDate now = LocalDate.now();
        int year = now.getYear();
        int month = now.getMonthValue();
        //响应数据预处理
        List<OperationalParkCollectionRespVO.RentData> dataList = new ArrayList<>();
        for (int i = 1; i <= month; i++) {
            String monthStr = i + "月";
            OperationalParkCollectionRespVO.RentData monthData = OperationalParkCollectionRespVO.getData(monthStr);
            dataList.add(monthData);
        }
        OperationalParkCollectionRespVO respVO = OperationalParkCollectionRespVO.of(dataList);
        //查询
        OperationalAnalysisRespBO operationalAnalysis = flyRiseCockpitUtils
                .getOperationalAnalysis(CollUtil.newArrayList(thirdId));
        if (ObjectUtil.isNotNull(operationalAnalysis) && CollUtil.isNotEmpty(operationalAnalysis.getData())) {
            //有响应数据
            List<OperationalAnalysisRespBO.OperationalData> analysisDataList = operationalAnalysis.getData();
            //有效数据
            List<OperationalAnalysisRespBO.OperationalData> currentList = analysisDataList.stream()
                    .filter(data -> (data.getYear() == year) && (data.getMonth() <= month))
                    .toList();
            //数据处理
            currentList.forEach(
                    current -> {
                        String monthStr = current.getMonth() + "月";
                        OperationalParkCollectionRespVO.RentData preparatoryData = dataList.stream()
                                .filter(data -> monthStr.equals(data.getMonth()))
                                .findFirst()
                                .orElse(null);
                        if (ObjectUtil.isNotNull(preparatoryData)) {
                            //应收(单位：万元)
                            Optional.ofNullable(current.getAmount()).ifPresent(
                                    data -> preparatoryData.setReceivable(
                                            NumberUtil.div(
                                                    current.getAmount(),
                                                    10000,
                                                    2,
                                                    RoundingMode.HALF_UP)
                                    )
                            );
                            //实收(单位：万元)
                            Optional.ofNullable(current.getReceivedAmount()).ifPresent(
                                    data -> preparatoryData.setReceived(
                                            NumberUtil.div(
                                                    current.getReceivedAmount(),
                                                    10000,
                                                    2,
                                                    RoundingMode.HALF_UP)
                                    )
                            );
                            //租金回收率
                            Optional.ofNullable(current.getRate()).ifPresent(preparatoryData::setRecoveryRate);
                        }
                    }
            );
            //截止当月应收(单位：万元)
            BigDecimal receivableTotal = currentList.stream()
                    .map(OperationalAnalysisRespBO.OperationalData::getAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            respVO.setReceivableTotal(
                    NumberUtil.div(receivableTotal, 10000, 2, RoundingMode.HALF_UP)
            );
            //截止当月实收
            BigDecimal receivedTotal = currentList.stream()
                    .map(OperationalAnalysisRespBO.OperationalData::getReceivedAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            respVO.setReceivedTotal(
                    NumberUtil.div(receivedTotal, 10000, 2, RoundingMode.HALF_UP)
            );
            //截止当月未收
            respVO.setUncollectedTotal(
                    NumberUtil.sub(
                            respVO.getReceivableTotal(),
                            respVO.getReceivedTotal()
                    ));
            //租金回收率
            if (NumberUtil.equals(respVO.getReceivableTotal(), BigDecimal.ZERO)) {
                respVO.setRecoveryRateTotal(BigDecimal.ZERO);
            } else {
                respVO.setRecoveryRateTotal(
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

    @Override
    public OperationalParkFunnelRespVO getParkFunnel() {
        //获取当前园区第三方id
        TenantRespDTO tenant = tenantApi.getTenantById(TenantContextHolder.getTenantId()).getCheckedData();
        if (ObjectUtil.isNull(tenant) || ObjectUtil.isNull(tenant.getThirdId())
                || !TenantTypeEnum.PARK.getValue().equals(tenant.getType())) {
            log.error("运营驾驶舱(园区侧)-获取转化漏斗信息，当前租户无效，不处理！租户id:[{}]", TenantContextHolder.getTenantId());
            throw exception("转化漏斗-获取当前租户第三方id失败！");
        }
        String thirdId = tenant.getThirdId();
        //响应数据预处理
        OperationalParkFunnelRespVO respVO = OperationalParkFunnelRespVO.of();
        //查询
        ConversionFunnelRespBO conversionFunnel = flyRiseCockpitUtils.getConversionFunnel(thirdId);
        if (ObjectUtil.isNotNull(conversionFunnel) && CollUtil.isNotEmpty(conversionFunnel.getData())) {
            ConversionFunnelRespBO.FunnelData funnelData = conversionFunnel.getData().get(0);
            //潜在客户数
            Optional.ofNullable(funnelData.getClud()).ifPresent(respVO::setLatent);
            //意向客户数
            Optional.ofNullable(funnelData.getIntention()).ifPresent(respVO::setIntention);
            //协议数量
            Optional.ofNullable(funnelData.getSubscribe()).ifPresent(respVO::setAgreement);
            //签约数量
            Optional.ofNullable(funnelData.getContract()).ifPresent(respVO::setSign);
            //转化率(潜在客户->意向客户)
            Optional.ofNullable(funnelData.getIntentionRatioClud()).ifPresent(respVO::setLatentRate);
            //转化率(意向客户->协议数量)
            Optional.ofNullable(funnelData.getSubscribeRatioIntention()).ifPresent(respVO::setIntentionRate);
            //转化率(协议数量->签约数量)
            Optional.ofNullable(funnelData.getContractRatioSubscribe()).ifPresent(respVO::setAgreementRate);
        }
        return respVO;
    }

    @Override
    public OperationalParkTurnoverRespVO getParkTurnover() {
        //获取当前园区第三方id
        TenantRespDTO tenant = tenantApi.getTenantById(TenantContextHolder.getTenantId()).getCheckedData();
        if (ObjectUtil.isNull(tenant) || ObjectUtil.isNull(tenant.getThirdId())
                || !TenantTypeEnum.PARK.getValue().equals(tenant.getType())) {
            log.error("运营驾驶舱(园区侧)-获取房源流转信息，当前租户无效，不处理！租户id:[{}]", TenantContextHolder.getTenantId());
            throw exception("房源流转-获取当前租户第三方id失败！");
        }
        String thirdId = tenant.getThirdId();
        //获取当前年
        int year = LocalDate.now().getYear();
        String thisYear = year + "年";
        String lastYear = (year - 1) + "年";
        //响应数据预处理
        OperationalParkTurnoverRespVO respVO = OperationalParkTurnoverRespVO.of(lastYear, thisYear);
        //查询
        TurnoverRateRespBO turnoverRate = flyRiseCockpitUtils.getTurnoverRate(year, thirdId);
        if (ObjectUtil.isNotNull(turnoverRate) && CollUtil.isNotEmpty(turnoverRate.getData())) {
            TurnoverRateRespBO.TurnoverData turnoverData = turnoverRate.getData().get(0);
            //数据处理：将响应数据处理成小于1的比例小数
            //上年流转率
            Optional.ofNullable(turnoverData.getLastRate())
                    .ifPresent(data -> respVO.setLastRate(
                            NumberUtil.div(
                                    turnoverData.getLastRate(),
                                    100,
                                    4,
                                    RoundingMode.HALF_UP)
                    ));
            //本年流转率
            Optional.ofNullable(turnoverData.getCurrentRate())
                    .ifPresent(data -> respVO.setCurrentRate(
                            NumberUtil.div(
                                    turnoverData.getCurrentRate(),
                                    100,
                                    4,
                                    RoundingMode.HALF_UP)
                    ));
            //本年平均计租率
            Optional.ofNullable(turnoverData.getAverageRentedAreaRate())
                    .ifPresent(data -> respVO.setAverageRentedAreaRate(
                            NumberUtil.div(
                                    turnoverData.getAverageRentedAreaRate(),
                                    100,
                                    4,
                                    RoundingMode.HALF_UP)
                    ));
            //本年出租率
            Optional.ofNullable(turnoverData.getRentedAreaRate())
                    .ifPresent(data -> respVO.setRentedAreaRate(
                            NumberUtil.div(
                                    turnoverData.getRentedAreaRate(),
                                    100,
                                    4,
                                    RoundingMode.HALF_UP)
                    ));
            //空置面积
            Optional.ofNullable(turnoverData.getEmptyArea())
                    .ifPresent(respVO::setEmptyArea);
            //本年计租均价
            Optional.ofNullable(turnoverData.getAveragePrice())
                    .ifPresent(respVO::setAveragePrice);
        }
        return respVO;
    }
}
