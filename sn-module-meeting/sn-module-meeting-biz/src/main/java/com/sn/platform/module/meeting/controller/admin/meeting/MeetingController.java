package com.sn.platform.module.meeting.controller.admin.meeting;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.*;
import jakarta.validation.*;
import jakarta.servlet.http.*;
import java.util.*;
import java.io.IOException;

import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

import com.sn.platform.framework.excel.core.util.ExcelUtils;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import static com.sn.platform.framework.apilog.core.enums.OperateTypeEnum.*;

import com.sn.platform.module.meeting.controller.admin.meeting.vo.*;
import com.sn.platform.module.meeting.dal.dataobject.meeting.MeetingDO;
import com.sn.platform.module.meeting.service.meeting.MeetingService;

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

}