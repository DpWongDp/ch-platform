package com.sn.platform.module.rule.compoents;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleTriggerVO;
import com.sn.platform.module.rule.solt.CustomContext;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * @author laona
 * @since 2024-10-09
 */
@LiteflowComponent(value = "msgCheckCmp", name = "消息检查CMP" )
public class MessageCheckComponent extends NodeComponent {
    
    @Override
    public void process() throws Exception {
        // 组装/转换 ctx 内容
        CustomContext context = this.getContextBean(CustomContext.class);
        List<RuleTriggerVO> ruleTriggerVOS = context.covertTriggerVOList();
        if (CollectionUtil.isEmpty(ruleTriggerVOS)) {
            ending();
            return;
        }
        context.setTriggerVOList(ruleTriggerVOS);
        // 非必填
        Optional.ofNullable(context.covertDeviceVOList()).ifPresent(context::setDeviceVOList);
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
        if (CollectionUtil.isEmpty(payload)) {
            return false;
        }
        return ObjectUtil.isNotNull(context.getProductSimpleInfoDTO())
                && ObjectUtil.isNotNull(context.getDeviceRespDTO());
    }
}
