package com.sn.platform.module.rules.components;

import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.module.rules.dal.dataobject.ruleexecute.RuleExecuteDO;
import com.sn.platform.module.rules.message.Message;
import com.sn.platform.module.rules.service.ruleexecute.RuleExecuteService;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeIteratorComponent;
import lombok.extern.slf4j.Slf4j;

import jakarta.annotation.Resource;
import java.util.Iterator;
import java.util.List;

/**
 * <h1>迭代分发器</h1>
 * @author laona
 * @since 2024/1/12
 */
@Slf4j
@LiteflowComponent(id = "iteratorDispatchCmp", name = "迭代分发器")
public class IteratorDispatchComponent extends NodeIteratorComponent {
    
    @Resource
    private RuleExecuteService executeService;
    
    @Override
    public Iterator<?> processIterator() throws Exception {
        Message message = this.getRequestData();
        log.info("[{}], message: [{}]",
                Thread.currentThread().getStackTrace()[0].getMethodName(), JSONUtil.toJsonStr(message));
        List<RuleExecuteDO> ruleExecuteDOS = executeService.getBaseMapper()
                .selectList(
                        Wrappers.<RuleExecuteDO>lambdaQuery()
                                .eq(RuleExecuteDO::getDeviceCode, message.getThingId())
                                .in(RuleExecuteDO::getModelCode, message.getPayload().keySet())
                );
        log.info("[{}], ruleExecuteDOS: [{}]",
                Thread.currentThread().getStackTrace()[0].getMethodName(), JSONUtil.toJsonStr(ruleExecuteDOS));
        return ruleExecuteDOS.iterator();
    }
    
    @Override
    public void onError(Exception e) throws Exception {
        log.error("迭代分发器: [{}]", e.getLocalizedMessage(), e);
        super.onError(e);
    }
}
