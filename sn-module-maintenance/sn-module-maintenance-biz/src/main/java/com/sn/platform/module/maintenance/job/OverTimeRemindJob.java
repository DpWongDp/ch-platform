package com.sn.platform.module.maintenance.job;

import com.sn.platform.module.maintenance.controller.admin.overtimeremindconfig.vo.OvertimeRemindConfigPageReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.overtimeremindconfig.OvertimeRemindConfigDO;
import com.sn.platform.module.maintenance.service.overtimeremindconfig.OvertimeRemindConfigService;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
@Slf4j
public class OverTimeRemindJob {

    private OvertimeRemindConfigService overtimeRemindConfigService;

    @XxlJob("overTimeRemindJob")
    public void overTimeRemindJob(){
        OvertimeRemindConfigPageReqVO pageReqVO = new OvertimeRemindConfigPageReqVO();
        pageReqVO.setStatus(1);
        List<OvertimeRemindConfigDO> configList = overtimeRemindConfigService.getAllOvertimeRemindConfigList(pageReqVO);

        configList.forEach(config -> {

        });
    }
}
