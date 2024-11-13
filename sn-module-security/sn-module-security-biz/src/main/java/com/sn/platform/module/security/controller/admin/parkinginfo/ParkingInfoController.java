package com.sn.platform.module.security.controller.admin.parkinginfo;

import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.security.controller.admin.parkinginfo.vo.req.ParkingInfoPageReqVO;
import com.sn.platform.module.security.controller.admin.parkinginfo.vo.req.ParkingInfoSaveReqVO;
import com.sn.platform.module.security.controller.admin.parkinginfo.vo.resp.ParkingInfoRespVO;
import com.sn.platform.module.security.controller.admin.parkinginfo.vo.resp.ParkingSpaceRespVO;
import com.sn.platform.module.security.dal.dataobject.parkinginfo.ParkingInfoDO;
import com.sn.platform.module.security.service.parkinginfo.ParkingInfoService;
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

@Tag(name = "管理后台 - 停车场信息")
@RestController
@RequestMapping("/security/parking-info")
@Validated
public class ParkingInfoController {

    @Resource
    private ParkingInfoService parkingInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建停车场信息")
    @PreAuthorize("@ss.hasPermission('security:parking-info:create')")
    public CommonResult<String> createParkingInfo(@Valid @RequestBody ParkingInfoSaveReqVO createReqVO) {
        return success(parkingInfoService.createParkingInfo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新停车场信息")
    @PreAuthorize("@ss.hasPermission('security:parking-info:update')")
    public CommonResult<Boolean> updateParkingInfo(@Valid @RequestBody ParkingInfoSaveReqVO updateReqVO) {
        parkingInfoService.updateParkingInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除停车场信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:parking-info:delete')")
    public CommonResult<Boolean> deleteParkingInfo(@RequestParam("id") String id) {
        parkingInfoService.deleteParkingInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得停车场信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('security:parking-info:query')")
    public CommonResult<ParkingInfoRespVO> getParkingInfo(@RequestParam("id") String id) {
        ParkingInfoDO parkingInfo = parkingInfoService.getParkingInfo(id);
        return success(BeanUtils.toBean(parkingInfo, ParkingInfoRespVO.class));
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部停车场信息列表")
    @PreAuthorize("@ss.hasPermission('security:parking-info:query')")
    public CommonResult<List<ParkingInfoRespVO>> getAllParkingInfoList(@Valid ParkingInfoPageReqVO pageReqVO) {
    List<ParkingInfoDO> result = parkingInfoService.getAllParkingInfoList(pageReqVO);
        return success(BeanUtils.toBean(result, ParkingInfoRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得停车场信息分页")
    @PreAuthorize("@ss.hasPermission('security:parking-info:query')")
    public CommonResult<PageResult<ParkingInfoRespVO>> getParkingInfoPage(@Valid ParkingInfoPageReqVO pageReqVO) {
        PageResult<ParkingInfoDO> pageResult = parkingInfoService.getParkingInfoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ParkingInfoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出停车场信息 Excel")
    @PreAuthorize("@ss.hasPermission('security:parking-info:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportParkingInfoExcel(@Valid ParkingInfoPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ParkingInfoDO> list = parkingInfoService.getParkingInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "停车场信息.xls", "数据", ParkingInfoRespVO.class,
                        BeanUtils.toBean(list, ParkingInfoRespVO.class));
    }

    @GetMapping("/count/space")
    @Operation(summary = "统计停车场车位信息")
    @PreAuthorize("@ss.hasPermission('security:parking-info:query')")
    public CommonResult<ParkingSpaceRespVO> getParkingSpace(){
        return success(parkingInfoService.getParkingSpace());
    }

}