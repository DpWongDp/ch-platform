package com.sn.platform.module.rules.components;

import cn.hutool.core.collection.CollectionUtil;
import com.sn.platform.module.rules.components.context.RuleModelContext;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import com.sn.platform.module.rules.message.Message;
import com.sn.platform.module.rules.service.devicerule.DeviceRuleService;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import jakarta.annotation.Resource;
import java.util.List;
import java.util.Set;

/**
 * <h1>规则查询节点</h1>
 * 根据预定义规则检查数据是否满足触发条件
 * @author laona
 * @since 2024-07-23
 */
@Slf4j
@LiteflowComponent(name = "规则查询节点")
public class FetchRulesNode extends NodeComponent {
    
    @Resource
    private DeviceRuleService deviceRuleService;
    
    @Override
    public void process() throws Exception {
        RuleModelContext ruleModelContext = this.getContextBean(RuleModelContext.class);
        Message message = ruleModelContext.getMessage();
        String thingId = message.getThingId();
        if (StringUtils.isBlank(thingId)) {
            endingOfCurrentNode();
            if (log.isDebugEnabled()) {
                log.warn("thingId is blank");
            }
            return;
        }
        // 物模型编码集合
        Set<String> modelCodes = message.getPayload().keySet();
        if (CollectionUtil.isEmpty(modelCodes)) {
            endingOfCurrentNode();
            if (log.isDebugEnabled()) {
                log.warn("thingId=[{}], modelCodes=[{}]", thingId, modelCodes);
            }
            return;
        }
        String deviceCode = message.getThingId();
        List<RuleDO> ruleList = deviceRuleService.getDeviceRuleListByDeviceAndModels(deviceCode, modelCodes);
        if (CollectionUtil.isEmpty(ruleList)) {
            endingOfCurrentNode();
            if (log.isDebugEnabled()) {
                log.warn("ruleList is empty, thingId=[{}], modelCodes=[{}]", thingId, modelCodes);
            }
            return;
        }
        ruleModelContext.setRuleList(ruleList);
    }
    
    private void endingOfCurrentNode() {
        this.setIsEnd(true);
    }
    
}
