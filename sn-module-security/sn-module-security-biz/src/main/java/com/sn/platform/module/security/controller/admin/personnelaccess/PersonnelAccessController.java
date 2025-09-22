package com.sn.platform.module.security.controller.admin.personnelaccess;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.DateUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.excel.PersonnelAccessExcelVO;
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
import java.util.TimeZone;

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
        pageReqVO.setPageNo(1);
        pageReqVO.setPageSize(5000);
        PageResult<PersonnelAccessRespVO> recordPage = personnelAccessService.getRecordPage(pageReqVO);
        if (ObjectUtil.isNotNull(recordPage)){
            list = recordPage.getList();
        }
        List<PersonnelAccessExcelVO> excelList = list.stream().map(
                record -> {
                    PersonnelAccessExcelVO excel = BeanUtil.toBean(record, PersonnelAccessExcelVO.class);
                    //将时间戳处理成日期字符串
                    excel.setAccessTime(
                            DateUtil.format(
                                    DateUtil.date(record.getAccessTime()).setTimeZone(TimeZone.getTimeZone("Asia/Shanghai")),
                                    DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND
                            )
                    );
                    return excel;
                }
        ).toList();
        ExcelUtils.write(response,"人员通行记录.xls","数据",PersonnelAccessExcelVO.class, excelList);
    }


}
