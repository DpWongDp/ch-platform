package com.sn.platform.module.assets.job;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sn.platform.module.assets.dal.dataobject.meteringtool.MeteringToolDO;
import com.sn.platform.module.assets.dal.mysql.meteringtool.MeteringToolMapper;
import com.sn.platform.module.assets.service.tooladjusting.ToolAdjustingService;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 根据失效时间，提前15天生成设备校准记录
 * 每天的凌晨2点执行一次
 * Cron 表达式： 0 0 2 1/1 * ?
 * @author LLD
 * @date 2023/11/9
 */
@Component
@Slf4j
public class GenerateAdjustingRecordJob {

    @Resource
    private ToolAdjustingService toolAdjustingService;
    @Resource
    private MeteringToolMapper meteringToolMapper;

    @XxlJob("generateAdjustingRecordJob")
    public void execute(){
        //全表获取没有生成记录的数据
        List<MeteringToolDO> list = meteringToolMapper.selectList(new LambdaQueryWrapper<MeteringToolDO>()
                .eq(MeteringToolDO::getGenerateState, 0));
        for(MeteringToolDO li : list){
            if(ObjectUtil.isNotEmpty(li.getValidTime())){
                //校验有效期是否在15天之内，是则生成记录
                Duration between = LocalDateTimeUtil.between(LocalDateTime.now(), li.getValidTime());
                if(between.toDays() <= 15){
                    toolAdjustingService.generateRecord(li.getId());
                }
            }
        }
    }
}
