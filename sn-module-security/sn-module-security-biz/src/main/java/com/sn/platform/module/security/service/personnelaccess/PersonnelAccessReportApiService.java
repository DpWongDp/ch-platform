package com.sn.platform.module.security.service.personnelaccess;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.api.personnelaccess.dto.req.ComeGoIntervalReqDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoIntervalRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoStatisticsRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.PersonnelAccessPageRespDTO;

import java.util.List;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 人员通行报表api Service接口
 * @date 2025/1/3
 */
public interface PersonnelAccessReportApiService {

    /**
     * 根据设备列表统计各类通行记录
     * @param enterDeviceIdList 进的闸机集合
     * @param exitDeviceIdList  出的闸机集合
     * @return 统计数据
     */
    ComeGoStatisticsRespDTO getComeGoStatisticsByDeviceIdList(List<String> enterDeviceIdList, List<String> exitDeviceIdList);


    /**
     * 根据设备列表统计各类通行记录 (缓存直拿版本)
     * @param enterDeviceIdList 进的闸机集合
     * @param exitDeviceIdList  出的闸机集合
     * @return 统计数据
     */
    ComeGoStatisticsRespDTO getComeGoStatisticsByDeviceIdListWithRedis(List<String> enterDeviceIdList, List<String> exitDeviceIdList);

    /**
     * 按日统计人员通行数量
     * @param reqDTO 参数，包括:开始时间、结束时间、通行类型、人员类型、设备id集合
     * @return 统计数据
     */
    List<ComeGoIntervalRespDTO> countComeGoByHour(ComeGoIntervalReqDTO reqDTO);

    /**
     * 人员通行记录分页查询-根据通行时间降序
     * @param pageNo 当前页码
     * @param pageSize 条数
     * @return 分页统计结果
     */
    PageResult<PersonnelAccessPageRespDTO> getPersonnelPageDESC(int pageNo, int pageSize);

    /**
     * 人员通行记录分页查询-查询今日通行记录
     * @param pageNo 当前页码
     * @param pageSize 条数
     * @return 今日通行记录
     */
    PageResult<PersonnelAccessPageRespDTO> getTodayRecordList(int pageNo, int pageSize);

}
