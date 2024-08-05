package com.sn.platform.module.risk.service.inspectrecordprojectbind;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindPageReqVO;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectrecordprojectbind.InspectRecordProjectBindDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 安全检查记录关系 Service 接口
 *
 * @author 超级管理员
 */
public interface InspectRecordProjectBindService extends IService<InspectRecordProjectBindDO> {

    /**
     * 创建安全检查记录关系
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInspectRecordProjectBind(@Valid InspectRecordProjectBindCreateReqVO createReqVO);

    /**
     * 更新安全检查记录关系
     *
     * @param updateReqVO 更新信息
     */
    void updateInspectRecordProjectBind(@Valid InspectRecordProjectBindUpdateReqVO updateReqVO);

    /**
     * 删除安全检查记录关系
     *
     * @param id 编号
     */
    void deleteInspectRecordProjectBind(Long id);

    /**
    * 批量删除安全检查记录关系
    * @param ids ids
    */
    void deleteBatchInspectRecordProjectBind(Set<Long> ids);

    /**
     * 获得安全检查记录关系
     *
     * @param id 编号
     * @return 安全检查记录关系
     */
    InspectRecordProjectBindDO getInspectRecordProjectBind(Long id);

    /**
     * 获得安全检查记录关系列表
     *
     * @param ids 编号
     * @return 安全检查记录关系列表
     */
    List<InspectRecordProjectBindDO> getInspectRecordProjectBindList(Collection<Long> ids);

    /**
     * 获得安全检查记录关系分页
     *
     * @param pageReqVO 分页查询
     * @return 安全检查记录关系分页
     */
    PageResult<InspectRecordProjectBindDO> getInspectRecordProjectBindPage(InspectRecordProjectBindPageReqVO pageReqVO);

    /**
     * 获得安全检查记录关系列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 安全检查记录关系列表
     */
    List<InspectRecordProjectBindDO> getInspectRecordProjectBindList(InspectRecordProjectBindExportReqVO exportReqVO);


    /**
    * 获得所有安全检查记录关系列表
    *
    * @return 安全检查记录关系列表
    */
    List<InspectRecordProjectBindDO> getAllInspectRecordProjectBindList();
    
    /**
     * 通过安全检查记录 ID 获取安全检查记录关系列表
     * @param recordId 安全检查记录 ID
     * @return 安全检查记录关系列表
     */
    List<InspectRecordProjectBindDO> getInspectRecordProjectBindByRecordId(Long recordId);

}
