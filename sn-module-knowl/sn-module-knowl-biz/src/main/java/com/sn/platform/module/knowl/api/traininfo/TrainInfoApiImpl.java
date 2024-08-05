package com.sn.platform.module.knowl.api.traininfo;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.knowl.api.traininfo.dto.SafetyEducationCountDTO;
import com.sn.platform.module.knowl.dal.mysql.examineinfo.ExamineInfoMapper;
import com.sn.platform.module.knowl.dal.mysql.traininfo.TrainInfoMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;

/**
 * 培训对外 RPC实现服务
 * @author LLD
 * @date 2024/1/18
 */
@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
@Slf4j
public class TrainInfoApiImpl implements TrainInfoApi{

    @Resource
    private TrainInfoMapper trainInfoMapper;
    @Resource
    private ExamineInfoMapper examineInfoMapper;

    @Override
    public CommonResult<SafetyEducationCountDTO> getSafetyEducationCount() {
        SafetyEducationCountDTO dto = new SafetyEducationCountDTO();
        LocalDateTime[] currentYears = LocalDateTimeUtils.currentYear(LocalDateTimeUtil.now());
        dto.setTrainInfoTotal(trainInfoMapper.getTrainCount(null, currentYears));
        dto.setTrainCompletedTotal(trainInfoMapper.getTrainCount(1, currentYears));
        dto.setTrainUncompletedTotal(trainInfoMapper.getTrainCount(2, currentYears));
        dto.setExamineInfoTotal(examineInfoMapper.getExamineCount(null, currentYears));
        dto.setExamineCompletedTotal(examineInfoMapper.getExamineCount(1, currentYears));
        dto.setExamineUncompletedTotal(examineInfoMapper.getExamineCount(2, currentYears));
        return CommonResult.success(dto);
    }
}
