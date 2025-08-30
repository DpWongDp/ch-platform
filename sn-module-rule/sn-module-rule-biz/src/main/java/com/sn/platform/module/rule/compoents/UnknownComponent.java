package com.sn.platform.module.rule.compoents;

import cn.hutool.json.JSONUtil;
import com.sn.platform.module.rule.solt.CustomContext;
import com.yomahub.liteflow.core.NodeComponent;
import lombok.extern.slf4j.Slf4j;

/**
 * <h1>兜底降级</h1>
 * @author laona
 * @since 2024-10-10
 */
@Slf4j
// @FallbackCmp
// @LiteflowComponent(value = "fallbackCmp", name = "降级CMP")
public class UnknownComponent extends NodeComponent {

    @Override
    public void process() throws Exception {
        CustomContext context = this.getContextBean(CustomContext.class);
        String traceId = context.getTraceId(); // 从Context获取TraceId

        log.error("[TRACE-{}] [UnknownComponent] 容错兜底组件触发", traceId);
        log.error("[UnknownComponent] 容错兜底组件， ctx: [{}], param: [{}]",
                JSONUtil.toJsonStr(this.getFirstContextBean()), JSONUtil.toJsonStr(this.getRequestData()));
        this.setIsEnd(true);
    }
}
