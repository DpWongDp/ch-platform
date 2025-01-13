package com.sn.platform.module.rule.service.qlexpress;

import com.ql.util.express.DefaultContext;
import com.ql.util.express.ExpressRunner;
import com.ql.util.express.IExpressContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * <h1>QLExpress 单元测试类</h1>
 * @author laona
 * @since 2025/1/10
 */
public class QlExpressTest {


    private ExpressRunner runner;

    @BeforeEach
    void setUp() {
        runner = new ExpressRunner();
    }

    @Test
    void testBasicExpression() throws Exception {
        IExpressContext<String, Object> context = new DefaultContext<>();
        context.put("a", 10);
        context.put("b", 20);

        Object result = runner.execute("a + b", context, null, true, false);
        assertEquals(30, result);
    }

    @Test
    void testIfElseExpression() throws Exception {
        IExpressContext<String, Object> context = new DefaultContext<>();
        context.put("a", 10);
        context.put("b", 20);

        Object result = runner.execute("if (a > b) { a } else { b }", context, null, true, false);
        assertEquals(20, result);
    }

    @Test
    void testFunctionDefinition() throws Exception {
        // 使用不同的函数名，例如 "maximum"
        runner.addFunctionOfClassMethod("maximum", Math.class.getName(), "max", new Class[]{int.class, int.class}, null);

        IExpressContext<String, Object> context = new DefaultContext<>();
        context.put("a", 10);
        context.put("b", 20);

        // 调用自定义的 maximum 函数
        Object result = runner.execute("maximum(a, b)", context, null, true, false);
        assertEquals(20, result);
    }

    @Test
    void testLoopExpression() throws Exception {
        IExpressContext<String, Object> context = new DefaultContext<>();
        context.put("sum", 0);

        Object result = runner.execute("for (i = 0; i < 10; i++) { sum = sum + i } return sum;", context, null, true, false);
        assertEquals(45, result);
    }

    @Test
    void testCustomOperator() throws Exception {
        runner.addOperator("join", new JoinOperator());

        IExpressContext<String, Object> context = new DefaultContext<>();
        context.put("a", "Hello");
        context.put("b", "World");

        Object result = runner.execute("a join b", context, null, true, false);
        assertEquals("Hello World", result);
    }

    @Test
    void testNullSafety() throws Exception {
        IExpressContext<String, Object> context = new DefaultContext<>();
        context.put("a", null);

        Object result = runner.execute("a == null ? 'Null' : 'Not Null'", context, null, true, false);
        assertEquals("Null", result);
    }

    @Test
    void testArrayAccess() throws Exception {
        IExpressContext<String, Object> context = new DefaultContext<>();
        context.put("arr", new int[]{1, 2, 3, 4, 5});

        Object result = runner.execute("arr[2]", context, null, true, false);
        assertEquals(3, result);
    }

    @Test
    void testMapAccess() throws Exception {
        IExpressContext<String, Object> context = new DefaultContext<>();
        context.put("map", Map.of("key1", "value1", "key2", "value2"));

        Object result = runner.execute("map['key1']", context, null, true, false);
        assertEquals("value1", result);
    }

    @Test
    void testComplexExpression() throws Exception {
        IExpressContext<String, Object> context = new DefaultContext<>();
        context.put("a", 10);
        context.put("b", 20);
        context.put("c", 30);

        Object result = runner.execute("(a + b) * c / 10", context, null, true, false);
        assertEquals(90, result);
    }

    @Test
    void testErrorHandling() {
        IExpressContext<String, Object> context = new DefaultContext<>();
        context.put("a", 10);
        context.put("b", 0);

        Exception exception = assertThrows(Exception.class, () -> {
            runner.execute("a / b", context, null, true, false);
        });

        assertNotNull(exception);
    }

    static class JoinOperator extends com.ql.util.express.Operator {
        @Override
        public Object executeInner(Object[] list) throws Exception {
            return list[0] + " " + list[1];
        }
    }
}

