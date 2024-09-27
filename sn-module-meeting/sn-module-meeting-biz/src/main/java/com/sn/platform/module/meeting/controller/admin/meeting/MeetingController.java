package com.sn.platform.module.meeting.controller.admin.meeting;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DevicePageReqDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceStatisticsRespDTO;
import com.sn.platform.module.meeting.controller.admin.meeting.vo.MeetingOverviewRespVO;
import com.sn.platform.module.meeting.controller.admin.meeting.vo.MeetingPageReqVO;
import com.sn.platform.module.meeting.controller.admin.meeting.vo.MeetingRespVO;
import com.sn.platform.module.meeting.controller.admin.meeting.vo.MeetingSaveReqVO;
import com.sn.platform.module.meeting.dal.dataobject.meeting.MeetingDO;
import com.sn.platform.module.meeting.service.meeting.MeetingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static com.sn.platform.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 会议室信息管理")
@RestController
@RequestMapping("/meeting/meeting")
@Validated
public class MeetingController {

    @Resource
    private MeetingService meetingService;

    @PostMapping("/create")
    @Operation(summary = "创建会议室信息管理")
    @PreAuthorize("@ss.hasPermission('meeting:meeting:create')")
    public CommonResult<Long> createMeeting(@Valid @RequestBody MeetingSaveReqVO createReqVO) {
        return success(meetingService.createMeeting(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新会议室信息管理")
    @PreAuthorize("@ss.hasPermission('meeting:meeting:update')")
    public CommonResult<Boolean> updateMeeting(@Valid @RequestBody MeetingSaveReqVO updateReqVO) {
        meetingService.updateMeeting(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除会议室信息管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('meeting:meeting:delete')")
    public CommonResult<Boolean> deleteMeeting(@RequestParam("id") Long id) {
        meetingService.deleteMeeting(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得会议室信息管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('meeting:meeting:query')")
    public CommonResult<MeetingRespVO> getMeeting(@RequestParam("id") Long id) {
        MeetingDO meeting = meetingService.getMeeting(id);
        return success(BeanUtils.toBean(meeting, MeetingRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得会议室信息管理分页")
    @PreAuthorize("@ss.hasPermission('meeting:meeting:query')")
    public CommonResult<PageResult<MeetingRespVO>> getMeetingPage(@Valid MeetingPageReqVO pageReqVO) {
        PageResult<MeetingRespVO> pageResult = meetingService.getMeetingPage(pageReqVO);
        return success(pageResult);
    }


    @GetMapping("/list")
    @Operation(summary = "获得会议室信息管理列表")
    @PreAuthorize("@ss.hasPermission('meeting:meeting:query')")
    public CommonResult<List<MeetingRespVO>> getMeetingList(@Valid MeetingPageReqVO pageReqVO) {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MeetingRespVO> pageResult = meetingService.getMeetingPage(pageReqVO).getList();
        return success(pageResult);
    }


    @GetMapping("/export-excel")
    @Operation(summary = "导出会议室信息管理 Excel")
    @PreAuthorize("@ss.hasPermission('meeting:meeting:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportMeetingExcel(@Valid MeetingPageReqVO pageReqVO,
                                   HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MeetingRespVO> list = meetingService.getMeetingPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "会议室信息管理.xls", "数据", MeetingRespVO.class,
                BeanUtils.toBean(list, MeetingRespVO.class));
    }


    @GetMapping("/overview/conference/room")
    @Operation(summary = "会议室概览")
    @PreAuthorize("@ss.hasPermission('meeting:meeting:query')")
    public CommonResult<MeetingOverviewRespVO> getMeetingOverview(@Valid MeetingPageReqVO pageReqVO) {
        MeetingOverviewRespVO meetingOverview = meetingService.getMeetingOverview(pageReqVO);
        return success(meetingOverview);
    }

    @Operation(summary = "统计设备状态")
    @GetMapping("/count-device-state")
    @PreAuthorize("@ss.hasPermission('assets:device:query')")
    public CommonResult<DeviceStatisticsRespDTO> countDeviceState(@Valid DevicePageReqDTO pageVO) {
        DeviceStatisticsRespDTO respDTO = meetingService.countDeviceState(pageVO);
        respDTO.setAlarm(respDTO.getAlarm()==null?0L:respDTO.getAlarm());
        return success(respDTO);
    }

    @GetMapping("/batch/page")
    @Operation(summary = "批量获取设备信息分页")
    @PreAuthorize("@ss.hasPermission('assets:device:query')")
    public CommonResult<PageResult<DeviceRespDTO>> getDevicePageBySpace(@Valid DevicePageReqDTO pageVO) {
        PageResult<DeviceRespDTO> result = meetingService.getDeviceListBatch(pageVO);
        return success(result);
    }

}