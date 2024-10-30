package com.sn.platform.module.security.controller.admin.visitrecord;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitRecordDetailVOVisitor;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitRecordPageReqVO;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitRecordRespVO;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitRecordSaveReqVO;
import com.sn.platform.module.security.dal.dataobject.visitrecord.VisitorVisitRecordDO;
import com.sn.platform.module.security.service.visitrecord.VisitorVisitRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 访客到访记录")
@RestController
@RequestMapping("/security/visitor-visit-record")
@Validated
public class VisitorVisitRecordController {

    @Resource
    private VisitorVisitRecordService visitorVisitRecordService;

    @PostMapping("/create")
    @Operation(summary = "创建访客到访记录")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<String> createVisitRecord(@Valid @RequestBody VisitorVisitRecordSaveReqVO createReqVO) {
        return success(visitorVisitRecordService.createVisitRecord(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新访客到访记录")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<Boolean> updateVisitRecord(@Valid @RequestBody VisitorVisitRecordSaveReqVO updateReqVO) {
        visitorVisitRecordService.updateVisitRecord(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除访客到访记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<Boolean> deleteVisitRecord(@RequestParam("id") String id) {
        visitorVisitRecordService.deleteVisitRecord(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得访客到访记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<VisitorVisitRecordDetailVOVisitor> getVisitRecord(@RequestParam("id") String id) {
        VisitorVisitRecordDetailVOVisitor visitRecord = visitorVisitRecordService.getVisitRecord(id);
        return success(visitRecord);
    }

    @GetMapping("/all-list")
    @Operation(summary = "获得全部访客到访记录列表")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<List<VisitorVisitRecordRespVO>> getAllVisitRecordList(@Valid VisitorVisitRecordPageReqVO pageReqVO) {
    List<VisitorVisitRecordDO> result = visitorVisitRecordService.getAllVisitRecordList(pageReqVO);
        return success(BeanUtils.toBean(result, VisitorVisitRecordRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得访客到访记录分页")
    @PreAuthorize("@ss.hasPermission('visitor:appointment:query')")
    public CommonResult<PageResult<VisitorVisitRecordRespVO>> getVisitRecordPage(@Valid VisitorVisitRecordPageReqVO pageReqVO) {
        PageResult<VisitorVisitRecordRespVO> pageResult = visitorVisitRecordService.getVisitRecordPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, VisitorVisitRecordRespVO.class));
    }

}