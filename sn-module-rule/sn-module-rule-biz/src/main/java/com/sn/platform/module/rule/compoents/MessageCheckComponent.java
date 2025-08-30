package com.sn.platform.module.rule.compoents;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONConfig;
import cn.hutool.json.JSONUtil;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleDeviceVO;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleTriggerVO;
import com.sn.platform.module.rule.solt.CustomContext;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.ObjectUtils;

import java.util.List;
import java.util.Map;

/**
 * @author laona
 * @since 2024-10-09
 */
@Slf4j
@LiteflowComponent(value = "msgCheckCmp", name = "消息检查CMP" )
public class MessageCheckComponent extends NodeComponent {

    JSONConfig jsonConfig = new JSONConfig() {{
        setIgnoreNullValue(true);
    }};

    @Override
    public void process() throws Exception {
        // 组装/转换 ctx 内容
        CustomContext context = this.getContextBean(CustomContext.class);
        Map<String, Object> payload = this.getRequestData();
        String traceId = context.getTraceId(); // 从Context获取TraceId

        log.info("[TRACE-{}] [MessageCheckComponent] 开始消息检查: ruleId={}, ruleName={}",
                traceId, context.getId(), context.getName());
        log.debug("[TRACE-{}] [MessageCheckComponent] 消息内容: payload={}", traceId, JSONUtil.toJsonStr(payload));
        log.debug("[TRACE-{}] [MessageCheckComponent] 上下文信息: context={}", traceId, JSONUtil.toJsonStr(context, jsonConfig));

        // **触发条件转换**
        List<RuleTriggerVO> ruleTriggerVOS = context.covertTriggerVOList();
        if (CollectionUtil.isEmpty(ruleTriggerVOS)) {
            log.warn("[TRACE-{}] [MessageCheckComponent] 触发条件为空，流程结束: ruleId={}", traceId, context.getId());
            ending();
            return;
        }

        log.info("[TRACE-{}] [MessageCheckComponent] 触发条件转换成功: 条件数量={}", traceId, ruleTriggerVOS.size());
        for (int i = 0; i < ruleTriggerVOS.size(); i++) {
            RuleTriggerVO trigger = ruleTriggerVOS.get(i);
            log.info("[TRACE-{}] [MessageCheckComponent] 触发条件[{}]: code={}, name={}, type={}, symbol={}, threshold={}",
                    traceId, i + 1, trigger.getCode(), trigger.getName(), trigger.getType(), trigger.getSymbol(), trigger.getThreshold());
        }

        context.setTriggerVOList(ruleTriggerVOS);

        // **设备条件转换**
        List<RuleDeviceVO> ruleDeviceVOS = context.covertDeviceVOList();
        if (CollectionUtil.isNotEmpty(ruleDeviceVOS)) {
            log.info("[TRACE-{}] [MessageCheckComponent] 设备条件转换成功: 设备条件数量={}", traceId, ruleDeviceVOS.size());
            context.setDeviceVOList(ruleDeviceVOS);
        } else {
            log.info("[TRACE-{}] [MessageCheckComponent] 无设备条件限制", traceId);
        }

        log.info("[TRACE-{}] [MessageCheckComponent] 消息检查完成，继续流程", traceId);
        log.debug("[TRACE-{}] [MessageCheckComponent] ruleDeviceVOS: [{}]", traceId, JSONUtil.toJsonStr(context, jsonConfig));
    }

    private void ending() {
        this.setIsEnd(true);
    }

    @Override
    public boolean isAccess() {
        CustomContext context = this.getContextBean(CustomContext.class);
        String traceId = context.getTraceId(); // 从Context获取TraceId

        log.info("[TRACE-{}] [MessageCheckComponent] 检查访问权限", traceId);

        if (ObjectUtil.isNull(context)) {
            log.warn("[TRACE-{}] [MessageCheckComponent] 上下文为空，跳过处理", traceId);
            return false;
        }

        Map<String, Object> payload = this.getRequestData();
        if (MapUtil.isEmpty(payload)) {
            log.warn("[TRACE-{}] [MessageCheckComponent] 消息载荷为空，跳过处理", traceId);
            return false;
        }

        boolean hasProduct = !ObjectUtils.isEmpty(context.getProductSimpleInfoDTO());
        boolean hasDevice = !ObjectUtils.isEmpty(context.getDeviceRespDTO());

        log.info("[TRACE-{}] [MessageCheckComponent] 访问权限检查: hasProduct={}, hasDevice={}", traceId, hasProduct, hasDevice);

        return hasProduct && hasDevice;
    }
}
