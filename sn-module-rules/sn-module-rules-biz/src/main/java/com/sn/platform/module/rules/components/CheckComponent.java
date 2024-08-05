package com.sn.platform.module.rules.components;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.module.rules.components.context.RulesContext;
import com.sn.platform.module.rules.message.Message;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;
import lombok.extern.slf4j.Slf4j;

/**
 * <h1>物模型参数检查</h1>
 * 主要检查初始化携带的参数是否符合后续流程所需要，不会对内容进行检测
 * @author laona
 * @since 2024/1/11
 */
@Slf4j
@LiteflowComponent(id = "checkCmp", name = "物模型参数检查")
public class CheckComponent extends NodeComponent {
    
    @Override
    public void process() throws Exception {
        //拿到请求参数
        this.getContextBean(RulesContext.class);
    }
    
    @Override
    public void onError(Exception e) throws Exception {
        log.error("物模型参数检查 - 发生错误: [{}]", e.getLocalizedMessage(), e);
        super.onError(e);
    }
    
    /**
     * 初始化不成功不会执行后续步骤
     * <pre>
     *     规则为空，消息为空。
     * </pre>
     */
    @Override
    public boolean isAccess() {
        Message message = this.getRequestData();
        // 消息不为空，
        return ObjectUtil.isNotNull(message) && message.isLegalParam();
    }
    
    @Override
    public boolean isEnd() {
        Message message = this.getRequestData();
        // 消息不为空，
        return ObjectUtil.isNull(message) || !message.isLegalParam();
    }
}
