package com.sn.platform.module.risk.controller.api.inspectproject;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.risk.api.inspectproject.InspectProjectApi;
import com.sn.platform.module.risk.api.inspectproject.dto.InspectProjectRateReqDTO;
import com.sn.platform.module.risk.api.inspectproject.dto.InspectProjectRateRespDTO;
import com.sn.platform.module.risk.dal.dataobject.inspectplan.InspectPlanDO;
import com.sn.platform.module.risk.dal.dataobject.inspectrecordprojectbind.InspectRecordProjectBindDO;
import com.sn.platform.module.risk.service.inspectplan.InspectPlanService;
import com.sn.platform.module.risk.service.inspectrecordprojectbind.InspectRecordProjectBindService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.ObjectUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * <h1>安全检查项目 API 实现类</h1>
 *
 * @author laona
 * @since 2023/12/4
 */
@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
@Slf4j
public class InspectProjectApiImpl implements InspectProjectApi {
    
    @Resource
    private InspectPlanService planService;
    @Resource
    private InspectRecordProjectBindService recordProjectBindService;
    
    @Override
    public CommonResult<InspectProjectRateRespDTO> countInspectRecordRate(InspectProjectRateReqDTO reqDTO) {
        InspectProjectRateRespDTO result = InspectProjectRateRespDTO.defaultDTO();
        if (ObjectUtil.hasEmpty(reqDTO, reqDTO.getCreateTime(), reqDTO.getCreateTime()[0], reqDTO.getCreateTime()[1])) {
            if (log.isDebugEnabled()) {
                log.warn("请求错误: [{}]", JSONObject.toJSON(reqDTO));
            }
            return success(result);
        }
        // 统计今天数量
        List<InspectRecordProjectBindDO> bindDOS = recordProjectBindService.list(
                Wrappers.<InspectRecordProjectBindDO>lambdaQuery()
                        .between(InspectRecordProjectBindDO::getCreateTime, reqDTO.getCreateTime()[0], reqDTO.getCreateTime()[1])
        );
        if (CollUtil.isEmpty(bindDOS)) {
            return success(result);
        }
        long failureCnt = bindDOS.stream()
                .map(InspectRecordProjectBindDO::getInspectResult)
                .filter(r -> ObjectUtils.nullSafeEquals(r, 0))
                .count();
        long total = CollectionUtil.size(bindDOS);
        // 平均隐患率=不合格检查数/检查项目总数
        result.setProjectRate(
                BigDecimal.valueOf(failureCnt)
                        .divide(BigDecimal.valueOf(total), 4, RoundingMode.HALF_UP)
        );
        // 统计昨天
        List<InspectRecordProjectBindDO> yesterdayPlanBindDOS = recordProjectBindService.list(
                Wrappers.<InspectRecordProjectBindDO>lambdaQuery()
                        .between(InspectRecordProjectBindDO::getCreateTime,
                                reqDTO.getCreateTime()[0].plusDays(-1), reqDTO.getCreateTime()[1].plusDays(-1))
        );
        if (CollUtil.isEmpty(yesterdayPlanBindDOS)) {
            return success(result);
        }
        long yesterdayFailureCnt = yesterdayPlanBindDOS
                .stream()
                .map(InspectRecordProjectBindDO::getInspectResult)
                .filter(r -> ObjectUtils.nullSafeEquals(r, 0))
                .count();
        // 环比 =（本期数－上期数）／上期数 * 100
        result.setRingRate(
                BigDecimal.valueOf(failureCnt)
                        .subtract(BigDecimal.valueOf(yesterdayFailureCnt))
                        .multiply(BigDecimal.valueOf(100))
                        .divide(BigDecimal.valueOf(yesterdayFailureCnt), 2, RoundingMode.HALF_UP)
        );
        return success(result);
    }
    
    /**
     * 通过安全检查计划ID获取绑定关系
     * 检查结果在绑定关系中
     * @param planIds 检查计划ID
     * @return 绑定关系
     */
    private List<InspectRecordProjectBindDO> getBindDOSByPlanId(Collection<Long> planIds) {
        return recordProjectBindService.list(
                Wrappers.<InspectRecordProjectBindDO>lambdaQuery()
                        .in(InspectRecordProjectBindDO::getPlanId, planIds)
        );
    }
    
    /**
     * 根据时间获取所有检查计划
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return 检查计划
     */
    private List<InspectPlanDO> getAllPlanDOS(LocalDateTime startTime, LocalDateTime endTime) {
        return planService.list(
                Wrappers.<InspectPlanDO>lambdaQuery()
                        .between(InspectPlanDO::getCreateTime, startTime, endTime));
    }
}
