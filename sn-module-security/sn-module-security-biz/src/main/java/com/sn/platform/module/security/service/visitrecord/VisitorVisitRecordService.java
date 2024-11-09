package com.sn.platform.module.security.service.visitrecord;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.appointment.vo.VisitRecordRespVO;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitRecordDetailVOVisitor;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitRecordPageReqVO;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitRecordRespVO;
import com.sn.platform.module.security.controller.admin.visitrecord.vo.VisitorVisitRecordSaveReqVO;
import com.sn.platform.module.security.dal.dataobject.visitrecord.VisitorVisitRecordDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 访客到访记录 Service 接口
 *
 * @author 系统管理员
 */
public interface VisitorVisitRecordService {

    /**
     * 创建访客到访记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createVisitRecord(@Valid VisitorVisitRecordSaveReqVO createReqVO);

    /**
     * 更新访客到访记录
     *
     * @param updateReqVO 更新信息
     */
    void updateVisitRecord(@Valid VisitorVisitRecordSaveReqVO updateReqVO);

    /**
     * 删除访客到访记录
     *
     * @param id 编号
     */
    void deleteVisitRecord(String id);

    /**
     * 获得访客到访记录
     *
     * @param id 编号
     * @return 访客到访记录
     */
    VisitorVisitRecordDetailVOVisitor getVisitRecord(String id);

    /**
    * 获得所有访客到访记录列表
    *
    * @param pageReqVO 查询参数
    * @return 所有访客到访记录列表
    */
    List<VisitorVisitRecordDO> getAllVisitRecordList(VisitorVisitRecordPageReqVO pageReqVO);

    /**
     * 获得访客到访记录分页
     *
     * @param pageReqVO 分页查询
     * @return 访客到访记录分页
     */
    PageResult<VisitorVisitRecordRespVO> getVisitRecordPage(VisitorVisitRecordPageReqVO pageReqVO);

    /**
     * 今日到访列表
     * @return 列表结果
     */
    List<VisitRecordRespVO> getTodayVisitRecord();
}