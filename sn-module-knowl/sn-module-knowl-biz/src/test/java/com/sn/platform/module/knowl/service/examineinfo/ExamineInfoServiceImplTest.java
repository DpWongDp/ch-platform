package com.sn.platform.module.knowl.service.examineinfo;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.sn.platform.module.knowl.controller.admin.examineinfo.vo.ExamineInfoCreateReqVO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * {@link ExamineInfoServiceImpl} 的单元测试类
 * @author LLD
 * @date 2023/10/25
 */
@SpringBootTest
@Import(ExamineInfoServiceImpl.class)
@Slf4j
public class ExamineInfoServiceImplTest {

    @Resource
    private ExamineInfoServiceImpl examineInfoService;

    @Test
    public void testCreateExamineInfo() throws ParseException {
        // mock 数据
        ExamineInfoCreateReqVO reqVO = new ExamineInfoCreateReqVO();
        List<Long> userIds = new ArrayList<>();
        userIds.add(1L);
        userIds.add(119L);
        reqVO.setUserIds(userIds);
        reqVO.setName("LLD入职考试");
        reqVO.setType(0);
        reqVO.setStartTime(LocalDateTime.now());
        reqVO.setEndTime(LocalDateTimeUtil.of(new SimpleDateFormat("yyyy-MM-dd").parse("2023-10-27")));
        reqVO.setDeptId(103L);
        reqVO.setPapersId(2L);
        reqVO.setPublishState(1);
        reqVO.setPeopleTotal(2);
        log.info("成功创建试卷---->[{}]", examineInfoService.createExamineInfo(reqVO));
    }
}
