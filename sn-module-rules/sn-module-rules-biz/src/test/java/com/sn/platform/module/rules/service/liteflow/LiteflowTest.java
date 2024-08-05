package com.sn.platform.module.rules.service.liteflow;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.test.core.util.RandomUtils;
import com.sn.platform.module.rules.components.context.RuleIteratorContext;
import com.sn.platform.module.rules.components.context.RuleModelContext;
import com.sn.platform.module.rules.components.context.RuleResultContext;
import com.sn.platform.module.rules.controller.admin.eltable.vo.ElTableExportReqVO;
import com.sn.platform.module.rules.dal.dataobject.eltable.ElTableDO;
import com.sn.platform.module.rules.dal.dataobject.rule.RuleDO;
import com.sn.platform.module.rules.enums.MessageTypeEnum;
import com.sn.platform.module.rules.message.Message;
import com.sn.platform.module.rules.service.eltable.ElTableService;
import com.sn.platform.module.rules.service.rule.RuleService;
import com.yomahub.liteflow.builder.el.LiteFlowChainELBuilder;
import com.yomahub.liteflow.core.FlowExecutor;
import com.yomahub.liteflow.core.NodeComponent;
import com.yomahub.liteflow.flow.FlowBus;
import com.yomahub.liteflow.flow.LiteflowResponse;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import jakarta.annotation.Resource;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * 规则引擎测试
 *
 * @author laona
 * @since 2023/11/22
 */
@Slf4j
@SpringBootTest
public class LiteflowTest {
    
    @Getter
    @Value("${spring.application.name}")
    private String appName;
    
    @Resource
    private FlowExecutor flowExecutor;
    @Resource
    private ElTableService elTableService;
    @Resource
    private RuleService ruleService;
    
    @BeforeAll
    static void context() {
    
    }
    
    @Test
    void test_Slf4jPrint() {
        log.info("this printer from @Slf4j annotation.");
    }
    
    @Test
    void test_executeChain() {
        LiteflowResponse response = flowExecutor.execute2Resp("chain1", "arg");
        assertFalse(response.isSuccess());
    }
    
    @Test
    void test_executeChain_createChain() {
        List<ElTableDO> elTableList = elTableService.getElTableList(new ElTableExportReqVO());
        assertNotNull(elTableList);
        elTableList.stream().findFirst()
                .ifPresent(e -> {
                    LiteFlowChainELBuilder.createChain()
                            .setChainId(e.getChainName())
                            .setEL(e.getElData())
                            .build();
                    flowExecutor.execute2Resp(e.getChainName(), StrUtil.EMPTY);
                    FlowBus.removeChain(e.getChainName());
                });
    }
    
    
    @Test
    void test_executeChain_withParam() {
        ElTableExportReqVO exportReqVO = new ElTableExportReqVO();
        exportReqVO.setChainName("chain1");
        List<ElTableDO> elTableList = elTableService.getElTableList(exportReqVO);
        assertNotNull(elTableList);
        elTableList.stream().findFirst()
                .ifPresent(e -> {
                    LiteFlowChainELBuilder.createChain()
                            .setChainId(e.getChainName())
                            .setEL(e.getElData())
                            .build();
                    CommonMessage param = RandomUtils.randomPojo(CommonMessage.class);
                    log.info("入参： [{}]", JSONUtil.toJsonPrettyStr(param));
                    flowExecutor.execute2Resp(e.getChainName(), param);
                    FlowBus.removeChain(e.getChainName());
                });
    }
    
    @Test
    void test_executeChain_validateIllegalEL() {
        ElTableExportReqVO exportReqVO = new ElTableExportReqVO();
        exportReqVO.setChainName("chain2");
        List<ElTableDO> elTableList = elTableService.getElTableList(exportReqVO);
        assertNotNull(elTableList);
        elTableList.forEach(e -> {
            boolean legalExpression = LiteFlowChainELBuilder.validate(e.getElData());
            assertFalse(legalExpression);
            LiteFlowChainELBuilder.createChain()
                    .setChainId(e.getChainName())
                    .setEL(e.getElData())
                    .build();
            CommonMessage param = RandomUtils.randomPojo(CommonMessage.class);
            flowExecutor.execute2Resp(e.getChainName(), param);
            FlowBus.removeChain(e.getChainName());
        });
    }
    
    @Autowired
    private Map<String, NodeComponent> nodeComponentMap;
    
    @Test
    void testComponentList() {
        nodeComponentMap.forEach((key, value) -> log.info("key: [{}], value: [{}]", key, value.getName()));
    }
    
    @Test
    void test_liteflowByXML() {
        // final String ruleSource = "liteflow/model_rule_chain.el.xml";
        // LiteflowConfig liteflowConfig = new LiteflowConfig();
        // liteflowConfig.setRuleSource(ruleSource);
        // FlowExecutor executor = FlowExecutorHolder.loadInstance(liteflowConfig);
        // flowExecutor.getLiteflowConfig().setRuleSource(ruleSource);
        
        LiteflowResponse response = flowExecutor.execute2Resp("modelRuleChain");
        log.info("执行成功: [{}]", JSONUtil.toJsonStr(response.getMessage()));
    }
    
    @Test
    void test_liteflowByXML2() {
        String deviceId = "744";
        List<RuleDO> ruleByDevice = ruleService.getRuleByDeviceId(deviceId);
        
        Message message = new Message();
        message.setThingId(deviceId);
        message.setTimestamp(System.currentTimeMillis());
        message.setMessageType(MessageTypeEnum.RULE_MESSAGE);
        message.setMessageId(IdUtil.fastSimpleUUID());
        
        RuleModelContext modelContext = RuleModelContext.of();
        modelContext.setMessage(message);
        modelContext.setRuleList(ruleByDevice);
        
        LiteflowResponse response = flowExecutor.execute2Resp("modelRuleChain",
                null,
                modelContext,
                RuleIteratorContext.of(),
                RuleResultContext.of());
        List<?> result = response.getContextBean(RuleModelContext.class).getResult();
        log.info("result: [{}]", JSONUtil.toJsonStr(result));
    }
    
}
