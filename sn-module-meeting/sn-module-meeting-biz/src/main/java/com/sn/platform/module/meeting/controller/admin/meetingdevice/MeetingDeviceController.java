package com.sn.platform.module.meeting.controller.admin.meetingdevice;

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

import com.sn.platform.module.meeting.controller.admin.meetingdevice.vo.*;
import com.sn.platform.module.meeting.dal.dataobject.meetingdevice.MeetingDeviceDO;
import com.sn.platform.module.meeting.service.meetingdevice.MeetingDeviceService;

@Tag(name = "管理后台 - 会议室设备绑定关系")
@RestController
@RequestMapping("/meeting/device")
@Validated
public class MeetingDeviceController {

    @Resource
    private MeetingDeviceService deviceService;

    @PostMapping("/create")
    @Operation(summary = "创建会议室设备绑定关系")
    @PreAuthorize("@ss.hasPermission('meeting:device:create')")
    public CommonResult<Long> createDevice(@Valid @RequestBody MeetingDeviceSaveReqVO createReqVO) {
        return success(deviceService.createDevice(createReqVO));
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除会议室设备绑定关系")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('meeting:device:delete')")
    public CommonResult<Boolean> deleteDevice(@Valid @RequestBody MeetingDeviceSaveReqVO createReqVO) {
        deviceService.deleteDevice(createReqVO);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获得会议室设备绑定关系分页")
    @PreAuthorize("@ss.hasPermission('meeting:device:query')")
    public CommonResult<PageResult<MeetingDeviceRespVO>> getDevicePage(@Valid MeetingDevicePageReqVO pageReqVO) {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        PageResult<MeetingDeviceRespVO> pageResult = deviceService.getDevicePage(pageReqVO);
        return success(pageResult);
    }

}