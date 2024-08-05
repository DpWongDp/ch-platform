package com.sn.platform.module.security.controller.admin.alarm;

import cn.hutool.core.io.IoUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.bpm.api.task.BpmTaskApi;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.security.controller.admin.alarm.vo.*;
import com.sn.platform.module.security.convert.alarm.AlarmEventConvert;
import com.sn.platform.module.security.dal.dataobject.alarm.AlarmEventDO;
import com.sn.platform.module.security.service.alarm.AlarmEventService;
import com.sn.platform.module.system.api.notify.NotifyMessageSendApi;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Collection;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;
import static com.sn.platform.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static com.sn.platform.module.infra.enums.ErrorCodeConstants.FILE_IS_EMPTY;

@Tag(name = "安全管理 - 安全管理告警")
@RestController
@RequestMapping("/security/alarm-security")
@Validated
@Slf4j
public class AlarmEventController {

    @Resource
    private AlarmEventService alarmEventService;
    @Resource
    private BpmTaskApi bmpTaskApi;
    @Resource
    private NotifyMessageSendApi notifySendApi;
    @Resource
    private FileApi fileApi;

    @PostMapping("/create")
    @Operation(summary = "实时监控-创建安全管理告警")
    @PreAuthorize("@ss.hasPermission('security:alarm-security:create')")
    public CommonResult<String> createAlarmEvent(@Valid @RequestBody AlarmEventCreateReqVO createReqVO) {
        return success(alarmEventService.createAlarmEvent(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "实时监控-处理安全管理告警")
    @PreAuthorize("@ss.hasPermission('security:alarm-security:update')")
    public CommonResult<Boolean> updateAlarmEvent(AlarmEventDealReqVO updateReqVO){
        Long loginUserId = getLoginUserId();
        updateReqVO.setUserId(loginUserId);
        alarmEventService.updateAlarmEvent(updateReqVO);
        return success(true);
    }

    @PutMapping("/update-data")
    @Operation(summary = "实时监控-更新安全管理告警")
    @PreAuthorize("@ss.hasPermission('security:alarm-security:update')")
    public CommonResult<Boolean> updateAlarmEventData(@Valid @RequestBody AlarmEventWebUpdateDataReqVO updateReqVO) {
        alarmEventService.updateAlarmEventData(updateReqVO);
        return success(true);
    }

    @PutMapping("/yth-update-data")
    @Operation(summary = "一体化调用接口更新告警记录")
    public CommonResult<Boolean> updateYthAlarmEventData(@RequestBody AlarmEventYthUpdateDataReqVO updateReqVO) {
        alarmEventService.updateYthAlarmEventData(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "实时监控-删除安全管理告警")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:alarm-security:delete')")
    public CommonResult<Boolean> deleteAlarmEvent(@RequestParam("id") String id) {
        alarmEventService.deleteAlarmEvent(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "实时监控-获得安全管理告警")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('security:alarm-security:query')")
    public CommonResult<AlarmEventRespVO> getAlarmEvent(@RequestParam("id") String id) {
        AlarmEventDO alarmEvent = alarmEventService.getAlarmEvent(id);
        return success(AlarmEventConvert.INSTANCE.convert(alarmEvent));
    }

    @GetMapping("/list")
    @Operation(summary = "实时监控-获得安全管理告警列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('security:alarm-security:query')")
    public CommonResult<List<AlarmEventRespVO>> getAlarmEventList(@RequestParam("ids") Collection<String> ids) {
        List<AlarmEventDO> list = alarmEventService.getAlarmEventList(ids);
        return success(AlarmEventConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "实时监控-获得安全管理告警分页")
    @PreAuthorize("@ss.hasPermission('security:alarm-security:query')")
    public CommonResult<PageResult<AlarmEventRespVO>> getAlarmEventPage(@Valid AlarmEventPageReqVO pageVO) {
        PageResult<AlarmEventDO> pageResult = alarmEventService.getAlarmEventPage(pageVO);
        return success(AlarmEventConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "实时监控-导出安全管理告警 Excel")
    @PreAuthorize("@ss.hasPermission('security:alarm-security:export')")
    @OperateLog(type = EXPORT)
    public void exportAlarmEventExcel(@Valid AlarmEventExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<AlarmEventDO> list = alarmEventService.getAlarmEventList(exportReqVO);
        // 导出 Excel
        List<AlarmEventExcelVO> datas = AlarmEventConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "安全管理告警.xls", "数据", AlarmEventExcelVO.class, datas);
    }

    @RequestMapping(value = "/update-deal", method = {RequestMethod.POST, RequestMethod.PUT}) // 解决 uni-app 不支持 Put 上传文件的问题
    @Operation(summary = "实时监控-上传处理图片")
    public CommonResult<String> updateUserAvatar(@RequestParam("dealFile") MultipartFile file) throws Exception {
        if (file.isEmpty()) {
            throw exception(FILE_IS_EMPTY);
        }
        String file1 = fileApi.createFile(IoUtil.readBytes(file.getInputStream()));
        return success(file1);
    }

    @GetMapping("/alarm-count")
    @Operation(summary = "获得告警记录统计数")
    @PreAuthorize("@ss.hasPermission('security:alarm-security:query')")
    public CommonResult<AlarmInfoCountVO> getTrainInfoCount(@Valid AlarmEventPageReqVO pageVO){
        return success(alarmEventService.getAlarmInfoCount(pageVO));
    }


    @GetMapping("/export-dt-excel")
    @Operation(summary = "实时监控-导出告警记录 Excel")
    @PreAuthorize("@ss.hasPermission('security:alarm-security:export')")
    @OperateLog(type = EXPORT)
    public void exportDtAlarmEventExcel(@Valid AlarmEventExportReqVO exportReqVO,
                                      HttpServletResponse response) throws IOException {
        List<AlarmEventDO> list = alarmEventService.getAlarmEventList(exportReqVO);
        // 导出 Excel
        List<AlarmDtEventExcelVO> datas = AlarmEventConvert.INSTANCE.convertList04(list);
        ExcelUtils.write(response, "告警记录.xls", "数据", AlarmDtEventExcelVO.class, datas);
    }

//    @PostMapping("/test1create")
//    @Operation(summary = "实时监控-创建安全管理告警工单测试 type2误判 1正常, 创建安全管理告警工单测试到处理中 完成status 1,2")
//    public CommonResult<String> createOrder(Integer type, Integer orderType, Integer status) {
//        // 准备参数
//        AlarmEventCreateReqVO reqVO = new AlarmEventCreateReqVO();
//        reqVO.setAlarmType(RandomUtils.nextInt(1, 17));
//        reqVO.setOrderType(orderType);
//        reqVO.setStatus(status);
//        reqVO.setAlarmLevel(RandomUtils.nextInt(1, 2));
//        reqVO.setHandlePhoto(String.valueOf(RandomUtils.nextInt(1, 2)));
//        reqVO.setPhotoUrl(String.valueOf(RandomUtils.nextInt(1, 2)));
//        reqVO.setDevicePlace(String.valueOf(RandomUtils.nextInt(1, 2)));
//        reqVO.setDeviceId(String.valueOf(RandomUtils.nextInt(1, 2)));
//        reqVO.setDevicePlaceId(String.valueOf(RandomUtils.nextInt(1, 2)));
//        reqVO.setEventCode(IdGenerator.getGeneratorId());
//        reqVO.setDeviceName(IdGenerator.getGeneratorId());
//        //误判
//        reqVO.setIsFalse(type);
//        reqVO.setIsOrder(1);
//        reqVO.setDevicePlace(String.valueOf(RandomUtils.nextInt(0, 10)));
//        // 创建流程
//        String alarmEventId = alarmEventService.createAlarmEvent(reqVO);
//        AlarmEventDO alarmEvent = alarmEventService.getAlarmEvent(alarmEventId);
//        AlarmEventDealReqVO updateReqVO = new AlarmEventDealReqVO();
//        BeanUtils.copyProperties(alarmEvent, updateReqVO);
//        // 派单
//        updateReqVO.setStatus(1);
//        // 派单
//        Set<Long> as = new HashSet<>();
//        as.add(1L);
//        updateReqVO.setAssignes(as);
//        updateReqVO.setUserId(1L);
//        BpmTaskTodoPageReqDTO query = new BpmTaskTodoPageReqDTO();
//        query.setProcessInstanceId(alarmEvent.getFlowId());
//        query.setUserId(updateReqVO.getUserId());
//        CommonResult<BpmTaskTodoPageItemRespDTO> taskApi = bmpTaskApi.getTaskApi(query);
//        if (taskApi.isSuccess()) {
//            updateReqVO.setTaskId(taskApi.getData().getId());
//        } else {
//            throw new RuntimeException(taskApi.getMsg());
//        }
//        if (type == 2 && status == 2) {
//            updateReqVO.setStatus(2);
//            alarmEventService.updateAlarmEvent(updateReqVO);
//        } else {
//            if (status == 1 || status == 2) {
//                alarmEventService.updateAlarmEvent(updateReqVO);
//                updateReqVO.setStatus(1);
//            }
//            if (status == 2) {
//                CommonResult<BpmTaskTodoPageItemRespDTO> taskApi1 = bmpTaskApi.getTaskApi(query);
//                updateReqVO.setTaskId(taskApi1.getData().getId());
//                updateReqVO.setStatus(2);
//                alarmEventService.updateAlarmEvent(updateReqVO);
//            }
//        }
//        return success("1");
//    }
}
