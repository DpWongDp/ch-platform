package com.sn.platform.module.knowl.job;

import com.sn.platform.module.knowl.service.examineinfo.ExamineInfoService;
import com.sn.platform.module.knowl.service.examineuserbind.ExamineUserBindService;
import com.sn.platform.module.knowl.service.traininfo.TrainInfoService;
import com.sn.platform.module.knowl.service.trainuserbind.TrainUserBindService;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

/**
 * 考核计划定时器
 * @author LLD
 * @date 2023/10/27
 */
@Component
@Slf4j
public class ExamineInfoJob {

    @Resource
    private ExamineInfoService examineInfoService;
    @Resource
    private ExamineUserBindService examineUserBindService;
    @Resource
    private TrainInfoService trainInfoService;
    @Resource
    private TrainUserBindService trainUserBindService;

    /**
     * 全表更新考核状态
     * 全表更新试卷参考状态
     * 全表更新培训状态
     * 这个更新时间比较短，可以定时每5分钟执行一次
     */
    @XxlJob("updateExamineStateJob")
    public void updateExamineStateJob(){
        examineInfoService.batchExamineState();
        log.debug("全表更新考核状态成功！");

        examineUserBindService.batchPapersState();
        log.debug("全表更新试卷状态成功！");

        trainInfoService.batchTrainState();
        trainUserBindService.batchTrainFinished();
        log.debug("全表更新培训状态成功！");
    }
}
