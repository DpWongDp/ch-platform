package com.sn.platform.module.rule.service.noticelevel;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rule.controller.admin.noticelevel.vo.NoticeLevelPageReqVO;
import com.sn.platform.module.rule.controller.admin.noticelevel.vo.NoticeLevelSaveReqVO;
import com.sn.platform.module.rule.dal.dataobject.noticelevel.NoticeLevelDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 告警级别 Service 接口
 *
 * @author laona
 */
public interface NoticeLevelService {

    /**
     * 创建告警级别
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createNoticeLevel(@Valid NoticeLevelSaveReqVO createReqVO);

    /**
     * 更新告警级别
     *
     * @param updateReqVO 更新信息
     */
    void updateNoticeLevel(@Valid NoticeLevelSaveReqVO updateReqVO);

    /**
     * 删除告警级别
     *
     * @param id 编号
     */
    void deleteNoticeLevel(String id);

    /**
     * 获得告警级别
     *
     * @param id 编号
     * @return 告警级别
     */
    NoticeLevelDO getNoticeLevel(String id);

    /**
     * 获得告警级别分页
     *
     * @param pageReqVO 分页查询
     * @return 告警级别分页
     */
    PageResult<NoticeLevelDO> getNoticeLevelPage(NoticeLevelPageReqVO pageReqVO);
    
    /**
     * 获取告警级别列表
     */
    List<NoticeLevelDO> getNoticeLevelList(NoticeLevelPageReqVO listReqVO);
}