package com.sn.platform.module.risk.controller.api.casualphoto;

import cn.hutool.core.collection.CollUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.api.casualphoto.CasualPhotoApi;
import com.sn.platform.module.risk.api.casualphoto.dto.CasualPhotoCntReqDTO;
import com.sn.platform.module.risk.api.casualphoto.dto.CasualPhotoCntRespDTO;
import com.sn.platform.module.risk.api.casualphoto.dto.CasualPhotoRespDTO;
import com.sn.platform.module.risk.convert.casualphoto.CasualPhotoConvert;
import com.sn.platform.module.risk.dal.dataobject.casualphoto.CasualPhotoDO;
import com.sn.platform.module.risk.enums.casualphoto.CasualPhotoStateEnum;
import com.sn.platform.module.risk.service.casualphoto.CasualPhotoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.ObjectUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.function.Predicate;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * <h1>安全随手拍 RPC 实现类</h1>
 * @author laona
 * @since 2023/12/5
 */
@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
@Slf4j
public class CasualPhotoApiImpl implements CasualPhotoApi {
    
    @Resource
    private CasualPhotoService casualPhotoService;
    
    @Override
    public CommonResult<CasualPhotoCntRespDTO> countCasualPhoto(CasualPhotoCntReqDTO reqDTO) {
        // 当天数据
        List<CasualPhotoDO> todayCasualPhotoList = getCasualPhotoListByTime(
                reqDTO.getCreateTime()[0], reqDTO.getCreateTime()[1]
        );
        CasualPhotoCntRespDTO result = CasualPhotoCntRespDTO.defaultCasualPhotoRespDTO();
        // 昨天数据
        List<CasualPhotoDO> yesterdayCasualPhotoList = getCasualPhotoListByTime(
                reqDTO.getCreateTime()[0].plusDays(-1), reqDTO.getCreateTime()[1].plusDays(-1)
        );
        if (CollUtil.isEmpty(todayCasualPhotoList)) {
            // 昨天不为空，-100
            if (CollUtil.isNotEmpty(yesterdayCasualPhotoList)) {
                result.setDayRingRate(BigDecimal.valueOf(-100));
            }
            return success(result);
        }
        result.setTotal(todayCasualPhotoList.size());
        // 审核通过的未整改完成都是处理中。则审核未通过(即不是随手拍隐患事件) + 整改完成的都是已经完成的数据
        Predicate<Integer> isFinishedCondition = state -> ObjectUtils.nullSafeEquals(state, CasualPhotoStateEnum.SUCCESS_ACCEPTED.getCode())
                || ObjectUtils.nullSafeEquals(state, CasualPhotoStateEnum.NO_VULNERABILITY.getCode());
        // 处理完成数量
        long finished = todayCasualPhotoList
                .stream()
                .map(CasualPhotoDO::getState)
                .filter(isFinishedCondition)
                .count();
        // 处理中数量
        result.setHanding((int) (result.getTotal() - finished));
        if (CollUtil.isEmpty(yesterdayCasualPhotoList)) {
            // 昨天没有数据，当天有数据，100
            result.setDayRingRate(BigDecimal.valueOf(100));
            // return success(result);
        }
        long yesterdayTotal = yesterdayCasualPhotoList.size();
        if (0 != yesterdayTotal) {
            long yesterdayFinished = yesterdayCasualPhotoList
                    .stream()
                    .map(CasualPhotoDO::getState)
                    .filter(isFinishedCondition)
                    .count();
            long yesterdayHanding = yesterdayTotal - yesterdayFinished;
            // (随手拍数量) 环比增长率 =（本期数－上期数）／上期数 ×100%
            result.setDayRingRate(
                    BigDecimal.valueOf(result.getTotal())
                            .subtract(BigDecimal.valueOf(yesterdayTotal))
                            .multiply(BigDecimal.valueOf(100))
                            .divide(BigDecimal.valueOf(yesterdayHanding), 2, RoundingMode.HALF_UP)
            );
        }
        // 完成率
        result.setFinishedRate(
                BigDecimal.valueOf(finished)
                        .multiply(BigDecimal.valueOf(100))
                        .divide(BigDecimal.valueOf(result.getTotal()), 2, RoundingMode.HALF_UP)
        );
        return success(result);
    }
    
    @Override
    public CommonResult<CasualPhotoRespDTO> getCasualPhoto(Long id) {
        CasualPhotoDO casualPhoto = casualPhotoService.getCasualPhoto(id);
        CasualPhotoRespDTO respDTO = CasualPhotoConvert.INSTANCE.convert2(casualPhoto);
        return success(respDTO);
    }
    
    /**
     * 获取指定时间的数据列表
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return 随手拍数据
     */
    private List<CasualPhotoDO> getCasualPhotoListByTime(LocalDateTime startTime, LocalDateTime endTime) {
        LocalDateTime[] dateTimes = {startTime, endTime};
        return casualPhotoService.getMapper()
                .selectList(new LambdaQueryWrapperX<CasualPhotoDO>()
                        .betweenIfPresent(CasualPhotoDO::getCreateTime, dateTimes));
    }
}
