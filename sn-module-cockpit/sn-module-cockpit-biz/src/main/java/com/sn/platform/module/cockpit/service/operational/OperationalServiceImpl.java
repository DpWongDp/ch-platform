package com.sn.platform.module.cockpit.service.operational;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.cockpit.controller.admin.operational.vo.resp.OperationalGroupLeaseOrSaleRespVO;
import com.sn.platform.module.cockpit.controller.admin.operational.vo.resp.OperationalGroupSigningRespVO;
import com.sn.platform.module.cockpit.util.FlyRiseCockpitUtils;
import com.sn.platform.module.cockpit.util.bo.LeaseAndSaleContractRespBO;
import com.sn.platform.module.cockpit.util.bo.SigningContractRespBO;
import com.sn.platform.module.system.api.tenant.TenantApi;
import com.sn.platform.module.system.api.tenant.dto.TenantSimpleRespDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 运营驾驶舱接口实现类
 * @date 2024/11/26
 */
@Service
@Slf4j
public class OperationalServiceImpl implements OperationalService{

    @Resource
    private TenantApi tenantApi;

    @Resource
    private FlyRiseCockpitUtils flyRiseCockpitUtils;

    @Override
    public OperationalGroupSigningRespVO getGroupSigning(String startTime,String endTime) {
        //获取园区列表
        List<TenantSimpleRespDTO> parkList = tenantApi.getParkList(TenantContextHolder.getTenantId()).getCheckedData();
        if (CollUtil.isEmpty(parkList)){
            log.error("运营驾驶舱(集团侧)-获取各租户招商签约指标详情,当前租户不存在有效园区！租户id:[{}]",TenantContextHolder.getTenantId());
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
                    if (ObjectUtil.isNotNull(signingContract) && CollUtil.isNotEmpty(signingContract.getData())){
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
        if (respVO.getCompletedTotal() == 0){
            respVO.setTotalRate(BigDecimal.ZERO);
        }else {
            respVO.setTotalRate(NumberUtil.div(respVO.getCompletedTotal(),respVO.getIndicatorTotal()));
        }
        return respVO;
    }

    @Override
    public OperationalGroupLeaseOrSaleRespVO getGroupLease(String startTime, String endTime) {
        //获取园区列表
        List<TenantSimpleRespDTO> parkList = tenantApi.getParkList(TenantContextHolder.getTenantId()).getCheckedData();
        if (CollUtil.isEmpty(parkList)){
            log.error("运营驾驶舱(集团侧)-获取各租户租赁合同指标详情,当前租户不存在有效园区！租户id:[{}]",TenantContextHolder.getTenantId());
            return null;
        }
        List<OperationalGroupLeaseOrSaleRespVO.LeaseOrSaleData> dataList = new ArrayList<>();
        parkList.forEach(
                park -> {
                    OperationalGroupLeaseOrSaleRespVO.LeaseOrSaleData tenantLease = OperationalGroupLeaseOrSaleRespVO
                            .getData(park.getName());
                    LeaseAndSaleContractRespBO leaseContract = flyRiseCockpitUtils.getLeaseContract(
                            startTime,
                            endTime,
                            park.getThirdId()
                    );
                    if (ObjectUtil.isNotNull(leaseContract) && CollUtil.isNotEmpty(leaseContract.getData())){
                        LeaseAndSaleContractRespBO.LeaseContractData lease = leaseContract.getData().get(0);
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
        if (NumberUtil.equals(respVO.getIndicatorTotal(),BigDecimal.ZERO)){
            respVO.setTotalRate(BigDecimal.ZERO);
        }else {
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
        if (CollUtil.isEmpty(parkList)){
            log.error("运营驾驶舱(集团侧)-获取各租户销售合同指标详情,当前租户不存在有效园区！租户id:[{}]",TenantContextHolder.getTenantId());
            return null;
        }
        List<OperationalGroupLeaseOrSaleRespVO.LeaseOrSaleData> dataList = new ArrayList<>();
        parkList.forEach(
                park -> {
                    OperationalGroupLeaseOrSaleRespVO.LeaseOrSaleData tenantLease = OperationalGroupLeaseOrSaleRespVO
                            .getData(park.getName());
                    LeaseAndSaleContractRespBO leaseContract = flyRiseCockpitUtils.getSaleContract(
                            startTime,
                            endTime,
                            park.getThirdId()
                    );
                    if (ObjectUtil.isNotNull(leaseContract) && CollUtil.isNotEmpty(leaseContract.getData())){
                        LeaseAndSaleContractRespBO.LeaseContractData lease = leaseContract.getData().get(0);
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
        if (NumberUtil.equals(respVO.getIndicatorTotal(),BigDecimal.ZERO)){
            respVO.setTotalRate(BigDecimal.ZERO);
        }else {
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
}
