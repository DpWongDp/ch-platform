package com.sn.platform.module.rule.service.qlexpress;

import com.ql.util.express.ExpressRunner;
import lombok.SneakyThrows;

/**
 * <h1> QlExpress 统一操作对象</h1>
 * @author laona
 * @since 2024-07-26
 */
public class QlExpressOperators {
    
    private static volatile ExpressRunner runner;
    
    @SneakyThrows
    public static ExpressRunner instance() {
        if (runner == null) {
            synchronized (QlExpressOperators.class) {
                if (runner == null) {
                    runner = new ExpressRunner(false, true);
                    // runner.addOperator(RuleConditionTypeEnum.btw.getCondition(), new BtwOperator());
                    // runner.addOperator(RuleConditionTypeEnum.nbtw.getCondition(), new NbtwOperator());
                    // runner.addOperator(RuleConditionTypeEnum.eq.getCondition(), new EqOperator());
                    // runner.addOperator(RuleConditionTypeEnum.ge.getCondition(), new GeOperator());
                    // runner.addOperator(RuleConditionTypeEnum.gt.getCondition(), new GtOperator());
                    // runner.addOperator(RuleConditionTypeEnum.le.getCondition(), new LeOperator());
                    // runner.addOperator(RuleConditionTypeEnum.lt.getCondition(), new LtOperator());

                    // 添加
                    runner.addOperator(BtwOperator.condition, new BtwOperator());
                    // runner.addOperator(NbtwOperator.condition, new NbtwOperator());
                    // runner.addOperator(EqOperator.condition, "==", new EqOperator());
                    // runner.addOperator(GeOperator.condition, ">=", new GeOperator());
                    // runner.addOperator(GtOperator.condition, ">", new GtOperator());
                    // runner.addOperator(LeOperator.condition, "<=", new LeOperator());
                    // runner.addOperator(LtOperator.condition, "<", new LtOperator());
                    
                    // 替换
                    // runner.addOperatorWithAlias(RuleConditionTypeEnum.eq.getCondition(), "==", null);
                    // runner.addOperatorWithAlias(RuleConditionTypeEnum.ge.getCondition(), ">=", null);
                    // runner.addOperatorWithAlias(RuleConditionTypeEnum.gt.getCondition(), ">", null);
                    // runner.addOperatorWithAlias(RuleConditionTypeEnum.le.getCondition(), "<=", null);
                    // runner.addOperatorWithAlias(RuleConditionTypeEnum.lt.getCondition(), "<", null);
                    // runner.addOperatorWithAlias("==", RuleConditionTypeEnum.eq.getCondition(), null);
                    // runner.addOperatorWithAlias(">=", RuleConditionTypeEnum.ge.getCondition(), null);
                    // runner.addOperatorWithAlias(">", RuleConditionTypeEnum.gt.getCondition(), null);
                    // runner.addOperatorWithAlias("<=", RuleConditionTypeEnum.le.getCondition(), null);
                    // runner.addOperatorWithAlias("<", RuleConditionTypeEnum.lt.getCondition(), null);
                }
            }
        }
        return runner;
    }
}
