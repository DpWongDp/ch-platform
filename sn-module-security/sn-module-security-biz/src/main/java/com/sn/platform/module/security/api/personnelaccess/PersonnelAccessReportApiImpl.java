package com.sn.platform.module.security.api.personnelaccess;

import cn.hutool.core.bean.BeanUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.api.personnelaccess.dto.req.ComeGoIntervalReqDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoIntervalRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoStatisticsRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.PersonnelAccessPageRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.PersonnelAccessRespDTO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.req.PersonnelAccessPageReqVO;
import com.sn.platform.module.security.controller.admin.personnelaccess.vo.resp.PersonnelAccessRespVO;
import com.sn.platform.module.security.service.personnelaccess.PersonnelAccessReportApiService;
import com.sn.platform.module.security.service.personnelaccess.PersonnelAccessService;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 人员通行记录报表api实现类
 * @date 2025/1/3
 */
@RestController
@Validated
public class PersonnelAccessReportApiImpl implements PersonnelAccessReportApi {

    @Resource
    private PersonnelAccessReportApiService personnelAccessReportApiService;

    @Resource
    private PersonnelAccessService personnelAccessService;

    @Override
    public CommonResult<ComeGoStatisticsRespDTO> getComeGoStatisticsByDeviceIdList(List<String> enterDeviceIdList, List<String> exitDeviceIdList) {
        return success(personnelAccessReportApiService.getComeGoStatisticsByDeviceIdListWithRedis(enterDeviceIdList, exitDeviceIdList));
    }

    @Override
    public CommonResult<List<ComeGoIntervalRespDTO>> countComeGoInterval(ComeGoIntervalReqDTO reqDTO) {
        return success(personnelAccessReportApiService.countComeGoByHour(reqDTO));
    }

    @Override
    public CommonResult<PageResult<PersonnelAccessPageRespDTO>> getPersonnelPageDESC(int pageNo, int pageSize) {
        return success(personnelAccessReportApiService.getPersonnelPageDESC(pageNo, pageSize));
    }

    @Override
    public CommonResult<PageResult<PersonnelAccessPageRespDTO>> getPersonnelPageByDeviceId(String deviceId,
                                                                                           Integer pageNo,
                                                                                           Integer pageSize) {
        // 构造请求对象
        PersonnelAccessPageReqVO reqVO = new PersonnelAccessPageReqVO(deviceId, pageNo, pageSize);

        // 获取分页结果并转换为 DTO 列表
        PageResult<PersonnelAccessRespVO> recordPage = personnelAccessService.getRecordPage(reqVO);
        List<PersonnelAccessPageRespDTO> respDtoList = BeanUtil.copyToList(recordPage.getList(), PersonnelAccessPageRespDTO.class);

        // 返回成功结果
        return success(new PageResult<>(respDtoList, recordPage.getTotal()));
    }

    @Override
    public CommonResult<PageResult<PersonnelAccessRespDTO>> getTodayRecordList(String[] localDateTimes,
                                                                               Integer pageNo,
                                                                               Integer pageSize) {

        // 使用DateTimeFormatter解析字符串为LocalDateTime
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        LocalDateTime[] localDateTimeArray = new LocalDateTime[localDateTimes.length];
        for (int i = 0; i < localDateTimes.length; i++) {
            localDateTimeArray[i] = LocalDateTime.parse(localDateTimes[i], formatter);  // 转换为 LocalDateTime
        }

        PersonnelAccessPageReqVO reqVO = new PersonnelAccessPageReqVO();
        reqVO.setPageNo(pageNo);
        reqVO.setPageSize(pageSize);
        reqVO.setAccessTime(localDateTimeArray);
        PageResult<PersonnelAccessRespVO> recordPage = personnelAccessService.getRecordPage(reqVO);
        List<PersonnelAccessRespVO> respVOList = recordPage.getList();
        List<PersonnelAccessRespDTO> accessRespDTOList = BeanUtil.copyToList(respVOList, PersonnelAccessRespDTO.class);
        return success(new PageResult<>(accessRespDTOList, recordPage.getTotal()));
    }
}
