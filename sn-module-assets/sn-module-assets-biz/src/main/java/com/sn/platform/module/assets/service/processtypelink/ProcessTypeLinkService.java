package com.sn.platform.module.assets.service.processtypelink;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.processtypelink.vo.ProcessTypeLinkCreateReqVO;
import com.sn.platform.module.assets.controller.admin.processtypelink.vo.ProcessTypeLinkExportReqVO;
import com.sn.platform.module.assets.controller.admin.processtypelink.vo.ProcessTypeLinkPageReqVO;
import com.sn.platform.module.assets.controller.admin.processtypelink.vo.ProcessTypeLinkUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.processtypelink.ProcessTypeLinkDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 生产工艺映射 Service 接口
 *
 * @author ZhangHH
 */
public interface ProcessTypeLinkService {

    /**
     * 创建生产工艺映射
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProcessTypeLink(@Valid ProcessTypeLinkCreateReqVO createReqVO);

    /**
     * 更新生产工艺映射
     *
     * @param updateReqVO 更新信息
     */
    void updateProcessTypeLink(@Valid ProcessTypeLinkUpdateReqVO updateReqVO);

    /**
     * 删除生产工艺映射
     *
     * @param id 编号
     */
    void deleteProcessTypeLink(Long id);

    /**
    * 批量删除生产工艺映射
    * @param ids ids
    */
    void deleteBatchProcessTypeLink(Set<Long> ids);

    /**
     * 获得生产工艺映射
     *
     * @param id 编号
     * @return 生产工艺映射
     */
    ProcessTypeLinkDO getProcessTypeLink(Long id);

    /**
     * 获得生产工艺映射列表
     *
     * @param ids 编号
     * @return 生产工艺映射列表
     */
    List<ProcessTypeLinkDO> getProcessTypeLinkList(Collection<Long> ids);

    /**
     * 获得生产工艺映射分页
     *
     * @param pageReqVO 分页查询
     * @return 生产工艺映射分页
     */
    PageResult<ProcessTypeLinkDO> getProcessTypeLinkPage(ProcessTypeLinkPageReqVO pageReqVO);

    /**
     * 获得生产工艺映射列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 生产工艺映射列表
     */
    List<ProcessTypeLinkDO> getProcessTypeLinkList(ProcessTypeLinkExportReqVO exportReqVO);


    /**
    * 获得所有生产工艺映射列表
    *
    * @return 生产工艺映射列表
    */
    List<ProcessTypeLinkDO> getAllProcessTypeLinkList();

}
