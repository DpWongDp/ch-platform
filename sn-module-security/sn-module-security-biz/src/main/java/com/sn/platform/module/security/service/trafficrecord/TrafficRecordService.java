package com.sn.platform.module.security.service.trafficrecord;

import com.sn.platform.framework.common.pojo.echarts.SimpleEcharts;
import com.sn.platform.framework.es.doc.TrafficRecordDocument;
import com.sn.platform.module.security.api.common.ESScrollPageResult;
import com.sn.platform.module.security.controller.admin.trafficrecord.vo.TrafficRecordCreateReqVO;
import com.sn.platform.module.security.controller.admin.trafficrecord.vo.TrafficRecordExportReqVO;
import com.sn.platform.module.security.controller.admin.trafficrecord.vo.TrafficRecordPageReqVO;
import com.sn.platform.module.security.controller.admin.trafficrecord.vo.TrafficRecordUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.trafficrecord.TrafficRecordDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 通行记录 Service 接口
 *
 * @author ZhangHH
 */
public interface TrafficRecordService {

    /**
     * 创建通行记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createTrafficRecord(@Valid TrafficRecordCreateReqVO createReqVO);

    /**
     * 更新通行记录
     *
     * @param updateReqVO 更新信息
     */
    void updateTrafficRecord(@Valid TrafficRecordUpdateReqVO updateReqVO);

    /**
     * 删除通行记录
     *
     * @param id 编号
     */
    void deleteTrafficRecord(String id);

    /**
     * 获得通行记录
     *
     * @param id 编号
     * @return 通行记录
     */
    TrafficRecordDO getTrafficRecord(String id);

    /**
     * 获得通行记录列表
     *
     * @param ids 编号
     * @return 通行记录列表
     */
    List<TrafficRecordDO> getTrafficRecordList(Collection<String> ids);

    /**
     * 获得通行记录分页
     *
     * @param pageReqVO 分页查询
     * @return 通行记录分页
     */
    ESScrollPageResult<TrafficRecordDO> getTrafficRecordPage(TrafficRecordPageReqVO pageReqVO);

    /**
     * 获得通行记录列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 通行记录列表
     */
    List<TrafficRecordDO> getTrafficRecordList(TrafficRecordExportReqVO exportReqVO);

    List<Map<String, Object>> getPersonTrafficByDay();

    List<Map<String, Object>> getPersonTrafficByMonth();

    List<Map<String, Object>> getPersonTrafficByWeek();

    SimpleEcharts countByPassTypePastTwelveMonth();

    List<Map<String, Object>> countTrafficStatisticsByTime(Map<String, Object> params);

    /**
     * 批量删除通行记录
     *
     * @param ids 编号
     * @return 通行记录
     */
    @Deprecated
    void deleteTrafficRecordBatch(String ids);

    /**
     * 批量新增通行记录
     *
     * @param createReqVO 实体
     * @return 通行记录
     */
    void createTrafficRecordBatch(List<TrafficRecordCreateReqVO> createReqVO);


    /**
     * 批量更新通行记录
     *
     * @param updateReqVO 实体
     * @return 通行记录
     */
    @Deprecated
    void updateTrafficRecordBatch(List<TrafficRecordUpdateReqVO> updateReqVO);

    /**
     * 获取最新一条门禁事件
     * @return
     */
    TrafficRecordDO getTheLatestData();

    ESScrollPageResult<TrafficRecordDocument> trafficRecordPageList(TrafficRecordPageReqVO pageReqVO, String beginTime, String endTime);
}
