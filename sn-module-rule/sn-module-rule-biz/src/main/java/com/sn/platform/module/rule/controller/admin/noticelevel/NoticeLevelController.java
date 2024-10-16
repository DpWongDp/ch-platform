package com.sn.platform.module.rule.controller.admin.noticelevel;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.rule.controller.admin.noticelevel.vo.NoticeLevelPageReqVO;
import com.sn.platform.module.rule.controller.admin.noticelevel.vo.NoticeLevelRespVO;
import com.sn.platform.module.rule.controller.admin.noticelevel.vo.NoticeLevelSaveReqVO;
import com.sn.platform.module.rule.dal.dataobject.noticelevel.NoticeLevelDO;
import com.sn.platform.module.rule.service.noticelevel.NoticeLevelService;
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

@Tag(name = "管理后台 - 告警级别")
@RestController
@RequestMapping("/rule/notice-level")
@Validated
public class NoticeLevelController {

    @Resource
    private NoticeLevelService noticeLevelService;

    @PostMapping("/create")
    @Operation(summary = "创建告警级别")
    @PreAuthorize("@ss.hasPermission('rule:notice-level:create')")
    public CommonResult<String> createNoticeLevel(@Valid @RequestBody NoticeLevelSaveReqVO createReqVO) {
        return success(noticeLevelService.createNoticeLevel(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新告警级别")
    @PreAuthorize("@ss.hasPermission('rule:notice-level:update')")
    public CommonResult<Boolean> updateNoticeLevel(@Valid @RequestBody NoticeLevelSaveReqVO updateReqVO) {
        noticeLevelService.updateNoticeLevel(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除告警级别")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('rule:notice-level:delete')")
    public CommonResult<Boolean> deleteNoticeLevel(@RequestParam("id") String id) {
        noticeLevelService.deleteNoticeLevel(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得告警级别")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('rule:notice-level:query')")
    public CommonResult<NoticeLevelRespVO> getNoticeLevel(@RequestParam("id") String id) {
        NoticeLevelDO noticeLevel = noticeLevelService.getNoticeLevel(id);
        return success(BeanUtils.toBean(noticeLevel, NoticeLevelRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得告警级别分页")
    @PreAuthorize("@ss.hasPermission('rule:notice-level:query')")
    public CommonResult<PageResult<NoticeLevelRespVO>> getNoticeLevelPage(@Valid NoticeLevelPageReqVO pageReqVO) {
        PageResult<NoticeLevelDO> pageResult = noticeLevelService.getNoticeLevelPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, NoticeLevelRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出告警级别 Excel")
    @PreAuthorize("@ss.hasPermission('rule:notice-level:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportNoticeLevelExcel(@Valid NoticeLevelPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<NoticeLevelDO> list = noticeLevelService.getNoticeLevelPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "告警级别.xls", "数据", NoticeLevelRespVO.class,
                        BeanUtils.toBean(list, NoticeLevelRespVO.class));
    }
    
    @GetMapping("/list")
    @Operation(summary = "获得告警级别列表")
    @PreAuthorize("@ss.hasPermission('rule:notice-level:query')")
    public CommonResult<List<NoticeLevelRespVO>> getNoticeLevelList(@Valid NoticeLevelPageReqVO listReqVO) {
        List<NoticeLevelDO> listResult = noticeLevelService.getNoticeLevelList(listReqVO);
        return success(BeanUtils.toBean(listResult, NoticeLevelRespVO.class));
    }
}