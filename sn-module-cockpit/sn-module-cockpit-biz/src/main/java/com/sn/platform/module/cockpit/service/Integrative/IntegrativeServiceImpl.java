package com.sn.platform.module.cockpit.service.Integrative;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.Month;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.util.date.DateUtils;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.cockpit.controller.admin.integrative.vo.resp.*;
import com.sn.platform.module.cockpit.util.FlyRiseCockpitUtils;
import com.sn.platform.module.cockpit.util.bo.*;
import com.sn.platform.module.system.api.tenant.TenantApi;
import com.sn.platform.module.system.api.tenant.dto.TenantRespDTO;
import com.sn.platform.module.system.enums.tenant.TenantTypeEnum;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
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
        //TODO：创新型中小企业数、专精特新小巨人企业数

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
        return respVO;
    }

    @Override
    public IntegrativeGroupContractRespVO getSigningContract() {
        List<String[]> dateList = generateDateList();
        IntegrativeGroupContractRespVO respVO = IntegrativeGroupContractRespVO.of();
        //统一使用BigDecimal接收
        List<Integer> completedList = new ArrayList<>();
        List<Integer> totalList = new ArrayList<>();
        dateList.forEach(
                date -> {
                    //请求
                    SigningContractRespBO signing = flyRiseCockpitUtils.getSigningContract(date[0], date[1]);
                    if (ObjectUtil.isNotNull(signing) || ObjectUtil.isNotNull(signing.getData())){
                        SigningContractRespBO.SigningContractData data = signing.getData().get(0);
                        completedList.add(data.getContratCount());
                        totalList.add(data.getPlanContractCount());
                    }
                }
        );
        int completed = completedList.stream().mapToInt(Integer::intValue).sum();
        int total = totalList.stream().mapToInt(Integer::intValue).sum();
        respVO.setCompleted(completed);
        respVO.setUncompleted(total - completed);
        respVO.setTotal(total);
        respVO.setData(completedList);
        return respVO;
    }

    @Override
    public IntegrativeGroupContractRespVO getLeaseContract() {
        List<String[]> dateList = generateDateList();
        IntegrativeGroupContractRespVO respVO = IntegrativeGroupContractRespVO.of();
        List<Integer> completedList = new ArrayList<>();
        List<Integer> totalList = new ArrayList<>();
        dateList.forEach(
                date -> {
                    //请求
                    LeaseAndSaleContractRespBO lease = flyRiseCockpitUtils.getLeaseContract(date[0], date[1]);
                    if (ObjectUtil.isNotNull(lease) || ObjectUtil.isNotNull(lease.getData())){
                        LeaseAndSaleContractRespBO.LeaseContractData data = lease.getData().get(0);
                        completedList.add(data.getContractAmount());
                        totalList.add(data.getPlanContractAmount());
                    }
                }
        );
        int completed = completedList.stream().mapToInt(Integer::intValue).sum();
        int total = totalList.stream().mapToInt(Integer::intValue).sum();
        respVO.setCompleted(completed);
        respVO.setUncompleted(total - completed);
        respVO.setTotal(total);
        respVO.setData(completedList);
        return respVO;
    }

    @Override
    public IntegrativeGroupContractRespVO getSaleContract() {
        List<String[]> dateList = generateDateList();
        IntegrativeGroupContractRespVO respVO = IntegrativeGroupContractRespVO.of();
        List<Integer> completedList = new ArrayList<>();
        List<Integer> totalList = new ArrayList<>();
        dateList.forEach(
                date -> {
                    //请求
                    LeaseAndSaleContractRespBO lease = flyRiseCockpitUtils.getSaleContract(date[0], date[1]);
                    if (ObjectUtil.isNotNull(lease) || ObjectUtil.isNotNull(lease.getData())){
                        LeaseAndSaleContractRespBO.LeaseContractData data = lease.getData().get(0);
                        Integer completed = Optional.ofNullable(data.getContractAmount()).orElse(0);
                        completedList.add(completed);
                        Integer total = Optional.ofNullable(data.getPlanContractAmount()).orElse(0);
                        totalList.add(total);
                    }
                }
        );
        int completedSum = completedList.stream().mapToInt(Integer::intValue).sum();
        int totalSum = totalList.stream().mapToInt(Integer::intValue).sum();
        respVO.setCompleted(completedSum);
        respVO.setUncompleted(totalSum - completedSum);
        respVO.setTotal(totalSum);
        respVO.setData(completedList);
        return respVO;
    }

    @Override
    public IntegrativeGroupPropertyRespVO getPropertyInformation() {
        //TODO: 待补充业务细节
        //每个租户需要单独查一次
        //查出当前园区租户信息->获取第三方id
        //使用第三方id查相关信息
        return null;
    }

    @Override
    public IntegrativeGroupEngineeringRespVO getGroupEngineer(String tenantId) {
        //TODO： 待补充业务细节
        //没有入参则默认查集团全部数值
        //根据入参查单一园区信息
        //根据租户id查租户信息，判断类型是否是园区类型，获取到第三方id
        //使用第三方id查相关信息
        return null;
    }

    @Override
    public List<IntegrativeGroupLandRespVO> getGroupLand(String tenantId) {
        //TODO: 待补充业务细节
        List<IntegrativeGroupLandRespVO> respList = new ArrayList<>();
        String thirdId = null;
        //没有入参则默认查集团全部数值
        if (ObjectUtil.isNotNull(tenantId)){
            //获取园区第三方id
            //根据租户id查租户信息，判断类型是否是园区类型，获取到第三方id
            TenantRespDTO tenantRespDTO = tenantApi.getTenantById(TenantContextHolder.getTenantId()).getCheckedData();
            if (ObjectUtil.isNotNull(tenantRespDTO) || TenantTypeEnum.PARK.getValue().equals(tenantRespDTO.getType())){
                thirdId = tenantRespDTO.getThirdId();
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
