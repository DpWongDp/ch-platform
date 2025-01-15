package com.sn.platform.module.rule.util;

import com.ql.util.express.DefaultContext;
import com.ql.util.express.ExpressRunner;
import com.ql.util.express.IExpressContext;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QLExpressTest {

    @Test
    public void testBasicExpression() throws Exception {
        ExpressRunner runner = new ExpressRunner();
        String express = "1 + 2 * 3";
        Object result = runner.execute(express, null, null, false, false);
        assertEquals(7, result);
    }

    @Test
    public void testVariables() throws Exception {
        ExpressRunner runner = new ExpressRunner();
        IExpressContext<String, Object> context = new DefaultContext<>();
        context.put("a", 10);
        context.put("b", 20);
        String express = "a + b";
        Object result = runner.execute(express, context, null, false, false);
        assertEquals(30, result);
    }

    @Test
    public void testFunctionCall() throws Exception {
        ExpressRunner runner = new ExpressRunner();
        runner.addFunction("add", new AddFunction());
        String express = "add(1, 2)";
        Object result = runner.execute(express, null, null, false, false);
        assertEquals(3, result);
    }

    @Test
    public void testControlFlow() throws Exception {
        ExpressRunner runner = new ExpressRunner();
        String express = "if (1 > 0) { return 1; } else { return 0; }";
        Object result = runner.execute(express, null, null, false, false);
        assertEquals(1, result);
    }

    @Test
    public void testOperators() throws Exception {
        ExpressRunner runner = new ExpressRunner();
        String express = "1 > 0 && 2 < 3";
        Object result = runner.execute(express, null, null, false, false);
        assertEquals(true, result);
    }

    @Test
    public void testCustomOperator() throws Exception {
        ExpressRunner runner = new ExpressRunner();
        runner.addOperator("join", new JoinOperator());
        String express = "1 join 2";
        Object result = runner.execute(express, null, null, false, false);
        assertEquals("12", result);
    }

    @Test
    public void testExceptionHandling() {
        ExpressRunner runner = new ExpressRunner();
        String express = "1 / 0";
        Exception exception = assertThrows(Exception.class, () -> {
            runner.execute(express, null, null, false, false);
        });
        assertNotNull(exception);
    }

    @Test
    public void testComplexExpression() throws Exception {
        ExpressRunner runner = new ExpressRunner();
        IExpressContext<String, Object> context = new DefaultContext<>();
        context.put("a", 10);
        context.put("b", 20);
        String express = "if (a > b) { return a; } else { return b; }";
        Object result = runner.execute(express, context, null, false, false);
        assertEquals(20, result);
    }

    @Test
    public void testPerformance() throws Exception {
        ExpressRunner runner = new ExpressRunner();
        // 使用更高效的表达式计算 1 到 10000 的和
        String express = "int sum = 0; for(int i = 1; i <= 10000; i++) { sum = sum + i; } return sum;";
        // 记录开始时间
        long startTime = System.currentTimeMillis();
        // 执行表达式
        Object result = runner.execute(express, null, null, false, false);
        // 记录结束时间
        long endTime = System.currentTimeMillis();
        // 输出执行时间
        System.out.println("Performance test took " + (endTime - startTime) + " ms");
        // 验证结果是否正确
        assertEquals(50005000, result); // 1 到 10000 的和是 50005000
    }

    // Custom function for testing
    public static class AddFunction extends com.ql.util.express.Operator {
        @Override
        public Object executeInner(Object[] list) throws Exception {
            return (Integer) list[0] + (Integer) list[1];
        }
    }

    // Custom operator for testing
    public static class JoinOperator extends com.ql.util.express.Operator {
        @Override
        public Object executeInner(Object[] list) throws Exception {
            return list[0].toString() + list[1].toString();
        }
    }
}