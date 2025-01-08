package com.sn.platform.module.cockpit.controller.admin.bim.utils;

import cn.hutool.core.collection.CollUtil;
import com.sn.platform.module.cockpit.enums.BimAccessTypeEnum;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoIntervalRespDTO;
import com.sn.platform.module.security.enums.personnelaccess.PersonnelAccessTypeEnum;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: bim-数据处理工具类(包括入参处理和响应数据处理)
 * @date 2025/1/8
 */
@Component
public class BimProcessDataUtil {

    // ========================================  入参处理 =============================================

    /**
     * 通行类型转换
     * @param type bim传入的通行类型
     * @return 平台定义的通行类型(车辆通行、人员通行、访客共用)
     */
    public Integer convertAccessType(String type){
        Integer accessType = null;
        if (BimAccessTypeEnum.ENTER.getCode().equals(type)){
            //进
            accessType = PersonnelAccessTypeEnum.ENTER.getCode();
        }else if (BimAccessTypeEnum.EXIT.getCode().equals(type)){
            //出
            accessType = PersonnelAccessTypeEnum.EXIT.getCode();
        }
        return accessType;
    }

    // ========================================  响应数据处理 =============================================

    /**
     * EchartsUtils.createDay()方法数据处理
     * @param countList 业务统计数据
     * @return 响应数据格式
     */
    public List<Map<String, Object>> processEchartsCreateDayData(List<ComeGoIntervalRespDTO> countList){
        List<Map<String, Object>> resultList = CollUtil.newArrayList();
        if (CollUtil.isEmpty(countList)){
            return resultList;
        }
        for (int i = 0; i < countList.size(); i++) {
            Map<String, Object> countData = new HashMap<>();
            countData.put("data",i+1);
            countData.put("total",countList.get(i).getValue());
            resultList.add(countData);
        }
        return resultList;
    }

    /**
     * EchartsUtils.createHourComeGo()方法数据处理
     * @param countList 业务统计数据
     * @return 响应数据格式
     */
    public List<Map<String, Object>> processEchartsCreateHourComeGoData(List<ComeGoIntervalRespDTO> countList){
        List<Map<String, Object>> resultList = CollUtil.newArrayList();
        if (CollUtil.isEmpty(countList)){
            return resultList;
        }
        for (int i = 0; i < countList.size(); i++) {
            Map<String, Object> countData = new HashMap<>();
            countData.put("data",i);
            countData.put("total",countList.get(i).getValue());
            resultList.add(countData);
        }
        return resultList;
    }

}
