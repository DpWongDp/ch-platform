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
 * <h1>匹配所有条件组件</h1>
 * @author laona
 * @since 2024-10-10
 */
@Slf4j
@LiteflowComponent(value = "matchAll", name = "匹配所有CMP")
public class MatchAllComponent extends NodeComponent {

    @Override
    public void process() throws Exception {
        CustomContext context = this.getContextBean(CustomContext.class);
        Map<String, Object> payload = this.getRequestData();
        String traceId = context.getTraceId(); // 从Context获取TraceId

        log.info("[TRACE-{}] [MatchAllComponent] 开始全匹配检查: ruleId={}", traceId, context.getId());

        List<RuleTriggerVO> triggerVOList = context.getTriggerVOList();
        if (CollectionUtil.isEmpty(triggerVOList)) {
            log.warn("[TRACE-{}] [MatchAllComponent] 触发条件列表为空，流程结束", traceId);
            ending();
            log.warn("[MatchAllComponent] triggerVOList is empty, ruleInfoId: [{}]", context.getId());
            return;
        }

        log.info("[TRACE-{}] [MatchAllComponent] 消息载荷字段: {}", traceId, payload.keySet());
        log.info("[TRACE-{}] [MatchAllComponent] 需要检查的条件数量: {}", traceId, triggerVOList.size());

        // **添加消息打印**
        log.info("[TRACE-{}] [MatchAllComponent] 处理消息: payload={}, 规则条件数量: {}",
                traceId, JSONUtil.toJsonStr(payload), CollectionUtil.size(context.getTriggerVOList()));

        // 超过阈值结果
        List<RuleTriggerVO> matchTriggerList = new ArrayList<>();
        // 未超过阈值结果
        List<RuleTriggerVO> mismatchTriggerList = new ArrayList<>();

        // **自动消警检查**
        if (context.getAutoCancel()) {
            List<RuleTriggerVO> missingFieldTriggers = triggerVOList.stream()
                    .filter(vo -> !payload.containsKey(vo.getCode()))
                    .toList();

            if (!missingFieldTriggers.isEmpty()) {
                log.info("[TRACE-{}] [MatchAllComponent] 自动消警模式: 发现{}个字段缺失的条件", traceId, missingFieldTriggers.size());
                missingFieldTriggers.forEach(trigger ->
                        log.info("[TRACE-{}] [MatchAllComponent] 缺失字段: code={}, name={}", traceId, trigger.getCode(), trigger.getName()));
                mismatchTriggerList.addAll(missingFieldTriggers);
            }
        }

        if (CollectionUtil.isNotEmpty(mismatchTriggerList)) {
            // 有自动消警 + 未达到阈值的数据结果时，后续只需要处理消警的数据即可
            log.info("[TRACE-{}] [MatchAllComponent] 存在不匹配条件，仅处理消警逻辑", traceId);
            return;
        }

        // 是否为 matchAll
        boolean matched = true;
        log.info("[TRACE-{}] [MatchAllComponent] 开始逐一检查所有条件", traceId);

        for (int i = 0; i < triggerVOList.size(); i++) {
            RuleTriggerVO triggerVO = triggerVOList.get(i);
            String value = MapUtil.getStr(payload, triggerVO.getCode());
            String thresholdValue = String.valueOf(triggerVO.getThreshold());

            log.info("[TRACE-{}] [MatchAllComponent] 检查条件[{}/{}]: code={}, name={}, type={}, 实际值={}, 阈值={}, 操作符={}",
                    traceId, i + 1, triggerVOList.size(), triggerVO.getCode(), triggerVO.getName(),
                    triggerVO.getType(), value, thresholdValue, triggerVO.getSymbol());

            // 实时上报值
            triggerVO.setValue(value);
            boolean conditionResult = false;

            if (StrUtil.equals(TriggerValueTypeEnum.number.getId(), triggerVO.getType())) {
                // 数值类型
                conditionResult = overThresholds(value, thresholdValue, triggerVO.getSymbol());
                log.info("[TRACE-{}] [MatchAllComponent] 数值型条件判断结果: {}", traceId, conditionResult);
                if (conditionResult && matched) {
                    matchTriggerList.add(triggerVO);
                    log.info("[TRACE-{}] [MatchAllComponent] 条件匹配成功，加入匹配列表", traceId);
                } else if (context.getAutoCancel()) {
                    matched = false;
                    // for cancel alarm
                    mismatchTriggerList.add(triggerVO);
                    log.info("[TRACE-{}] [MatchAllComponent] 条件不匹配，自动消警模式下加入不匹配列表", traceId);
                } else {
                    matched = false;
                    log.info("[TRACE-{}] [MatchAllComponent] 条件不匹配，全匹配失败", traceId);
                }
            } else if (StrUtil.equals(TriggerValueTypeEnum.bool.getId(), triggerVO.getType())) {
                // bool 类型
                boolean destination = BooleanUtil.toBoolean(thresholdValue);
                boolean target = BooleanUtil.toBooleanObject(String.valueOf(value));
                conditionResult = (destination == target);
                log.info("[TRACE-{}] [MatchAllComponent] 布尔型条件判断结果: target={}, destination={}, result={}",
                        traceId, target, destination, conditionResult);
                if (conditionResult && matched) {
                    matchTriggerList.add(triggerVO);
                    log.info("[TRACE-{}] [MatchAllComponent] 条件匹配成功，加入匹配列表", traceId);
                } else if (context.getAutoCancel()) {
                    // for cancel alarm
                    matched = false;
                    mismatchTriggerList.add(triggerVO);
                    log.info("[TRACE-{}] [MatchAllComponent] 条件不匹配，自动消警模式下加入不匹配列表", traceId);
                } else {
                    matched = false;
                    log.info("[TRACE-{}] [MatchAllComponent] 条件不匹配，全匹配失败", traceId);
                }
            } else if (StrUtil.equals(TriggerValueTypeEnum.string.getId(), triggerVO.getType())) {
                // 2025年4月9日: 支持字符串格式（当前类型只支持 == ）
                String destination = StrUtil.toStringOrNull(thresholdValue);
                String target = StrUtil.toStringOrNull(value);
                conditionResult = StrUtil.equals(target, destination);
                log.info("[TRACE-{}] [MatchAllComponent] 字符串型条件判断结果: target='{}', destination='{}', result={}",
                        traceId, target, destination, conditionResult);
                if (conditionResult && matched) {
                    matchTriggerList.add(triggerVO);
                    log.info("[TRACE-{}] [MatchAllComponent] 条件匹配成功，加入匹配列表", traceId);
                } else if (context.getAutoCancel()) {
                    matched = false;
                    // for cancel alarm
                    mismatchTriggerList.add(triggerVO);
                    log.info("[TRACE-{}] [MatchAllComponent] 条件不匹配，自动消警模式下加入不匹配列表", traceId);
                } else {
                    matched = false;
                    log.info("[TRACE-{}] [MatchAllComponent] 条件不匹配，全匹配失败", traceId);
                }
            } else {
                // unknown
                log.error("[TRACE-{}] [MatchAllComponent] 不支持的条件类型: type={}, 详情: {}",
                        traceId, triggerVO.getType(), JSONUtil.toJsonStr(triggerVO));
                log.warn("[MatchAllComponent] 当前规则类型不匹配: [{}], 详细见 TriggerValueTypeEnum", JSONUtil.toJsonStr(triggerVO));
                return;
            }
        }

        log.info("[TRACE-{}] [MatchAllComponent] 全匹配检查完成: 匹配条件数={}, 不匹配条件数={}, 最终匹配结果={}",
                traceId, matchTriggerList.size(), mismatchTriggerList.size(), matched);

        if (CollectionUtil.isEmpty(mismatchTriggerList) && CollectionUtil.isEmpty(matchTriggerList)) {
            // 处理结果没有一个符合，则不需要继续进行处理
            log.warn("[TRACE-{}] [MatchAllComponent] 没有任何匹配结果，流程结束", traceId);
            ending();
            log.warn("[MatchAllComponent] mismatchTriggerList and matchTriggerList are empty");
            return;
        }

        // 匹配只保留 matchTriggerList, 存在不匹配的只保留 mismatchTriggerList
        if (matched) {
            mismatchTriggerList.clear();
            context.setMatchTriggerVOList(matchTriggerList);
            log.info("[TRACE-{}] [MatchAllComponent] 设置匹配结果，继续告警流程", traceId);
        } else if (context.getAutoCancel()) {
            matchTriggerList.clear();
            context.setMismatchTriggerVOList(mismatchTriggerList);
            log.info("[TRACE-{}] [MatchAllComponent] 设置不匹配结果，继续消警流程", traceId);
        } else {
            // 没有成功，也没有失败
            matchTriggerList.clear();
            mismatchTriggerList.clear();
            context.setMatchTriggerVOList(null);
            context.setMismatchTriggerVOList(null);
            log.info("[TRACE-{}] [MatchAllComponent] 无匹配结果且无自动消警，流程结束", traceId);
            ending();
        }
    }

    private void ending() {
        this.setIsEnd(true);
    }
}
