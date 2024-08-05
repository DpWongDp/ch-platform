package com.sn.platform.module.security.controller.admin.videobind;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.security.controller.admin.videobind.vo.*;
import com.sn.platform.module.security.convert.videobind.VideoBindConvert;
import com.sn.platform.module.security.dal.dataobject.videobind.VideoBindDO;
import com.sn.platform.module.security.service.videobind.VideoBindService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "安全管理 - 安全管理摄像绑定")
@RestController
@RequestMapping("/security/video-bind")
@Validated
public class VideoBindController {

    @Resource
    private VideoBindService videoBindService;

    @PostMapping("/create")
    @Operation(summary = "创建安全管理摄像绑定")
    @PreAuthorize("@ss.hasPermission('security:video-bind:create')")
    public CommonResult<String> createVideoBind(@Valid @RequestBody VideoBindCreateReqVO createReqVO) {
        return success(videoBindService.createVideoBind(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新安全管理摄像绑定")
    @PreAuthorize("@ss.hasPermission('security:video-bind:update')")
    public CommonResult<Boolean> updateVideoBind(@Valid @RequestBody VideoBindUpdateReqVO updateReqVO) {
        videoBindService.updateVideoBind(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除安全管理摄像绑定")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:video-bind:delete')")
    public CommonResult<Boolean> deleteVideoBind(@RequestParam("id") String id) {
        videoBindService.deleteVideoBind(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量安全管理摄像绑定")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:video-bind:delete')")
    public CommonResult<Boolean> deleteBatchVideoBind(@RequestParam("ids") Set<String> ids) {
        videoBindService.deleteBatchVideoBind(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得安全管理摄像绑定")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('security:video-bind:query')")
    public CommonResult<VideoBindRespVO> getVideoBind(@RequestParam("id") String id) {
        VideoBindDO videoBind = videoBindService.getVideoBind(id);
        return success(VideoBindConvert.INSTANCE.convert(videoBind));
    }

    @GetMapping("/list")
    @Operation(summary = "获得安全管理摄像绑定列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('security:video-bind:query')")
    public CommonResult<List<VideoBindRespVO>> getVideoBindList(@RequestParam("ids") Collection<String> ids) {
        List<VideoBindDO> list = videoBindService.getVideoBindList(ids);
        return success(VideoBindConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得安全管理摄像绑定分页")
    @PreAuthorize("@ss.hasPermission('security:video-bind:query')")
    public CommonResult<PageResult<VideoBindRespVO>> getVideoBindPage(@Valid VideoBindPageReqVO pageVO) {
        PageResult<VideoBindDO> pageResult = videoBindService.getVideoBindPage(pageVO);
        return success(VideoBindConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出安全管理摄像绑定 Excel")
    @PreAuthorize("@ss.hasPermission('security:video-bind:export')")
    @OperateLog(type = EXPORT)
    public void exportVideoBindExcel(@Valid VideoBindExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<VideoBindDO> list = videoBindService.getVideoBindList(exportReqVO);
        // 导出 Excel
        List<VideoBindExcelVO> datas = VideoBindConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "安全管理摄像绑定.xls", "数据", VideoBindExcelVO.class, datas);
    }

    @PutMapping("/config")
    @Operation(summary = "视频编辑-创建更新安全管理摄像绑定")
    @PreAuthorize("@ss.hasPermission('security:video-bind:config')")
    public CommonResult<Boolean> updateVideoBindConfig(@Valid @RequestBody List<VideoBindConfigUpdateReqVO> updateReqVO) {
        videoBindService.updateVideoBindConfig(updateReqVO);
        return success(true);
    }

    @GetMapping("/url-list")
    @Operation(summary = "视频编辑-获得安全管理摄像绑定URL列表")
    @PreAuthorize("@ss.hasPermission('security:video-bind:query')")
    public CommonResult<List<VideoBindRespVO>> getVideoBindUrlList(@Valid VideoBindExportReqVO videoBindExportReqVO) {
        List<VideoBindDO> list = videoBindService.getVideoBindList(videoBindExportReqVO);
        List<VideoBindRespVO> videoBindRespVOS = VideoBindConvert.INSTANCE.convertList(list);
        return success(videoBindRespVOS);
    }

    @GetMapping("/all-list")
    @Operation(summary = "视频编辑-获得安全管理摄像绑定列表(所有)视频流地址")
    @PreAuthorize("@ss.hasPermission('security:video-bind:query')")
    public CommonResult<VideoBindListVO> getVideoBindListAll(@Valid VideoBindExportReqVO videoBindExportReqVO) {
        VideoBindListVO result = new VideoBindListVO();
        List<String> re = new ArrayList<>();
        List<VideoBindDO> list = videoBindService.getVideoBindList(videoBindExportReqVO);
        //用户无绑定关系默认显示admin视频列表
        if (list.size() == 0) {
            videoBindExportReqVO.setUserId(String.valueOf(1L));
            list = videoBindService.getVideoBindList(videoBindExportReqVO);
        }
        if (list.size() > 0) {
            List<VideoBindRespVO> videoBindRespVOS = VideoBindConvert.INSTANCE.convertList(list);
            re = videoBindRespVOS.stream().map(VideoBindRespVO::getDeviceId).collect(Collectors.toList());
            result.setPollTime(videoBindRespVOS.get(0).getPollTime());
            result.setVideoList(re);
        }
        return success(result);
    }
}
