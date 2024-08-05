package com.sn.platform.module.maintenance.service.rotaduty;

import cn.hutool.json.JSONArray;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.rotaduty.vo.*;
import com.sn.platform.module.maintenance.dal.dataobject.rotaduty.RotaDutyDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 值班管理 Service 接口
 *
 * @author 广西文船
 */
public interface RotaDutyService {

    /**
     * 创建值班管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createRotaDuty(@Valid RotaDutyCreateReqVO createReqVO);

    /**
     * 更新值班管理
     *
     * @param updateReqVO 更新信息
     */
    void updateRotaDuty(@Valid RotaDutyUpdateReqVO updateReqVO);

    /**
     * 删除值班管理
     *
     * @param id 编号
     */
    void deleteRotaDuty(Long id);

    /**
    * 批量删除值班管理
    * @param ids ids
    */
    void deleteBatchRotaDuty(Set<Long> ids);

    /**
     * 获得值班管理
     *
     * @param id 编号
     * @return 值班管理
     */
    RotaDutyDO getRotaDuty(Long id);

    /**
     * 获得值班管理列表
     *
     * @param ids 编号
     * @return 值班管理列表
     */
    List<RotaDutyDO> getRotaDutyList(Collection<Long> ids);

    /**
     * 获得值班管理分页
     *
     * @param pageReqVO 分页查询
     * @return 值班管理分页
     */
    PageResult<RotaDutyDO> getRotaDutyPage(RotaDutyPageReqVO pageReqVO);

    /**
     * 获得值班管理分页
     *
     * @param pageReqVO 分页查询
     * @return 值班管理分页
     */
    PageResult<RotaDutyRespVO> getRotaDutyPageByRespVO(RotaDutyPageReqVO pageReqVO);
    /**
     * 获得值班管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 值班管理列表
     */
    List<RotaDutyDO> getRotaDutyList(RotaDutyExportReqVO exportReqVO);


    /**
    * 获得所有值班管理列表
    *
    * @return 值班管理列表
    */
    List<RotaDutyDO> getAllRotaDutyList();

    /**
     * 根据日期获取当月值班人员数量统计列表
     *
     * @param yearMonth 日期(2023-11)
     * @return 当月值班人员数量统计列表
     */
    JSONArray getRotaDutyByMonth(String yearMonth);
    /**
     * 根据日期获取不同班次类型的值班人员列表
     *
     * @param date 日期(2023-11-27 16:25:29)
     * @return 不同班次类型的值班人员列表
     */
    List getAllRotaDutyByday(String date);
    /**
     * 根据日期获取不同班次类型的值班人员列表(安全态势)
     *
     * @param date 日期(2023-11-27 16:25:29)
     * @return 全部的值班人员列表
     */
     List<RotaDutyRespVO> getSituationRotaDutyByday(String date);
}
