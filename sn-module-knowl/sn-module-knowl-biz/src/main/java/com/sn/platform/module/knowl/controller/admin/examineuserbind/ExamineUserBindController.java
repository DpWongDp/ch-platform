package com.sn.platform.module.knowl.controller.admin.examineuserbind;

import cn.hutool.core.bean.BeanUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.knowl.controller.admin.examineuserbind.vo.*;
import com.sn.platform.module.knowl.convert.examineuserbind.ExamineUserBindConvert;
import com.sn.platform.module.knowl.dal.dataobject.examineuserbind.ExamineUserBindDO;
import com.sn.platform.module.knowl.service.examineuserbind.ExamineUserBindService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;
import static com.sn.platform.framework.web.core.util.WebFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - 考试用户绑定")
@RestController
@Slf4j
@RequestMapping("/knowl/examine-user-bind")
@Validated
public class ExamineUserBindController {

    @Resource
    private ExamineUserBindService examineUserBindService;
    @Resource
    private SpringTemplateEngine springTemplateEngine;

    @PostMapping("/create")
    @Operation(summary = "创建考试用户绑定")
    @PreAuthorize("@ss.hasPermission('knowl:examine-user-bind:create')")
    public CommonResult<Long> createExamineUserBind(@Valid @RequestBody ExamineUserBindCreateReqVO createReqVO) {
        return success(examineUserBindService.createExamineUserBind(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新考试用户绑定")
    @PreAuthorize("@ss.hasPermission('knowl:examine-user-bind:update')")
    public CommonResult<Boolean> updateExamineUserBind(@Valid @RequestBody ExamineUserBindUpdateReqVO updateReqVO) {
        examineUserBindService.updateExamineUserBind(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除考试用户绑定")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('knowl:examine-user-bind:delete')")
    public CommonResult<Boolean> deleteExamineUserBind(@RequestParam("id") Long id) {
        examineUserBindService.deleteExamineUserBind(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量考试用户绑定")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('knowl:examine-user-bind:delete')")
    public CommonResult<Boolean> deleteBatchExamineUserBind(@RequestParam("ids") Set<Long> ids) {
        examineUserBindService.deleteBatchExamineUserBind(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得考试用户绑定")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('knowl:examine-user-bind:query')")
    public CommonResult<ExamineUserBindRespVO> getExamineUserBind(@RequestParam("id") Long id) {
        return success(examineUserBindService.getExamineUserBind(id));
    }

    @GetMapping("/get-examine")
    @Operation(summary = "根据考核计划id获取用户绑定信息")
    @Parameter(name = "examineId", description = "考核计划id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('knowl:examine-user-bind:query')")
    public CommonResult<List<ExamineUserBindRespVO>> getExamineById(@RequestParam("examineId") Long examineId) {
        return success(examineUserBindService.getExamineById(examineId));
    }

    @GetMapping("/list")
    @Operation(summary = "获得考试用户绑定列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('knowl:examine-user-bind:query')")
    public CommonResult<List<ExamineUserBindRespVO>> getExamineUserBindList(@RequestParam("ids") Collection<Long> ids) {
        List<ExamineUserBindDO> list = examineUserBindService.getExamineUserBindList(ids);
        return success(ExamineUserBindConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得考试用户绑定分页")
    @PreAuthorize("@ss.hasPermission('knowl:examine-user-bind:query')")
    public CommonResult<PageResult<ExamineUserBindRespVO>> getExamineUserBindPage(@Valid ExamineUserBindPageReqVO pageVO) {
        pageVO.setLoginUserId(getLoginUserId());
        PageResult<ExamineUserBindRespVO> pageResult = examineUserBindService.getExamineUserBindPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/export/{examineUserBindId}")
    @Operation(summary = "导出用户考试结果 Word")
    @OperateLog(type = EXPORT)
    @Parameter(name = "examineUserBindId", description = "考试用户记录Id")
    public void exportExamineUserBindExcel(@PathVariable("examineUserBindId") Long examineUserBindId,
              HttpServletResponse response) throws IOException {
        final String filename= "ExamineInfoTemplate.xml";
        ExamineUserBindResultVO result = examineUserBindService.getUserExamineResult(examineUserBindId);
        Map<String, Object> variables = BeanUtil.beanToMap(result);
        Context webContext = new Context();
        webContext.setVariables(variables);

        String process = springTemplateEngine.process(filename, webContext);
        // 下载 word
        try (ServletOutputStream output = response.getOutputStream()) {
            byte[] bytes = process.getBytes(StandardCharsets.UTF_8);
            response.setCharacterEncoding("utf-8");
            response.setContentType("application/msword");
            response.setHeader("Access-Control-Expose-Headers", "Content-Disposition");
            response.setHeader("Content-Disposition",
                    "attachment; filename=".concat(
                            new String(URLEncoder.encode(result.getUserName() + "_" + result.getExamineInfoName(), StandardCharsets.UTF_8.displayName())
                                    .getBytes(StandardCharsets.UTF_8), StandardCharsets.UTF_8)).concat(".doc")
            );
            output.write(bytes);
            output.flush();
        } catch (Exception e) {
            log.error("导出文件失败: [{}]", e.getLocalizedMessage(), e);
        }
    }

    @GetMapping("/examine-count")
    @Operation(summary = "报表-统计考核考试数")
    @PreAuthorize("@ss.hasPermission('knowl:examine-user-bind:query')")
    public CommonResult<ExamineInfoCountVO> getExamineInfoCount(){
        return success(examineUserBindService.getExamineInfoCount(getLoginUserId()));
    }

    @GetMapping("/examine-type-count")
    @Operation(summary = "报表-统计考核考试类型")
    @Parameter(name = "countType", description = "统计类型, 0 累计 1 本年", required = true, example = "0")
    public CommonResult<ExamineTypeCountVO> getExamineTypeCount(@RequestParam("countType")
                                                                @NotNull(message = "统计类型不能为空") Integer countType){
        return success(examineUserBindService.getExamineTypeCount(getLoginUserId(), countType));
    }

    @GetMapping("/pass-rate-count")
    @Operation(summary = "报表-统计考核及格率")
    @Parameter(name = "countType", description = "统计类型, 0 累计 1 本年", required = true, example = "0")
    public CommonResult<ExaminePassRateCountVO> getPassRateCount(@RequestParam("countType")
                                                                @NotNull(message = "统计类型不能为空") Integer countType){
        return success(examineUserBindService.getPassRateCount(getLoginUserId(), countType));
    }

    @GetMapping("/push-to-ferry")
    @Operation(summary = "推送考核用户绑定信息到摆渡中间表")
    public CommonResult<Boolean> pushToFerry(@RequestParam("id") Long id){
        return success(examineUserBindService.pushToFerry(id, getLoginUserId()));
    }

}
