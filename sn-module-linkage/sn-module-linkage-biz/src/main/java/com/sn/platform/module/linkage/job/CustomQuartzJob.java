package com.sn.platform.module.linkage.job;

import com.sn.platform.module.linkage.mq.handler.PresentMessageHandler;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.quartz.DisallowConcurrentExecution;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.quartz.QuartzJobBean;

/**
 * Created by TangXiangLin on 2023-05-31 20:57
 */
@Slf4j
@DisallowConcurrentExecution
public class CustomQuartzJob extends QuartzJobBean {
    @Autowired
    private PresentMessageHandler presentMessageHandler;
    @SneakyThrows
    @Override
    protected void executeInternal(JobExecutionContext jobExecutionContext) throws JobExecutionException {
        log.info("执行定时任务"+jobExecutionContext.getJobDetail().toString());
        presentMessageHandler.deviceSceneConnect(Long.valueOf(jobExecutionContext.getJobDetail().getKey().getGroup()));
        log.info("结束定时任务"+jobExecutionContext.getJobDetail().toString());
    }
}
