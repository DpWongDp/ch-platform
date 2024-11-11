package com.sn.platform.module.security.controller.admin.personnelaccess;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.req.PersonnelAccessPageReqVO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.resp.PersonnelAccessRespVO;
import com.sn.platform.module.security.service.personnelaccess.PersonnelAccessService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 人员通行Controller类
 * @date 2024/11/7
 */
@Tag(name = "管理后台-人员通行")
@RestController
@RequestMapping("/security/personnel-access")
@Validated
public class PersonnelAccessController {

    @Resource
    private PersonnelAccessService personnelAccessService;

    @GetMapping("/page")
    @Operation(summary = "获得人员通行记录分页")
    public CommonResult<PageResult<PersonnelAccessRespVO>> getRecordPage(@Valid PersonnelAccessPageReqVO pageReqVO){
        return success(personnelAccessService.getRecordPage(pageReqVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出人员通行记录Excel")
    public void exportPersonnelAccessExcel(@Valid PersonnelAccessPageReqVO pageReqVO,
               HttpServletResponse response) throws IOException {
        List<PersonnelAccessRespVO> list = new ArrayList<>();
        PageResult<PersonnelAccessRespVO> recordPage = personnelAccessService.getRecordPage(pageReqVO);
        if (ObjectUtil.isNotNull(recordPage)){
            list = recordPage.getList();
        }
        ExcelUtils.write(response,"人员通行记录.xls","数据",PersonnelAccessRespVO.class, list);
    }


}
