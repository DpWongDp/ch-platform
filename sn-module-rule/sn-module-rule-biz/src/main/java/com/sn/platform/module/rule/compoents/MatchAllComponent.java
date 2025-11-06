package com.sn.platform.module.rule.compoents;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.BooleanUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleTriggerVO;
import com.sn.platform.module.rule.solt.CustomContext;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;
import lombok.extern.slf4j.Slf4j;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import static com.sn.platform.module.rule.util.ExpressUtils.overThresholds;

/**
 * 匹配所有条件组件
 * 改进：从Context中读取Redis合并后的完整设备数据进行规则匹配
 * 修复：将Object类型转换为String后再调用overThresholds方法
 *
 * @author laona
 * @since 2024-10-10
 */
@Slf4j
@LiteflowComponent(value = "matchAll", name = "匹配所有CMP")
public class MatchAllComponent extends NodeComponent {

    @Override
    public void process() throws Exception {
        CustomContext context = this.getContextBean(CustomContext.class);

        // 从Context中读取合并后的完整设备数据
        Map<String, Object> payload = context.getMergedPayload();

        // 如果Context中没有合并数据，则使用请求数据（兼容旧逻辑）
        if (MapUtil.isEmpty(payload)) {
            payload = this.getRequestData();
            log.warn("[MatchAllComponent] Context中无合并数据，使用请求数据");
        }

        log.info("[MatchAllComponent] 开始全匹配检查: ruleId={}", context.getId());

        List<RuleTriggerVO> triggerVOList = context.getTriggerVOList();
        if (CollectionUtil.isEmpty(triggerVOList)) {
            log.warn("[MatchAllComponent] 触发条件列表为空，流程结束");
            ending();
            return;
        }

        log.info("[MatchAllComponent] 消息载荷字段: {}", payload.keySet());
        log.info("[MatchAllComponent] 需要检查的条件数量: {}", triggerVOList.size());
        log.info("[MatchAllComponent] 处理消息: payload={}, 规则条件数量: {}",
                JSONUtil.toJsonStr(payload), CollectionUtil.size(triggerVOList));

        List<RuleTriggerVO> matchedTriggers = new ArrayList<>();
        List<RuleTriggerVO> unmatchedTriggers = new ArrayList<>();

        // 基于完整的合并数据进行匹配检查
        for (RuleTriggerVO trigger : triggerVOList) {
            String code = trigger.getCode();
            Object value = payload.get(code);

            if (value == null) {
                log.warn("[MatchAllComponent] 字段缺失: code={}, name={}", code, trigger.getName());
                unmatchedTriggers.add(trigger);
                continue;
            }

            boolean isMatch = checkTriggerMatch(trigger, value);

            if (isMatch) {
                log.info("[MatchAllComponent] 条件匹配: code={}, value={}, symbol={}, threshold={}",
                        code, value, trigger.getSymbol(), trigger.getThreshold());
                matchedTriggers.add(trigger);
            } else {
                log.info("[MatchAllComponent] 条件不匹配: code={}, value={}, symbol={}, threshold={}",
                        code, value, trigger.getSymbol(), trigger.getThreshold());
                unmatchedTriggers.add(trigger);
            }
        }

        boolean isAllMatched = CollectionUtil.isEmpty(unmatchedTriggers)
                && CollectionUtil.isNotEmpty(matchedTriggers);

        if (isAllMatched) {
            log.info("[MatchAllComponent] 全部条件匹配[{}/{}]，生成告警",
                    matchedTriggers.size(), triggerVOList.size());
            context.setMatchTriggerVOList(matchedTriggers);
            context.setMismatchTriggerVOList(new ArrayList<>());
        } else if (CollectionUtil.isNotEmpty(unmatchedTriggers) && isAutoCancelMode(context)) {
            log.info("[MatchAllComponent] 自动消警模式: 部分条件不匹配[{}/{}]，触发消警逻辑",
                    unmatchedTriggers.size(), triggerVOList.size());
            context.setMatchTriggerVOList(new ArrayList<>());
            context.setMismatchTriggerVOList(unmatchedTriggers);
        } else {
            log.info("[MatchAllComponent] 条件不满足，不生成告警或消警");
            context.setMatchTriggerVOList(new ArrayList<>());
            context.setMismatchTriggerVOList(new ArrayList<>());
        }

        log.info("[MatchAllComponent] 全匹配检查完成");
    }

    /**
     * 检查单个触发条件是否匹配
     * 关键：将Object类型的value和threshold转换为String后调用overThresholds
     *
     * @param trigger 触发条件
     * @param value   实际值（Object类型：Boolean、Integer、String等）
     * @return true 表示匹配
     */
    private boolean checkTriggerMatch(RuleTriggerVO trigger, Object value) {
        try {
            // 将Object类型转换为String
            String targetStr = convertToString(value);
            String thresholdStr = convertToString(trigger.getThreshold());
            String symbol = trigger.getSymbol();

            log.debug("[MatchAllComponent] 检查条件匹配: code={}, value={} -> {}, symbol={}, threshold={} -> {}",
                    trigger.getCode(), value, targetStr, symbol, trigger.getThreshold(), thresholdStr);

            // 调用overThresholds方法，所有参数都是String类型
            return overThresholds(targetStr, thresholdStr, symbol);
        } catch (Exception e) {
            log.error("[MatchAllComponent] 检查触发条件异常: code={}, value={}, symbol={}, threshold={}",
                    trigger.getCode(), value, trigger.getSymbol(), trigger.getThreshold(), e);
            return false;
        }
    }

    /**
     * 将Object转换为String
     * 处理各种类型：Boolean、Integer、Double、String等
     *
     * @param obj 需要转换的对象
     * @return String表示
     */
    private String convertToString(Object obj) {
        if (obj == null) {
            return "";
        }

        // Boolean类型：转换为 "true"/"false" 或 "1"/"0"
        if (obj instanceof Boolean) {
            return ((Boolean) obj) ? "1" : "0";
        }

        // 直接调用toString()
        return obj.toString();
    }

    /**
     * 判断是否为自动消警模式
     *
     * @param context 上下文
     * @return true 表示启用了自动消警
     */
    private boolean isAutoCancelMode(CustomContext context) {
        return BooleanUtil.isTrue(context.getAutoCancel());
    }

    private void ending() {
        setIsEnd(true);
    }
}
