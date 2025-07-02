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
@LiteflowComponent(value = "matchAny", name = "匹配所有CMP")
public class MatchAnyComponent extends NodeComponent {
    
    @Override
    public void process() throws Exception {
        CustomContext context = this.getContextBean(CustomContext.class);
        List<RuleTriggerVO> triggerVOList = context.getTriggerVOList();
        if (CollectionUtil.isEmpty(triggerVOList)) {
            ending();
            log.warn("[MatchAnyComponent] triggerVOList is empty, ruleInfoId: [{}]", context.getId());
            return;
        }
        // 获取上报消息体
        Map<String, Object> payload = this.getRequestData();
        // 超过阈值结果
        List<RuleTriggerVO> matchTriggerList = new ArrayList<>();
        // 未超过阈值结果
        List<RuleTriggerVO> mismatchTriggerList = new ArrayList<>();
        for (RuleTriggerVO triggerVO : triggerVOList) {
            if (!payload.containsKey(triggerVO.getCode())) {
                continue;
            }
            String value = MapUtil.getStr(payload, triggerVO.getCode());
            String thresholdValue = String.valueOf(triggerVO.getThreshold());
            // 实时上报值
            triggerVO.setValue(value);
            if (StrUtil.equals(TriggerValueTypeEnum.number.getId(), triggerVO.getType())) {
                // 数值类型
                boolean result = overThresholds(value, thresholdValue, triggerVO.getSymbol());
                if (result) {
                    matchTriggerList.add(triggerVO);
                } else if (context.getAutoCancel()) {
                    // for cancel alarm
                    mismatchTriggerList.add(triggerVO);
                }
            } else if (StrUtil.equals(TriggerValueTypeEnum.bool.getId(), triggerVO.getType())){
                // bool 类型
                boolean destination = BooleanUtil.toBoolean(thresholdValue);
                boolean target = BooleanUtil.toBooleanObject(String.valueOf(value));
                if (destination == target) {
                    matchTriggerList.add(triggerVO);
                } else if (context.getAutoCancel()) {
                    // for cancel alarm
                    mismatchTriggerList.add(triggerVO);
                }
            } else if (StrUtil.equals(TriggerValueTypeEnum.string.getId(), triggerVO.getType())) {
                // 2025年4月9日: 支持字符串格式（当前类型只支持 == ）
                String destination = StrUtil.toStringOrNull(thresholdValue);
                String target = StrUtil.toStringOrNull(value);
                if (StrUtil.equals(target, destination)) {
                    matchTriggerList.add(triggerVO);
                } else if (context.getAutoCancel()) {
                    // for cancel alarm
                    mismatchTriggerList.add(triggerVO);
                }
            } else {
                // unknown
                log.warn("[MatchAnyComponent] 当前规则类型不匹配: [{}], 详细见 TriggerValueTypeEnum", JSONUtil.toJsonStr(triggerVO));
                return;
            }
        }
        if (CollectionUtil.isEmpty(mismatchTriggerList) && CollectionUtil.isEmpty(matchTriggerList)) {
            // 处理结果没有一个符合，则不需要继续进行处理
            ending();
            log.warn("[MatchAnyComponent] mismatchTriggerList and matchTriggerList are empty");
            return;
        }
        // 有一个匹配成功，则可以生成告警信息
        if (CollectionUtil.isNotEmpty(matchTriggerList)) {
            mismatchTriggerList.clear();
            context.setMatchTriggerVOList(matchTriggerList);
            return;
        }
        // 都匹配失败，并且设置了消警，则生成消警信息
        if (context.getAutoCancel() && CollectionUtil.isNotEmpty(mismatchTriggerList)
                /**&& mismatchTriggerList.size() == triggerVOList.size()*/) {
            matchTriggerList.clear();
            context.setMismatchTriggerVOList(mismatchTriggerList);
            return;
        }

    }
    
    // @Override
    // public boolean isAccess() {
    //     CustomContext context = this.getContextBean(CustomContext.class);
    //     boolean isEqual = StrUtil.equals(context.getTriggerType(), TriggerTypeEnum.matchAny.getId());
    //     if (!isEqual) {
    //         ending();
    //     }
    //     return isEqual;
    // }
    
    private void ending() {
        this.setIsEnd(true);
    }
}
