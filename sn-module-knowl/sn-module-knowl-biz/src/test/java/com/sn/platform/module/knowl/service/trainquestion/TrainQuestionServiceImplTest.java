package com.sn.platform.module.knowl.service.trainquestion;

import cn.hutool.json.JSONObject;
import com.sn.platform.module.knowl.controller.admin.trainpapers.vo.TrainPapersCreateReqVO;
import com.sn.platform.module.knowl.service.trainpapers.TrainPapersServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @author LLD
 * @date 2023/10/26
 */
@SpringBootTest
@Import(TrainPapersServiceImpl.class)
@Slf4j
public class TrainQuestionServiceImplTest {

    @Resource
    private TrainPapersServiceImpl trainPapersService;

    @Test
    public void testCreateTrainPapers(){

        TrainPapersCreateReqVO reqVO = new TrainPapersCreateReqVO();
        reqVO.setName("LLD测试试卷");
        reqVO.setType(0);
        reqVO.setTotal(100);
        reqVO.setState(1);
        reqVO.setPassTotal(60);
        JSONObject content = new JSONObject();

        List<JSONObject> redios = new ArrayList<>();
        JSONObject redio = new JSONObject();
        redio.set("id", 7);
        redio.set("name", "单选示例题目");
        redio.set("content", "{\"A\":\"单选选项A\",\"B\":\"单选选项A\",\"C\":\"单选选项C\",\"D\":\"单选选项D\"}");
        redio.set("correct_answer", "A");
        redio.set("type", 0);
        redios.add(redio);
        content.set("redio", redios);

        List<JSONObject> checkboxs = new ArrayList<>();
        JSONObject checkbox = new JSONObject();
        checkbox.set("id", 8);
        checkbox.set("name", "多选答案解析示例");
        checkbox.set("content", "{\"A\":\"多选选项A\",\"B\":\"多选选项A\",\"C\":\"多选选项C\",\"D\":\"多选选项D\",\"E\":\"多选选项E\",\"F\":\"多选选项F\"}");
        checkbox.set("correct_answer", "A,D,E");
        checkbox.set("type", 1);
        checkboxs.add(checkbox);
        content.set("checkbox", checkboxs);

        List<JSONObject> estimates = new ArrayList<>();
        JSONObject estimate = new JSONObject();
        estimate.set("id", 9);
        estimate.set("name", "判断答案解析示例");
        estimate.set("content", "{\"A\":\"正确\",\"B\":\"正确\"}");
        estimate.set("correct_answer", "A");
        estimate.set("type", 2);
        estimates.add(estimate);
        content.set("estimate", estimates);

        reqVO.setContent(content);

        log.info("新增试卷数据:[{}]", trainPapersService.createTrainPapers(reqVO));
    }
}
