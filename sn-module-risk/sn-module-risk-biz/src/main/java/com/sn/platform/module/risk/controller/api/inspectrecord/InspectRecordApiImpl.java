package com.sn.platform.module.risk.controller.api.inspectrecord;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.risk.api.inspectrecord.InspectRecordApi;
import com.sn.platform.module.risk.api.inspectrecord.dto.*;
import com.sn.platform.module.risk.controller.admin.inspectrecord.vo.InspectRecordExportReqVO;
import com.sn.platform.module.risk.convert.inspectrecord.InspectRecordConvert;
import com.sn.platform.module.risk.dal.dataobject.inspectrecord.InspectRecordDO;
import com.sn.platform.module.risk.dal.dataobject.inspectrecordprojectbind.InspectRecordProjectBindDO;
import com.sn.platform.module.risk.enums.inspectrecord.InspectRecordResultEnum;
import com.sn.platform.module.risk.enums.inspectrecord.RecordInspectState;
import com.sn.platform.module.risk.service.inspectrecord.InspectRecordService;
import com.sn.platform.module.risk.service.inspectrecordprojectbind.InspectRecordProjectBindService;
import com.sn.platform.module.risk.util.LocalDateTimeUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.ObjectUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * <h1>RPC 远程调用接口实现类</h1>
 *
 * @author laona
 * @since 2023/12/4
 */
@RestController
@Validated
@Slf4j
public class InspectRecordApiImpl implements InspectRecordApi {
    
    @Resource
    private InspectRecordService inspectRecordService;
    @Resource
    private InspectRecordProjectBindService recordProjectBindService;
    
    @Override
    public CommonResult<InspectRecordTaskRespDTO> countInspectRecord(InspectRecordTaskReqDTO reqDTO) {
        List<InspectRecordDO> resultList = getInspectRecordByTime(
                reqDTO.getCreateTime()[0], reqDTO.getCreateTime()[1]
        );
        // 创建默认结果，都是 0
        InspectRecordTaskRespDTO result = InspectRecordTaskRespDTO.defaultInspectRecordTaskRespDTO();
        Optional.ofNullable(resultList)
                .ifPresent(list -> {
                    long uncheckedCount = list.stream()
                            .map(InspectRecordDO::getInspectState)
                            .filter(state -> ObjectUtils.nullSafeEquals(state, RecordInspectState.UNCHECK))
                            .count();
                    result.setTotal((long) list.size());
                    result.setUnchecked(uncheckedCount);
                    result.setChecked(list.size() - uncheckedCount);
                });
        return success(result);
    }
    
    @Override
    public CommonResult<InspectRecordQuestionRateRespDTO> countRecordQuestionRate(InspectRecordQuestionRateReqDTO reqDTO) {
        // 今天安全检查记录数据
        List<InspectRecordDO> todayList = getInspectRecordByTime(
                reqDTO.getCreateTime()[0], reqDTO.getCreateTime()[1]
        );
        LocalDateTime[] yesterday = LocalDateTimeUtils.yesterday();
        // 昨天安全检查记录数据
        List<InspectRecordDO> yesterdayList = getInspectRecordByTime(
                yesterday[0], yesterday[1]
        );
        // 今天安全检查项目数
        List<InspectRecordProjectBindDO> todayRecords = getInspectRecordAndProjectBinding(todayList);
        // 昨天安全检查项目数
        List<InspectRecordProjectBindDO> yesterdayRecords = getInspectRecordAndProjectBinding(yesterdayList);
        
        // 返回结果
        InspectRecordQuestionRateRespDTO result = InspectRecordQuestionRateRespDTO
                .defaultInspectRecordQuestionRateRespDTO();
        long todayUnqualifiedCount = todayRecords
                .stream()
                .map(InspectRecordProjectBindDO::getInspectResult)
                .filter(Objects::nonNull)
                .filter(ir -> InspectRecordResultEnum.UNQUALIFIED.ordinal() == ir)
                .count();
        // 2024年3月28日： 日环比=（今日问题率-昨日问题率）/昨日问题率
        if (CollUtil.isEmpty(todayRecords)) {
            // 当日平均检查率为 0
            result.setQuestionRate(BigDecimal.ZERO);
            // 今天数据为空，昨天不为空，则日环比为 100%
            if (CollUtil.isNotEmpty(yesterdayRecords)) {
                result.setRingRate(new BigDecimal(-100));
            } else {
                result.setRingRate(BigDecimal.ZERO);
            }
        } else {
            // 当天数据不为空，则计算问题率
            result.setQuestionRate(
                    BigDecimal.valueOf(todayUnqualifiedCount)
                            .multiply(BigDecimal.valueOf(100))
                            .divide(BigDecimal.valueOf(todayRecords.size()), 2, RoundingMode.HALF_UP)
            );
            // 昨天为空，今天数据不为空，则日环比为 100%
            if (CollUtil.isNotEmpty(yesterdayRecords)) {
                // 2024年3月28日：日环比为检查项目不合格的环比数量
                long yesterdayUnqualifiedCount = yesterdayRecords.stream()
                        .map(InspectRecordProjectBindDO::getInspectResult)
                        .filter(ir -> ObjUtil.isNotNull(ir) && InspectRecordResultEnum.UNQUALIFIED.ordinal() == ir)
                        .count();
                BigDecimal yesterdayQuestionRate = BigDecimal.valueOf(yesterdayUnqualifiedCount)
                        .multiply(BigDecimal.valueOf(100))
                        .divide(BigDecimal.valueOf(yesterdayRecords.size()), 2, RoundingMode.HALF_UP);
                result.setRingRate(
                        result.getQuestionRate()
                                .subtract(yesterdayQuestionRate)
                                .multiply(BigDecimal.valueOf(100))
                                .divide(yesterdayQuestionRate, 2, RoundingMode.HALF_UP)
                );
            } else {
                // 昨天没有，今天有，则环比为 100%
                result.setRingRate(BigDecimal.valueOf(100));
            }
        }
        return success(result);
    }
    
    @Override
    public CommonResult<InspectRecordRespDTO> getInspectRecord(Long id) {
        InspectRecordDO recordDO = inspectRecordService.getById(id);
        InspectRecordRespDTO respDTO = InspectRecordConvert.INSTANCE.convert2(recordDO);
        return success(respDTO);
    }
    
    /**
     * 从新的 InspectRecordProjectBindDO 获取数据列表
     */
    private List<InspectRecordProjectBindDO> getInspectRecordAndProjectBinding(List<InspectRecordDO> list) {
        if (CollUtil.isEmpty(list)) {
            return CollUtil.newArrayList();
        }
        // 2024年4月1日：绑定关系需要从 InspectPlanBindDO 改成 InspectRecordProjectBindDO
        Set<Long> inspectRecordIds = list.stream().map(InspectRecordDO::getId).collect(Collectors.toSet());
        return recordProjectBindService.list(
                Wrappers.<InspectRecordProjectBindDO>lambdaQuery()
                        .in(InspectRecordProjectBindDO::getInspectRecordId, inspectRecordIds)
        );
    }
    
    private List<InspectRecordDO> getInspectRecordByTime(LocalDateTime startTime, LocalDateTime endTime) {
        InspectRecordExportReqVO reqVO = new InspectRecordExportReqVO();
        reqVO.setCreateTime(new LocalDateTime[] {startTime, endTime});
        // 显示所有
        reqVO.setShowAll(false);
        return inspectRecordService.getInspectRecordList(reqVO);
    }
}
