package com.sn.platform.module.rules.service.liteflow;

import cn.hutool.core.util.XmlUtil;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

/**
 * <h1>XML 文件测试类</h1>
 * @author laona
 * @since 2024/4/7
 */
@Slf4j
public class LiteflowXMLTest {
    
    @Test
    void test_liteflowXMLTest() {
        Document rootDocument = XmlUtil.readXML("liteflow/model_rule_chain.el.xml");
        Element rootElement = rootDocument.getDocumentElement();
        NamedNodeMap attributes = rootElement.getAttributes();
        for (int i = 0; i < attributes.getLength(); i++) {
            Node node = attributes.item(i);
            log.info(node.getNodeName());
        }
    }
}
