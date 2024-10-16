package com.sn.platform.module.rule.service.qlexpress;

import com.ql.util.express.ExpressRunner;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

/**
 * QlExpressOperators 测试类
 * @author laona
 * @since 2024-10-10
 */
@Slf4j
class QlExpressOperatorsTest {
    
    @SneakyThrows
    @Test
    void test() {
        ExpressRunner instance = new ExpressRunner();
        instance.addOperator("btw", new BtwOperator());
        String express = "target  10 20";
        // IExpressContext<String, Object> payload = new DefaultContext<>();
        // payload.put("target", 15);
        // Object execute = instance.execute(express, null, null, false, false);
        // log.info(execute.toString());
        
        String[] outFunctionNames = instance.getOutFunctionNames(express);
        for (String outFunctionName : outFunctionNames) {
            log.info("outFunctionName: [{}]", outFunctionName);
        }
        
        String[] outVarNames = instance.getOutVarNames(express);
        for (String outVarName : outVarNames) {
            log.info("outVarName: [{}]", outVarName);
        }
    }
}