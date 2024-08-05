package com.sn.platform.module.risk.event;

import cn.hutool.core.collection.CollectionUtil;
import com.sn.platform.module.ferry.enums.ferry.NetworkModeConstants;
import com.sn.platform.module.risk.dal.dataobject.vulnerabilityrecord.VulnerabilityRecordDO;
import com.sn.platform.module.risk.dal.mysql.vulnerabilityrecord.VulnerabilityRecordMapper;
import com.sn.platform.module.risk.enums.vulnerability.VulnerabilityRecordStateEnum;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.function.UnaryOperator;

/**
 * <h1>随手拍和安全检查计划数据过期任务处理</h1>
 * @author laona
 * @since 2024-06-12
 */
@Slf4j
@Component
@RequiredArgsConstructor
@ConditionalOnProperty(value = "network.mode", havingValue = NetworkModeConstants.LAN, matchIfMissing = true)
public class RiskRecordExpiredHandler {
    
    // 是否逾期(0否,1是)
    private static final Integer EXPIRED_STATE = 1;
    private final VulnerabilityRecordMapper recordMapper;
    
    /**
     * 隐患汇总逾期未整改数据处理
     */
    @XxlJob(value = "expiredVulnerabilityRecordHandler")
    @Transactional(
            rollbackFor = Exception.class,
            noRollbackFor = NullPointerException.class,
            propagation = Propagation.REQUIRED
    )
    @SuppressWarnings("unused")
    public void updateExpiredVulnerabilityRecordHandler() {
        // 预期未整改完成的数据
        List<VulnerabilityRecordDO> expiredList = recordMapper.selectExpiredList(getVulnerabilityRecordNotFinalStates());
        // 处理预期未整改数据
        expiredList.stream()
                .map(generateNewRecordOnlyWithExpiredState())
                .forEach(recordMapper::updateById);
    }
    
    /**
     * 新建一个仅有过期状态的隐患汇总实体数据
     */
    private static @NotNull UnaryOperator<VulnerabilityRecordDO> generateNewRecordOnlyWithExpiredState() {
        return record -> {
            VulnerabilityRecordDO updateRecord = new VulnerabilityRecordDO();
            updateRecord.setId(record.getId());
            updateRecord.setExpired(EXPIRED_STATE);
            return updateRecord;
        };
    }
    
    /**
     * 获取未完成的状态
     */
    Set<Integer> getVulnerabilityRecordNotFinalStates() {
        return CollectionUtil.newHashSet(
                VulnerabilityRecordStateEnum.REFORM_WAITING.getCode(),
                VulnerabilityRecordStateEnum.ACCEPT_WAITING.getCode(),
                VulnerabilityRecordStateEnum.REFORM_AGAIN.getCode(),
                VulnerabilityRecordStateEnum.REVIEW_NEED.getCode()
        );
    }
    
}
