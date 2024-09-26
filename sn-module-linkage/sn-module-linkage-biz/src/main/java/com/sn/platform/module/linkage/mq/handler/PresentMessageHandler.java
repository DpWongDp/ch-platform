package com.sn.platform.module.linkage.mq.handler;

import cn.hutool.extra.spring.SpringUtil;
import com.sn.platform.module.linkage.controller.admin.rules.vo.LinkageRulesRespVO;
import com.sn.platform.module.linkage.dal.dataobject.rulesaction.LinkageRulesActionDO;
import com.sn.platform.module.linkage.dal.dataobject.scene.LinkageSceneDO;
import com.sn.platform.module.linkage.dal.mysql.rulesaction.LinkageRulesActionMapper;
import com.sn.platform.module.linkage.dal.mysql.scene.LinkageSceneMapper;
import com.sn.platform.module.linkage.service.rules.LinkageRulesService;
import com.sn.platform.module.linkage.service.scene.LinkageSceneService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.stereotype.Component;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/**
 * 实时消息处理器
 */
@Slf4j
@Component
public class PresentMessageHandler implements InitializingBean {

    @Autowired
    private LinkageRulesService linkageRulesService;
    @Autowired
    private LinkageRulesActionMapper linkageRulesActionMapper;
    @Autowired
    private LinkageSceneMapper linkageSceneMapper;


    public <T> T registerBean(String name, Class<T> clazz, Object... args) {
        T bean;
        try {
            bean = SpringUtil.getBean(name, clazz);
        } catch (Exception ex) {
            BeanDefinitionBuilder beanDefinitionBuilder = BeanDefinitionBuilder.genericBeanDefinition(clazz);
            if (args.length > 0) {
                for (Object arg : args) {
                    beanDefinitionBuilder.addConstructorArgValue(arg);
                }
            }
            BeanDefinition beanDefinition = beanDefinitionBuilder.getRawBeanDefinition();
            BeanDefinitionRegistry beanFactory = (BeanDefinitionRegistry) SpringUtil.getBeanFactory();
            beanFactory.registerBeanDefinition(name, beanDefinition);
            bean = SpringUtil.getBean(name, clazz);
        }
        return bean;
    }

    @Override
    public void afterPropertiesSet() throws Exception {
    }


    public int deviceSceneConnect(Long ruleId) throws SQLException {
        LinkageRulesRespVO elRulesEntityByRuleIdDevice = new LinkageRulesRespVO();
        elRulesEntityByRuleIdDevice = this.linkageRulesService.getLinkageRules(ruleId);
        List<LinkageRulesActionDO> linkageRulesActionDOS = new ArrayList<>();
        //查找对应规则根据规则匹配所有物理模型->对应执行条件是否成立
        if (elRulesEntityByRuleIdDevice != null) {
            if (elRulesEntityByRuleIdDevice.getRuleType() == 0) {
                linkageRulesActionDOS = linkageRulesActionMapper.selectList(LinkageRulesActionDO::getRefId, elRulesEntityByRuleIdDevice.getId());
            } else  if (elRulesEntityByRuleIdDevice.getRuleType() == 1){
                linkageRulesActionDOS = linkageRulesActionMapper.selectList(LinkageRulesActionDO::getRefId, Arrays.asList(elRulesEntityByRuleIdDevice.getSceneActionIds().split(",")));
            } else  if (elRulesEntityByRuleIdDevice.getRuleType() == 2){
                Collection<String> sceneIdList = new ArrayList<>();
                List<LinkageSceneDO> linkageSceneDOS = linkageSceneMapper.selectList(LinkageSceneDO::getId, Arrays.asList(elRulesEntityByRuleIdDevice.getSceneActionIds().split(",")));
                for (LinkageSceneDO linkageSceneDO : linkageSceneDOS) {
                    sceneIdList.addAll(Arrays.asList(linkageSceneDO.getSceneIds().split(",")));
                }
                linkageRulesActionDOS = linkageRulesActionMapper.selectList(LinkageRulesActionDO::getRefId, sceneIdList);
            }
            linkageRulesActionDOS.forEach(
                    elRulesEntity -> {
                        // todo 发送命令
                        if (StringUtils.isNotBlank(elRulesEntity.getServiceCode())) {
                            log.error("反控指令发送,服务code：{}，指令值：{}", elRulesEntity.getServiceCode(), elRulesEntity.getServiceActionValue());
                        }
                        if (StringUtils.isNotBlank(elRulesEntity.getAttributeCode())) {
                            log.error("反控指令发送,属性code：{}，指令值：{}", elRulesEntity.getServiceCode(), elRulesEntity.getServiceActionValue());
                        }
                    }
            );
        }
        return 1;
    }

    public boolean compareByType(String comPare, String toComPare, String compareType, String attributeCompare) {
        switch (compareType) {
            case "enum":
            case "int":
            case "枚举":
                return getResult("int", comPare, toComPare, compareType, attributeCompare);
            case "float":
                return getResult("float", comPare, toComPare, compareType, attributeCompare);
            case "string":
                return getResult("string", comPare, toComPare, compareType, attributeCompare);
            default:
                //语句
        }
        return false;
    }

    private boolean getResult(String type, String comPare, String toComPare, String compareType, String attributeCompare) {
        boolean flag = false;
        if ("int".equals(type)) {
            switch (attributeCompare) {
                case ">":
                    return Integer.parseInt(comPare) > Integer.parseInt(toComPare);
                case "<":
                    return Integer.parseInt(comPare) < Integer.parseInt(toComPare);
                case "==":
                    return Integer.parseInt(comPare) == Integer.parseInt(toComPare);
                case ">=":
                    return Integer.parseInt(comPare) >= Integer.parseInt(toComPare);
                case "<=":
                    return Integer.parseInt(comPare) <= Integer.parseInt(toComPare);
                default:
                    //语句
            }
        } else if ("float".equals(type)) {
            switch (attributeCompare) {
                case ">":
                    return Float.parseFloat(comPare) > Float.parseFloat(toComPare);
                case "<":
                    return Float.parseFloat(comPare) < Float.parseFloat(toComPare);
                case "==":
                    return Float.parseFloat(comPare) == Float.parseFloat(toComPare);
                case ">=":
                    return Float.parseFloat(comPare) >= Float.parseFloat(toComPare);
                case "<=":
                    return Float.parseFloat(comPare) <= Float.parseFloat(toComPare);
                default:
                    //语句
            }
        } else if ("string".equals(type)) {
            switch (attributeCompare) {
                case "==":
                    return comPare.equals(toComPare);
                case "!=":
                    return !comPare.equals(toComPare);
                default:
                    //语句
            }
        }
        return flag;
    }
}