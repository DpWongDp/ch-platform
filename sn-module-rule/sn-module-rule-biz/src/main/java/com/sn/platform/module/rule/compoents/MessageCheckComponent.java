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
        // **添加消息打印**
        log.info("[MessageCheckComponent] 处理消息: payload={}, context={}",
                JSONUtil.toJsonStr(payload), JSONUtil.toJsonStr(context));

        List<RuleTriggerVO> ruleTriggerVOS = context.covertTriggerVOList();
        if (CollectionUtil.isEmpty(ruleTriggerVOS)) {
            ending();
            return;
        }
        context.setTriggerVOList(ruleTriggerVOS);
        // 非必填
        // Optional.ofNullable(context.covertDeviceVOList())
        //         .filter(CollectionUtil::isNotEmpty)
        //         .ifPresent(context::setDeviceVOList);
        List<RuleDeviceVO> ruleDeviceVOS = context.covertDeviceVOList();
        if (CollectionUtil.isNotEmpty(ruleDeviceVOS)) {
            context.setDeviceVOList(ruleDeviceVOS);
        }
        log.debug("[MessageCheckComponent] ruleDeviceVOS: [{}]", JSONUtil.toJsonStr(context, jsonConfig));
    }
    
    private void ending() {
        this.setIsEnd(true);
    }
    
    @Override
    public boolean isAccess() {
        CustomContext context = this.getContextBean(CustomContext.class);
        if (ObjectUtil.isNull(context)) {
            return false;
        }
        Map<String, Object> payload = this.getRequestData();
        if (MapUtil.isEmpty(payload)) {
            return false;
        }
        return !ObjectUtils.isEmpty(context.getProductSimpleInfoDTO())
                && !ObjectUtils.isEmpty(context.getDeviceRespDTO());
    }
}
