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
        // 获取上报消息体
        Map<String, Object> payload = this.getRequestData();
        // **添加消息打印**
        log.info("[MatchAllComponent] 处理消息: payload={}, 规则条件数量: {}",
                JSONUtil.toJsonStr(payload),
                CollectionUtil.size(context.getTriggerVOList()));

        List<RuleTriggerVO> triggerVOList = context.getTriggerVOList();
        if (CollectionUtil.isEmpty(triggerVOList)) {
            ending();
            log.warn("[MatchAllComponent] triggerVOList is empty, ruleInfoId: [{}]", context.getId());
            return;
        }
        // 超过阈值结果
        List<RuleTriggerVO> matchTriggerList = new ArrayList<>();
        // 未超过阈值结果
        List<RuleTriggerVO> mismatchTriggerList = new ArrayList<>();
        if (context.getAutoCancel()) {
            triggerVOList.stream()
                    .filter(vo -> !payload.containsKey(vo.getCode()))
                    .forEach(mismatchTriggerList::add);
        }
        if (CollectionUtil.isNotEmpty(mismatchTriggerList)) {
            // 有自动消警 + 未达到阈值的数据结果时，后续只需要处理消警的数据即可
            return;
        }
        // 是否为 matchAll
        boolean matched = true;
        for (RuleTriggerVO triggerVO : triggerVOList) {
            String value = MapUtil.getStr(payload, triggerVO.getCode());
            String thresholdValue = String.valueOf(triggerVO.getThreshold());
            // 实时上报值
            triggerVO.setValue(value);
            if (StrUtil.equals(TriggerValueTypeEnum.number.getId(), triggerVO.getType())) {
                // 数值类型
                boolean result = overThresholds(value, thresholdValue, triggerVO.getSymbol());
                if (result && matched) {
                    matchTriggerList.add(triggerVO);
                } else if (context.getAutoCancel()) {
                    matched = false;
                    // for cancel alarm
                    mismatchTriggerList.add(triggerVO);
                }
            } else if (StrUtil.equals(TriggerValueTypeEnum.bool.getId(), triggerVO.getType())) {
                // bool 类型
                boolean destination = BooleanUtil.toBoolean(thresholdValue);
                boolean target = BooleanUtil.toBooleanObject(String.valueOf(value));
                if (destination == target && matched) {
                    matchTriggerList.add(triggerVO);
                } else if (context.getAutoCancel()) {
                    // for cancel alarm
                    matched = false;
                    mismatchTriggerList.add(triggerVO);
                }
            } else if (StrUtil.equals(TriggerValueTypeEnum.string.getId(), triggerVO.getType())) {
                // 2025年4月9日: 支持字符串格式（当前类型只支持 == ）
                String destination = StrUtil.toStringOrNull(thresholdValue);
                String target = StrUtil.toStringOrNull(value);
                if (StrUtil.equals(target, destination) && matched) {
                    matchTriggerList.add(triggerVO);
                } else if (context.getAutoCancel()) {
                    matched = false;
                    // for cancel alarm
                    mismatchTriggerList.add(triggerVO);
                }
            } else {
                // unknown
                log.warn("[MatchAllComponent] 当前规则类型不匹配: [{}], 详细见 TriggerValueTypeEnum", JSONUtil.toJsonStr(triggerVO));
                return;
            }
        }
        if (CollectionUtil.isEmpty(mismatchTriggerList) && CollectionUtil.isEmpty(matchTriggerList)) {
            // 处理结果没有一个符合，则不需要继续进行处理
            ending();
            log.warn("[MatchAllComponent] mismatchTriggerList and matchTriggerList are empty");
            return;
        }
        // 匹配只保留 matchTriggerList, 存在不匹配的只保留 mismatchTriggerList
        if (matched) {
            mismatchTriggerList.clear();
            context.setMatchTriggerVOList(matchTriggerList);
        } else if (context.getAutoCancel()) {
            matchTriggerList.clear();
            context.setMismatchTriggerVOList(mismatchTriggerList);
        } else {
            // 没有成功，也没有失败
            matchTriggerList.clear();
            mismatchTriggerList.clear();
            context.setMatchTriggerVOList(null);
            context.setMismatchTriggerVOList(null);
            ending();
        }
    }
    
    private void ending() {
        this.setIsEnd(true);
    }
}
