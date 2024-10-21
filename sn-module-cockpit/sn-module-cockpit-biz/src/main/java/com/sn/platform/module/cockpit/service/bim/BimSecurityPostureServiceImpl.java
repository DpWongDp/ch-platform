package com.sn.platform.module.cockpit.service.bim;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.maintenance.api.rotaduty.MaintenanceApi;
import com.sn.platform.module.maintenance.api.rotaduty.dto.RotaDutyReqDTO;
import com.sn.platform.module.maintenance.api.rotaduty.dto.RotaDutyRespDTO;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.security.api.security.dto.SecurityTrafficRecordRespDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * @author LLD
 * @since 2024/1/11
 */
@Service
@Slf4j
public class BimSecurityPostureServiceImpl implements BimSecurityPostureService{

    @Resource
    private SecurityApi securityApi;
    @Resource
    private MaintenanceApi maintenanceApi;

    @Override
    public JSONObject getTrafficRecord() {
        CommonResult<SecurityTrafficRecordRespDTO> trafficRecord = securityApi.getTrafficRecord();
        return (JSONObject) JSON.toJSON(trafficRecord.getCheckedData());
    }


    @Override
    public List<List<String>> getDutyData() {
        List<List<String>> result = new ArrayList<>();
        RotaDutyReqDTO reqVO = new RotaDutyReqDTO();
        LocalDateTime[] time = new LocalDateTime[2];
        time[0] = LocalDateTimeUtil.beginOfDay(LocalDateTime.now());
        time[1] =  LocalDateTimeUtil.endOfDay(LocalDateTime.now());
        reqVO.setDutyTime(time);
        CommonResult<List<RotaDutyRespDTO>> list = maintenanceApi.findList(reqVO);
        List<RotaDutyRespDTO> checkedData = list.getCheckedData();
        if (checkedData.size() > 0) {
            for (RotaDutyRespDTO checkedDatum : checkedData) {
                List<String> data = new ArrayList<>();
                data.add(checkedDatum.getDutyUserName());
                data.add(checkedDatum.getDutyUserDepartment());
                data.add(checkedDatum.getDutyUserNumber());
                result.add(data);
            }
        }
        return result;
    }

}
