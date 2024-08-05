package com.sn.platform.module.cockpit.job;

import cn.hutool.http.ContentType;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceModelHisStatisticDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.driver.model.PropertyTemplateParamDTO;
import com.sn.platform.module.assets.api.driver.model.TemplateParamDTO;
import com.sn.platform.module.assets.api.space.dto.SpaceDevicePageReqDTO;
import com.sn.platform.module.assets.enums.device.DeviceStatusEnum;
import com.sn.platform.module.cockpit.api.cockpit.CockpitBimParamPushDTO;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

@Component
@AllArgsConstructor
@Slf4j
@Validated
public class PushBImParamjob {

    @Resource
    private DeviceApi deviceApi;

    @XxlJob("bimParamPushJob")
    public void bimParamPushJob() {
        try {
            String bimParamUrl = XxlJobHelper.getJobParam();
            try {
                SpaceDevicePageReqDTO query = new SpaceDevicePageReqDTO();
                CommonResult<List<DeviceRespDTO>> deviceTreeList = deviceApi.getDeviceTreeList(query);
                CockpitBimParamPushDTO body = new CockpitBimParamPushDTO();
                List<DeviceRespDTO> checkedData = deviceTreeList.getCheckedData();
                List<Map<String, Object>> ciList = new ArrayList<>();
                if (checkedData.size() > 0) {
                    List<DeviceRespDTO> collect = checkedData.stream().filter(deviceRespDTO -> !deviceRespDTO.getProductName().equals("摄像机")).collect(Collectors.toList());
                    if (collect.size() > 0) {
                        for (DeviceRespDTO deviceRespDTO : collect) {
                            Map<String, Object> temp = new HashMap<>();
                            //构造属性推送map
                            temp = buildCiList(deviceRespDTO);
                            ciList.add(temp);
                        }
                    }
                }
                body.setCilist(ciList);
                body.setClassName("工艺设备");
                body.setUpdateClassDef(false);
                body.setReturnSucessPks(false);
                String post = HttpRequest.post(bimParamUrl)
                        .contentType(ContentType.JSON.getValue())
                        .body(JSON.toJSONString(body))
                        .timeout(2000)
                        .execute()
                        .body();
                log.error("获取推送bim属性记录请求结果: [{}]", post);
            } catch (Exception e) {
                e.printStackTrace();
                log.error("获取推送bim属性记录请求结果失败！！！");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private Map<String, Object> buildCiList(DeviceRespDTO deviceRespDTO) {
        Map<String, Object> temp = new HashMap<>();
        try {
            temp.put("孪生体ID", deviceRespDTO.getThirdId());
            TemplateParamDTO deviceMe = new TemplateParamDTO();
            if (StringUtils.isNotBlank(deviceRespDTO.getDeriveMetadata())) {
                deviceMe = JSON.parseObject(JSON.parse(deviceRespDTO.getDeriveMetadata()).toString(), TemplateParamDTO.class);
            }
            //推送基本物模型属性构造
            pushBasicParam(deviceMe, temp);
            //推送厂区概览-设备信息三个页签内容
            pushBasicBimParam(deviceRespDTO, deviceMe, temp);
            return temp;
        } catch (Exception e) {
            e.printStackTrace();
            log.error("bim推送属性解析属性失败！！！");
        }
        return temp;
    }

    /**
     * 推送bim设备信息属性构造
     *
     * @param deviceRespDTO 设备属性
     * @param deviceMe 设备物模型对象
     * @param temp          最终推送对象
     * @return {@link Map<String, Object>}
     * @author ZHH
     */
    private Map<String, Object> pushBasicBimParam(DeviceRespDTO deviceRespDTO, TemplateParamDTO deviceMe, Map<String, Object> temp) {
        temp.put("设备名称",deviceRespDTO.getDeviceName());
        temp.put("设备编码",deviceRespDTO.getThirdId());
        temp.put("设备类型",deviceRespDTO.getProductName());
        temp.put("安装位置",deviceRespDTO.getDevicePlace());
        temp.put("IP地址",deviceRespDTO.getIp());
        //解析状态
        DeviceStatusEnum deviceStatusEnum = DeviceStatusEnum.valueOfValue(deviceRespDTO.getState());
        if (deviceStatusEnum != null) {
            temp.put("设备状态", deviceStatusEnum.getRemark());
        }
        //todo 主升码率物模型code待补充
        CommonResult<DeviceModelHisStatisticDTO> deviceRunStatic = deviceApi.getDeviceRunStatic(deviceRespDTO.getDeviceCode(), "");
        DeviceModelHisStatisticDTO checkedData = deviceRunStatic.getCheckedData();
        temp.put("今日运行时长", checkedData.getRunDate());
        temp.put("今日工作时长", checkedData.getWorkDate());
        temp.put("今日稼动率", checkedData.getUtilizationRateDate());
        temp.put("今日故障时长", checkedData.getFaultDate());
        temp.put("今日故障率", checkedData.getFailureRateDate());
        temp.put("主升码值", checkedData.getMainUpRate());
        return temp;
    }

    /**
    * 推送基本物模型属性构造
    * @param deviceMe 设备物模型属性
	* @param temp 最终推送对象
    * @return {@link Map<String, Object>}
    * @author ZHH
    */
    private  Map<String, Object> pushBasicParam(TemplateParamDTO deviceMe, Map<String, Object> temp) {
        List<PropertyTemplateParamDTO> device = new ArrayList<>();
        if (deviceMe != null && deviceMe.getProperty() != null) {
            device = deviceMe.getProperty();
            if (device.size() > 0) {
                for (PropertyTemplateParamDTO pro : device) {
                    if (StringUtils.isNotBlank(pro.getDefaultValue())) {
                        //构造参数
                        buildParam(temp, pro);
                    }
                }
            }
        }
        return temp;
    }

    private void buildParam(Map<String, Object> temp, PropertyTemplateParamDTO pro) {
        temp.put(pro.getPropertyName(), pro.getDefaultValue());
        if (StringUtils.isNotBlank(pro.getSpecs())) {
            Map<String, String> spe = JSON.parseObject(pro.getSpecs(), new TypeReference<HashMap<String, String>>() {
            });
            if (!Objects.isNull(spe)) {
                String value = spe.get(pro.getDefaultValue());
                if (StringUtils.isNotBlank(value)) {
                    temp.put(pro.getPropertyName(), value);
                }
            }
        }
    }
}
