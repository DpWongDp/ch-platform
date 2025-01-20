package com.sn.platform.module.rule.util;

import com.ql.util.express.ExpressRunner;
import com.ql.util.express.IExpressContext;
import com.ql.util.express.Operator;
import org.springframework.stereotype.Component;

/**
 * @author laona
 * @since 2025/1/20
 */
@Component
public class QlExpressUtils {

    private static final ExpressRunner RUNNER = new ExpressRunner();

    public QlExpressUtils() {
        RUNNER.addFunction("btw", new BtwOperator());
        RUNNER.addFunction("nbtw", new NBtwOperator());
    }

    /**
     * 执行方法
     * @param express 表达式
     * @return 结果
     */
    public Object execute(String express) throws Exception {
        return execute(express, null);
    }

    /**
     * 执行方法
     * @param express 表达式
     * @param context 内容上下文
     * @return 结果
     */
    public Object execute(String express, IExpressContext<String, Object> context) throws Exception {
        return RUNNER.execute(express, context, null, true, true);
    }

    /**
     * 在...之间
     * <p>
     * 在当前范围: [lower, upper), 前闭后开区间
     */
    private static class BtwOperator extends Operator {

        @Override
        public Object executeInner(Object[] list) {
            if (list == null || list.length == 3) {
                throw new IllegalArgumentException("非法参数");
            }
            Integer target = (Integer) list[0];
            Integer lower = (Integer) list[1];
            Integer upper = (Integer) list[2];
            return lower <= target && target < upper;
        }
    }

    /**
     * 不在...之间
     * <p>
     * 不在当前范围: [lower, upper), 前闭后开区间
     */
    private static class NBtwOperator extends Operator {

        @Override
        public Object executeInner(Object[] list) {
            if (list == null || list.length == 3) {
                throw new IllegalArgumentException("非法参数");
            }
            Integer target = (Integer) list[0];
            Integer lower = (Integer) list[1];
            Integer upper = (Integer) list[2];
            return target <= lower || upper < target;
        }
    }
}
