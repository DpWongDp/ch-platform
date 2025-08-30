package com.sn.platform.module.rule.compoents;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.BooleanUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleTriggerVO;
import com.sn.platform.module.rule.enums.TriggerValueTypeEnum;
import com.sn.platform.module.rule.solt.CustomContext;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static com.sn.platform.module.rule.util.ExpressUtils.overThresholds;

/**
 * <h1>匹配任意条件组件</h1>
 * @author laona
 * @since 2024-10-10
 */
@Slf4j
@LiteflowComponent(value = "matchAny", name = "匹配任意CMP")
public class MatchAnyComponent extends NodeComponent {

    @Override
    public void process() throws Exception {
        CustomContext context = this.getContextBean(CustomContext.class);
        List<RuleTriggerVO> triggerVOList = context.getTriggerVOList();
        String traceId = context.getTraceId(); // 从Context获取TraceId

        log.info("[TRACE-{}] [MatchAnyComponent] 开始任意匹配检查: ruleId={}", traceId, context.getId());

        if (CollectionUtil.isEmpty(triggerVOList)) {
            log.warn("[TRACE-{}] [MatchAnyComponent] 触发条件列表为空，流程结束", traceId);
            ending();
            log.warn("[MatchAnyComponent] triggerVOList is empty, ruleInfoId: [{}]", context.getId());
            return;
        }

        // 获取上报消息体
        Map<String, Object> payload = this.getRequestData();
        log.info("[TRACE-{}] [MatchAnyComponent] 消息载荷字段: {}", traceId, payload.keySet());
        log.info("[TRACE-{}] [MatchAnyComponent] 需要检查的条件数量: {}", traceId, triggerVOList.size());

        // 超过阈值结果
        List<RuleTriggerVO> matchTriggerList = new ArrayList<>();
        // 未超过阈值结果
        List<RuleTriggerVO> mismatchTriggerList = new ArrayList<>();

        log.info("[TRACE-{}] [MatchAnyComponent] 开始逐一检查条件", traceId);

        for (int i = 0; i < triggerVOList.size(); i++) {
            RuleTriggerVO triggerVO = triggerVOList.get(i);
            if (!payload.containsKey(triggerVO.getCode())) {
                log.info("[TRACE-{}] [MatchAnyComponent] 条件[{}/{}]: code={} 不存在于消息中，跳过",
                        traceId, i + 1, triggerVOList.size(), triggerVO.getCode());
                continue;
            }

            String value = MapUtil.getStr(payload, triggerVO.getCode());
            String thresholdValue = String.valueOf(triggerVO.getThreshold());

            log.info("[TRACE-{}] [MatchAnyComponent] 检查条件[{}/{}]: code={}, name={}, type={}, 实际值={}, 阈值={}, 操作符={}",
                    traceId, i + 1, triggerVOList.size(), triggerVO.getCode(), triggerVO.getName(),
                    triggerVO.getType(), value, thresholdValue, triggerVO.getSymbol());

            // 实时上报值
            triggerVO.setValue(value);
            boolean conditionResult = false;

            if (StrUtil.equals(TriggerValueTypeEnum.number.getId(), triggerVO.getType())) {
                // 数值类型
                conditionResult = overThresholds(value, thresholdValue, triggerVO.getSymbol());
                log.info("[TRACE-{}] [MatchAnyComponent] 数值型条件判断结果: {}", traceId, conditionResult);
                if (conditionResult) {
                    matchTriggerList.add(triggerVO);
                    log.info("[TRACE-{}] [MatchAnyComponent] 条件匹配成功，加入匹配列表", traceId);
                } else if (context.getAutoCancel()) {
                    // for cancel alarm
                    mismatchTriggerList.add(triggerVO);
                    log.info("[TRACE-{}] [MatchAnyComponent] 条件不匹配，自动消警模式下加入不匹配列表", traceId);
                }
            } else if (StrUtil.equals(TriggerValueTypeEnum.bool.getId(), triggerVO.getType())){
                // bool 类型
                boolean destination = BooleanUtil.toBoolean(thresholdValue);
                boolean target = BooleanUtil.toBooleanObject(String.valueOf(value));
                conditionResult = (destination == target);
                log.info("[TRACE-{}] [MatchAnyComponent] 布尔型条件判断结果: target={}, destination={}, result={}",
                        traceId, target, destination, conditionResult);
                if (conditionResult) {
                    matchTriggerList.add(triggerVO);
                    log.info("[TRACE-{}] [MatchAnyComponent] 条件匹配成功，加入匹配列表", traceId);
                } else if (context.getAutoCancel()) {
                    // for cancel alarm
                    mismatchTriggerList.add(triggerVO);
                    log.info("[TRACE-{}] [MatchAnyComponent] 条件不匹配，自动消警模式下加入不匹配列表", traceId);
                }
            } else if (StrUtil.equals(TriggerValueTypeEnum.string.getId(), triggerVO.getType())) {
                // 2025年4月9日: 支持字符串格式（当前类型只支持 == ）
                String destination = StrUtil.toStringOrNull(thresholdValue);
                String target = StrUtil.toStringOrNull(value);
                conditionResult = StrUtil.equals(target, destination);
                log.info("[TRACE-{}] [MatchAnyComponent] 字符串型条件判断结果: target='{}', destination='{}', result={}",
                        traceId, target, destination, conditionResult);
                if (conditionResult) {
                    matchTriggerList.add(triggerVO);
                    log.info("[TRACE-{}] [MatchAnyComponent] 条件匹配成功，加入匹配列表", traceId);
                } else if (context.getAutoCancel()) {
                    // for cancel alarm
                    mismatchTriggerList.add(triggerVO);
                    log.info("[TRACE-{}] [MatchAnyComponent] 条件不匹配，自动消警模式下加入不匹配列表", traceId);
                }
            } else {
                // unknown
                log.error("[TRACE-{}] [MatchAnyComponent] 不支持的条件类型: type={}, 详情: {}",
                        traceId, triggerVO.getType(), JSONUtil.toJsonStr(triggerVO));
                log.warn("[MatchAnyComponent] 当前规则类型不匹配: [{}], 详细见 TriggerValueTypeEnum", JSONUtil.toJsonStr(triggerVO));
                return;
            }
        }

        log.info("[TRACE-{}] [MatchAnyComponent] 任意匹配检查完成: 匹配条件数={}, 不匹配条件数={}",
                traceId, matchTriggerList.size(), mismatchTriggerList.size());

        if (CollectionUtil.isEmpty(mismatchTriggerList) && CollectionUtil.isEmpty(matchTriggerList)) {
            // 处理结果没有一个符合，则不需要继续进行处理
            log.warn("[TRACE-{}] [MatchAnyComponent] 没有任何匹配结果，流程结束", traceId);
            ending();
            log.warn("[MatchAnyComponent] mismatchTriggerList and matchTriggerList are empty");
            return;
        }

        // 有一个匹配成功，则可以生成告警信息
        if (CollectionUtil.isNotEmpty(matchTriggerList)) {
            mismatchTriggerList.clear();
            context.setMatchTriggerVOList(matchTriggerList);
            log.info("[TRACE-{}] [MatchAnyComponent] 设置匹配结果，继续告警流程", traceId);
            return;
        }

        // 都匹配失败，并且设置了消警，则生成消警信息
        if (context.getAutoCancel() && CollectionUtil.isNotEmpty(mismatchTriggerList)) {
            matchTriggerList.clear();
            context.setMismatchTriggerVOList(mismatchTriggerList);
            log.info("[TRACE-{}] [MatchAnyComponent] 设置不匹配结果，继续消警流程", traceId);
            return;
        }

    }

    private void ending() {
        this.setIsEnd(true);
    }
}
