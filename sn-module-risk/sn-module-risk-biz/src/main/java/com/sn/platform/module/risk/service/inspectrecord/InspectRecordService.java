package com.sn.platform.module.risk.service.inspectrecord;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.inspectrecord.vo.*;
import com.sn.platform.module.risk.dal.dataobject.inspectrecord.InspectRecordDO;
import com.sn.platform.module.risk.enums.RCountDateTypeEnum;
import jakarta.validation.Valid;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 安全检查记录 Service 接口
 *
 * @author 广西文船
 */
public interface InspectRecordService extends IService<InspectRecordDO> {

    /**
     * 创建安全检查记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInspectRecord(@Valid InspectRecordCreateReqVO createReqVO);

    /**
     * (保存操作)更新安全检查记录
     *
     * @param updateReqVO 更新信息
     */
    void updateInspectRecord(@Valid InspectRecordUpdateReqVO updateReqVO);

    /**
     * 删除安全检查记录
     *
     * @param id 编号
     */
    void deleteInspectRecord(Long id);

    /**
    * 批量删除安全检查记录
    * @param ids ids
    */
    void deleteBatchInspectRecord(Set<Long> ids);

    /**
     * 获得安全检查记录
     *
     * @param id 编号
     * @return 安全检查记录
     */
    InspectRecordDO getInspectRecord(Long id);

    /**
     * 获得安全检查记录列表
     *
     * @param ids 编号
     * @return 安全检查记录列表
     */
    List<InspectRecordDO> getInspectRecordList(Collection<Long> ids);

    /**
     * 获得安全检查记录分页
     *
     * @param pageReqVO 分页查询
     * @return 安全检查记录分页
     */
    PageResult<InspectRecordDO> getInspectRecordPage(InspectRecordPageReqVO pageReqVO);

    /**
     * 获得安全检查记录列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 安全检查记录列表
     */
    List<InspectRecordDO> getInspectRecordList(InspectRecordExportReqVO exportReqVO);

    /**
     * (提交操作)更新安全检查记录
     * 提交操作还会生成隐患处理记录
     * @param updateReqVO 更新信息
     */
    void submitInspectRecord(@Valid InspectRecordUpdateReqVO updateReqVO);
    
    /**
     * 填充安全检查记录细节信息
     * @param result 待填充的VO
     */
    void fillDetail(InspectRecordRespVO result);
    
    /**
     * 今日检查记录
     * @param today 今日时间
     * @return RInspectRecordCountRespVO
     */
    RInspectRecordCountRespVO countTodayInspectRecord(LocalDateTime[] today);
    
    /**
     * 报表-检查结果
     * @param countType 统计类型(week/month/year)
     * @return 合格率（百分数值部分）
     */
    RInspectRecordInspectResultRespVO countInspectRecordResultRate(RCountDateTypeEnum countType);
    
    /**
     * 报表-检查问题整改情况
     * @param countType 统计类型(week/month/year)
     * @return RReformRespVO
     */
    RReformRespVO countReformResultByType(RCountDateTypeEnum countType);
    
    /**
     * 报表-安全检查记录趋势
     * @param countType 统计类型(recently-7days,recently-30days,recently-12months)
     * @return RInspectRecordTrendRespVO
     */
    List<RInspectRecordTrendRespVO> trendReformResultByTime(RCountDateTypeEnum countType);
}
