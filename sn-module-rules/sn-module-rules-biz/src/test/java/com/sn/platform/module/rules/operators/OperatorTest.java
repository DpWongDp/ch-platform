package com.sn.platform.module.rules.operators;

import com.ql.util.express.DefaultContext;
import com.ql.util.express.ExpressRunner;
import com.ql.util.express.IExpressContext;
import com.sn.platform.module.rules.enums.rule.RuleConditionTypeEnum;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;


/**
 * <h1>QLExpress 测试类</h1>
 * @author laona
 * @since 2024-07-26
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Slf4j
class OperatorTest {
    
    @Test
    void test() {}
    
    @ParameterizedTest
    @MethodSource({"getArgumentStreamEq"})
    void test_BtwOperator(Integer n, Boolean expected) throws Exception {
        IExpressContext<String, Object> context = new DefaultContext<String, Object>();
        context.put("b", "15");
        context.put("a", "16");
        context.put("c", "16");
        // EqOperator eqOperator = new EqOperator();
        // ExpressRunner runner = new ExpressRunner(false, true);
        // runner.addOperator("eq", "==", eqOperator);
        String express = context.get("a") + RuleConditionTypeEnum.eq.getCondition() + n ;
        
        ExpressRunner runner = new ExpressRunner(false, false);
        Object execute = runner.execute(express, context, null, false, true);
        log.info("result: [{}], execute express: [{}]", execute, runner);

        assertEquals(expected, execute);
    }
    
    
    @ParameterizedTest
    @MethodSource({"getArgumentStreamGe"})
    void test_BtwOperator_gt(Integer n, Boolean expected) throws Exception {
        IExpressContext<String, Object> context = new DefaultContext<String, Object>();
        context.put("b", "15");
        context.put("a", "16");
        context.put("c", "16");
        // EqOperator eqOperator = new EqOperator();
        // ExpressRunner runner = new ExpressRunner(false, true);
        // runner.addOperator("eq", "==", eqOperator);
        String express = context.get("a") + RuleConditionTypeEnum.ge.getCondition() + n ;
        
        ExpressRunner runner = new ExpressRunner(false, false);
        Object execute = runner.execute(express, context, null, false, true);
        log.info("result: [{}], execute express: [{}]", execute, runner);
        
        assertEquals(expected, execute);
    }
    
    public static Stream<Arguments> getArgumentStreamGe() {
        return Stream.of(
                Arguments.arguments(10, true),
                Arguments.arguments(15, true),
                Arguments.arguments(16, true),
                Arguments.arguments(20, false)
        );
    }
    
    public static Stream<Arguments> getArgumentStreamEq() {
        return Stream.of(
                Arguments.arguments(10, false),
                Arguments.arguments(15, false),
                Arguments.arguments(16, true),
                Arguments.arguments(20, false)
        );
    }
    
    @Test
    void test_BtwOperator_bool() throws Exception {
        IExpressContext<String, Object> context = new DefaultContext<String, Object>();
        context.put("b", "1");
        context.put("a", "0");
        context.put("c", "1");
        // EqOperator eqOperator = new EqOperator();
        // ExpressRunner runner = new ExpressRunner(false, true);
        // runner.addOperator("eq", "==", eqOperator);
        String express = context.get("a") + RuleConditionTypeEnum.eq.getCondition() + 0 ;
        assertTrue((Boolean) QlExpressOperators.instance().execute(express, context, null, false, true));
        
        express = context.get("c") + RuleConditionTypeEnum.eq.getCondition() + 0 ;
        assertFalse((Boolean) QlExpressOperators.instance().execute(express, context, null, false, true));
    }
    
}