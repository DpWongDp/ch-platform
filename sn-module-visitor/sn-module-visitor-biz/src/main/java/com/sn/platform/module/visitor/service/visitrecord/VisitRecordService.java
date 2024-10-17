package com.sn.platform.module.visitor.service.visitrecord;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.visitor.controller.admin.visitrecord.vo.VisitRecordDetailVO;
import com.sn.platform.module.visitor.controller.admin.visitrecord.vo.VisitRecordPageReqVO;
import com.sn.platform.module.visitor.controller.admin.visitrecord.vo.VisitRecordRespVO;
import com.sn.platform.module.visitor.controller.admin.visitrecord.vo.VisitRecordSaveReqVO;
import com.sn.platform.module.visitor.dal.dataobject.visitrecord.VisitRecordDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 访客到访记录 Service 接口
 *
 * @author 系统管理员
 */
public interface VisitRecordService {

    /**
     * 创建访客到访记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createVisitRecord(@Valid VisitRecordSaveReqVO createReqVO);

    /**
     * 更新访客到访记录
     *
     * @param updateReqVO 更新信息
     */
    void updateVisitRecord(@Valid VisitRecordSaveReqVO updateReqVO);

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
    VisitRecordDetailVO getVisitRecord(String id);

    /**
    * 获得所有访客到访记录列表
    *
    * @param pageReqVO 查询参数
    * @return 所有访客到访记录列表
    */
    List<VisitRecordDO> getAllVisitRecordList(VisitRecordPageReqVO pageReqVO);

    /**
     * 获得访客到访记录分页
     *
     * @param pageReqVO 分页查询
     * @return 访客到访记录分页
     */
    PageResult<VisitRecordRespVO> getVisitRecordPage(VisitRecordPageReqVO pageReqVO);

}