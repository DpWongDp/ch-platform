package com.sn.platform.module.knowl.controller.admin.trainquestion;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.knowl.controller.admin.trainquestion.vo.*;
import com.sn.platform.module.knowl.convert.trainquestion.TrainQuestionConvert;
import com.sn.platform.module.knowl.dal.dataobject.trainquestion.TrainQuestionDO;
import com.sn.platform.module.knowl.service.trainquestion.TrainQuestionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.IMPORT;

@Tag(name = "管理后台 - 培训题库")
@RestController
@RequestMapping("/knowl/train-question")
@Validated
public class TrainQuestionController {

    @Resource
    private TrainQuestionService trainQuestionService;

    @GetMapping("/random-question")
    @Operation(summary = "随机获取指定类型题目")
    @Parameters({
            @Parameter(name = "type", description = "题目类型", required = true, example = "1024"),
            @Parameter(name = "number", description = "数量", required = true, example = "1024")
    })
    @PreAuthorize("@ss.hasPermission('knowl:train-question:query')")
    public CommonResult<List<TrainQuestionRespVO>> randomQuestion(@RequestParam("type") Integer type,
                                                                  @RequestParam("number") Integer number){
        return success(trainQuestionService.randomQuestion(type, number));
    }


    @PostMapping("/create")
    @Operation(summary = "创建培训题库")
    @PreAuthorize("@ss.hasPermission('knowl:train-question:create')")
    public CommonResult<Long> createTrainQuestion(@Valid @RequestBody TrainQuestionCreateReqVO createReqVO) {
        return success(trainQuestionService.createTrainQuestion(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新培训题库")
    @PreAuthorize("@ss.hasPermission('knowl:train-question:update')")
    public CommonResult<Boolean> updateTrainQuestion(@Valid @RequestBody TrainQuestionUpdateReqVO updateReqVO) {
        trainQuestionService.updateTrainQuestion(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除培训题库")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('knowl:train-question:delete')")
    public CommonResult<Boolean> deleteTrainQuestion(@RequestParam("id") Long id) {
        trainQuestionService.deleteTrainQuestion(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量培训题库")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('knowl:train-question:delete')")
    public CommonResult<Boolean> deleteBatchTrainQuestion(@RequestParam("ids") Set<Long> ids) {
        trainQuestionService.deleteBatchTrainQuestion(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得培训题库")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('knowl:train-question:query')")
    public CommonResult<TrainQuestionRespVO> getTrainQuestion(@RequestParam("id") Long id) {
        TrainQuestionDO trainQuestion = trainQuestionService.getTrainQuestion(id);
        return success(TrainQuestionConvert.INSTANCE.convert(trainQuestion));
    }

    @GetMapping("/list")
    @Operation(summary = "获得培训题库列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('knowl:train-question:query')")
    public CommonResult<List<TrainQuestionRespVO>> getTrainQuestionList(@RequestParam("ids") Collection<Long> ids) {
        List<TrainQuestionDO> list = trainQuestionService.getTrainQuestionList(ids);
        return success(TrainQuestionConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得培训题库分页")
    @PreAuthorize("@ss.hasPermission('knowl:train-question:query')")
    public CommonResult<PageResult<TrainQuestionRespVO>> getTrainQuestionPage(@Valid TrainQuestionPageReqVO pageVO) {
        PageResult<TrainQuestionDO> pageResult = trainQuestionService.getTrainQuestionPage(pageVO);
        return success(TrainQuestionConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/get-import-template")
    @Operation(summary = "下载题库模板")
    public void importTemplate(HttpServletResponse response) throws IOException {
        List<TrainQuestionImportExeclVO> list = generateImportExcelVO();
        ExcelUtils.write(response, "题库模板.xls", "题库表", TrainQuestionImportExeclVO.class, list);
    }

    private static List<TrainQuestionImportExeclVO> generateImportExcelVO() {
        TrainQuestionImportExeclVO build = TrainQuestionImportExeclVO
                .builder()
                .name("单选示例题目")
                .type(0)
                .optionA("单选选项A")
                .optionB("单选选项B")
                .optionC("单选选项C")
                .optionD("单选选项D")
                .parses("单选答案解析示例")
                .correctAnswer("A")
                .build();
        TrainQuestionImportExeclVO build1 = TrainQuestionImportExeclVO
                .builder()
                .name("多选示例题目")
                .type(1)
                .optionA("多选选项A")
                .optionB("多选选项B")
                .optionC("多选选项C")
                .optionD("多选选项D")
                .optionE("多选选项E")
                .optionF("多选选项F")
                .parses("多选答案解析示例")
                .correctAnswer("A,D,E")
                .build();
        TrainQuestionImportExeclVO build2 = TrainQuestionImportExeclVO
                .builder()
                .name("判断示例题目")
                .type(2)
                .optionA("正确")
                .optionB("错误")
                .parses("多选答案解析示例")
                .correctAnswer("A")
                .build();
        return Arrays.asList(
                build,
                build1,
                build2
        );
    }

    @PostMapping("/import")
    @Operation(summary = "导入知识库-培训题库Excel")
    @PreAuthorize("@ss.hasPermission('knowl:train-question:import')")
    @OperateLog(type = IMPORT)
    @Parameters({
            @Parameter(name = "file", description = "Excel 文件", required = true),
    })
    public CommonResult<String> importFormInfoExcel(@Valid @RequestParam("file") MultipartFile file) throws Exception {
        List<TrainQuestionImportExeclVO> list = ExcelUtils.read(file, TrainQuestionImportExeclVO.class);
        // 导入 Excel
        return success(trainQuestionService.importQuestionList(list));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出培训题库 Excel")
    @PreAuthorize("@ss.hasPermission('knowl:train-question:export')")
    @OperateLog(type = EXPORT)
    public void exportTrainQuestionExcel(@Valid TrainQuestionExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<TrainQuestionDO> list = trainQuestionService.getTrainQuestionList(exportReqVO);
        // 导出 Excel
        List<TrainQuestionExcelVO> datas = TrainQuestionConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "培训题库.xls", "数据", TrainQuestionExcelVO.class, datas);
    }

}
