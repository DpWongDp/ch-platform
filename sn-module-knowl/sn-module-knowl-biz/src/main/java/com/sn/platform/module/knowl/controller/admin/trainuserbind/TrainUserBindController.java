package com.sn.platform.module.knowl.controller.admin.trainuserbind;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.knowl.controller.admin.traininfo.vo.TrainInfoRespVO;
import com.sn.platform.module.knowl.controller.admin.trainuserbind.vo.*;
import com.sn.platform.module.knowl.convert.trainuserbind.TrainUserBindConvert;
import com.sn.platform.module.knowl.dal.dataobject.trainuserbind.TrainUserBindDO;
import com.sn.platform.module.knowl.service.trainuserbind.TrainUserBindService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;
import static com.sn.platform.framework.web.core.util.WebFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - 培训用户绑定")
@RestController
@RequestMapping("/knowl/train-user-bind")
@Validated
public class TrainUserBindController {

    @Resource
    private TrainUserBindService trainUserBindService;

    @PostMapping("/create")
    @Operation(summary = "创建培训用户绑定")
    public CommonResult<Long> createTrainUserBind(@Valid @RequestBody TrainUserBindCreateReqVO createReqVO) {
        return success(trainUserBindService.createTrainUserBind(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新培训用户绑定")
    public CommonResult<Boolean> updateTrainUserBind(@Valid @RequestBody TrainUserBindUpdateReqVO updateReqVO) {
        trainUserBindService.updateTrainUserBind(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除培训用户绑定")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteTrainUserBind(@RequestParam("id") Long id) {
        trainUserBindService.deleteTrainUserBind(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量培训用户绑定")
    @Parameter(name = "ids", description = "编号", required = true)
    public CommonResult<Boolean> deleteBatchTrainUserBind(@RequestParam("ids") Set<Long> ids) {
        trainUserBindService.deleteBatchTrainUserBind(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得培训用户绑定")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<TrainUserBindRespVO> getTrainUserBind(@RequestParam("id") Long id) {
        TrainUserBindRespVO trainUserBind = trainUserBindService.getTrainUserBind(id);
        return success(trainUserBind);
    }

    @GetMapping("/get-train")
    @Operation(summary = "根据培训计划Id获得培训用户绑定")
    @Parameter(name = "trainInfoId", description = "培训计划Id", required = true, example = "1024")
    public CommonResult<List<TrainUserBindRespVO>> getTrainUserByTrainInfoId(@RequestParam("trainInfoId") Long trainInfoId) {
        return success(trainUserBindService.getTrainUserByTrainInfoId(trainInfoId));
    }

    @GetMapping("/get-train-user")
    @Operation(summary = "当前用户获取培训数据")
    @Parameter(name = "trainInfoId", description = "培训计划Id", required = true, example = "1024")
    public CommonResult<TrainInfoRespVO> getTrainLoginUser(@RequestParam("trainInfoId") Long trainInfoId) {
        return success(trainUserBindService.getTrainLoginUser(trainInfoId, getLoginUserId()));
    }

    @GetMapping("/list")
    @Operation(summary = "获得培训用户绑定列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    public CommonResult<List<TrainUserBindRespVO>> getTrainUserBindList(@RequestParam("ids") Collection<Long> ids) {
        List<TrainUserBindDO> list = trainUserBindService.getTrainUserBindList(ids);
        return success(TrainUserBindConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得培训用户绑定分页")
    public CommonResult<PageResult<TrainUserBindRespVO>> getTrainUserBindPage(@Valid TrainUserBindPageReqVO pageVO) {
        pageVO.setLoginUserId(getLoginUserId());
        PageResult<TrainUserBindRespVO> pageResult = trainUserBindService.getTrainUserBindPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/export-word")
    @Operation(summary = "导出培训课件Word")
    @OperateLog(type = EXPORT)
    public void exportTrainUserBindWord(@Valid TrainUserBindExportReqVO exportReqVO,HttpServletResponse response)  {
        trainUserBindService.exportTrainCourseware(exportReqVO, response);
    }

    @GetMapping("/course-count")
    @Operation(summary = "报表-获取培训课程数")
    public CommonResult<TrainCourseCountVO> getCourseCount(){
        return success(trainUserBindService.getCourseCount(getLoginUserId()));
    }

    @GetMapping("/train-type-count")
    @Operation(summary = "报表-获取培训类型课程数")
    @Parameter(name = "countType", description = "统计类型, 0 累计 1 本年", required = true, example = "1")
    public CommonResult<TrainTypeCountVO> getTrainTypeCount(@RequestParam("countType")
                                                                @NotNull(message = "统计类型不能为空") Integer countType){
        return success(trainUserBindService.getTrainTypeCount(getLoginUserId(), countType));
    }

    @GetMapping("/train-finished-count")
    @Operation(summary = "报表-获取培训课完成情况数")
    @Parameter(name = "countType", description = "统计类型, 0 累计 1 本年", required = true, example = "1")
    public CommonResult<TrainFinishedCountVO> getTrainFinishedCount(@RequestParam("countType")
                                                                    @NotNull(message = "统计类型不能为空") Integer countType){
        return success(trainUserBindService.getTrainFinishedCount(getLoginUserId(), countType));
    }

    @GetMapping("/push-to-ferry")
    @Operation(summary = "推送培训用户绑定信息到摆渡中间表")
    public CommonResult<Boolean> pushToFerry(@RequestParam("id") Long id){
        return success(trainUserBindService.pushToFerry(id, getLoginUserId()));
    }

}
