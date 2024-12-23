package com.sn.platform.module.assets.service.product;

import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.nacos.common.utils.CollectionUtils;
import com.sn.platform.module.assets.controller.admin.device.vo.DeviceMetaServiceInputParamConfigVO;
import com.sn.platform.module.assets.controller.admin.device.vo.DeviceMetaServiceInputParamVO;
import com.sn.platform.module.assets.controller.admin.device.vo.DeviceMetaServiceVO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

import java.util.List;

/**
 * <h1>产品物模型数据测试类</h1>
 * @author laona
 * @since 2024/12/23
 */
@Slf4j
public class ProductMetadataTest {

    @Test
    void test_deviceMetadata() {
        String json = """
                [
                    {
                        "serviceCode": "TEST-FUNCTION",
                        "isAsync": "0",
                        "inputParam": "[{\\"code\\":\\"x\\",\\"name\\":\\"x\\",\\"required\\":0,\\"type\\":\\"0\\",\\"config\\":\\"\\"},{\\"code\\":\\"y\\",\\"name\\":\\"y\\",\\"required\\":1,\\"type\\":\\"7\\",\\"config\\":[{\\"name\\":\\"y1\\",\\"value\\":\\"y1\\"},{\\"name\\":\\"y2\\",\\"value\\":\\"y2\\"}]}]",
                        "itsOwn": "0",
                        "remark": "",
                        "serviceName": "测试服务",
                        "outputParam": "1"
                    }
                ]
                """;
        List<DeviceMetaServiceVO> deviceMetaServiceVOS = JSONUtil.toList(json, DeviceMetaServiceVO.class);
        log.info("deviceMetaServiceVOS: [{}]", deviceMetaServiceVOS);
        deviceMetaServiceVOS.forEach(deviceMetaServiceVO -> {
            List<DeviceMetaServiceInputParamVO> inputParamVOS = JSON.parseArray(
                    deviceMetaServiceVO.getInputParam(), DeviceMetaServiceInputParamVO.class);
            if (CollectionUtils.isEmpty(inputParamVOS)) {
                return;
            }
            log.info("inputParamVOS: [{}]", inputParamVOS);
            inputParamVOS.forEach(paramVO -> {
                List<DeviceMetaServiceInputParamConfigVO> configVOS = JSON.parseArray(
                        paramVO.getConfig(), DeviceMetaServiceInputParamConfigVO.class);
                if (CollectionUtils.isEmpty(configVOS)) {
                    return;
                }
                log.info("configVOS: [{}]", configVOS);
                configVOS.forEach(configVO -> log.info("configVO: [{}]", configVO));
            });
        });
    }

    @Test
    void test_metadataJson() {
        String jsonStr = """
                {
                  "productCode": "JAN",
                  "productName": "按钮",
                  "deviceType": "device",
                  "classifiedId": "1",
                  "classifiedName": "根节点",
                  "photoUrl": "FJ",
                  "state": true,
                  "id": 99,
                  "createTime": 1733123224000,
                  "label": "按钮",
                  "metadata": "{\\"property\\":[{\\"unit\\":\\"KM\\",\\"specs\\":\\"{\\\\\\"11\\\\\\":\\\\\\"11\\\\\\",\\\\\\"22\\\\\\":\\\\\\"22\\\\\\"}\\",\\"itsOwn\\":\\"0\\",\\"dataType\\":\\"7\\",\\"moduleValue\\":\\"\\",\\"defaultValue\\":\\"222\\",\\"propertyCode\\":\\"测试属性\\",\\"propertyName\\":\\"222\\"}],\\"service\\":[{\\"itsOwn\\":\\"0\\",\\"serviceName\\":\\"测试服务\\",\\"serviceCode\\":\\"TEST-FUNCTION\\",\\"inputParam\\":\\"[{\\\\\\"code\\\\\\":\\\\\\"x\\\\\\",\\\\\\"name\\\\\\":\\\\\\"x\\\\\\",\\\\\\"required\\\\\\":0,\\\\\\"type\\\\\\":\\\\\\"0\\\\\\",\\\\\\"config\\\\\\":\\\\\\"\\\\\\"},{\\\\\\"code\\\\\\":\\\\\\"y\\\\\\",\\\\\\"name\\\\\\":\\\\\\"y\\\\\\",\\\\\\"required\\\\\\":1,\\\\\\"type\\\\\\":\\\\\\"7\\\\\\",\\\\\\"config\\\\\\":[{\\\\\\"name\\\\\\":\\\\\\"y1\\\\\\",\\\\\\"value\\\\\\":\\\\\\"y1\\\\\\"},{\\\\\\"name\\\\\\":\\\\\\"y2\\\\\\",\\\\\\"value\\\\\\":\\\\\\"y2\\\\\\"}]}]\\",\\"outputParam\\":\\"1\\",\\"isAsync\\":\\"0\\",\\"remark\\":\\"\\"}]}"
                }
                """;
        JSONObject updateMetadataReqVO = JSON.parseObject(jsonStr);
        JSONObject metadataJson = JSON.parseObject(updateMetadataReqVO.getString("metadata"));
//        log.info("metadata: [{}]", metadataJson);
        JSONArray serviceJsonArray = JSON.parseArray(metadataJson.getString("service"));
        log.info("service: [{}]", serviceJsonArray);
        serviceJsonArray.forEach(obj -> {
//            log.info("inputParamItem: [{}]", ((JSONObject) obj).getString("inputParam"));
            JSONArray inputParamArray = JSON.parseArray(((JSONObject) obj).getString("inputParam"));
            inputParamArray.forEach(item -> log.info("inputParamItem: [{}]", item));
        });
    }
}
