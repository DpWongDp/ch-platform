package com.sn.platform.module.security.service.defaultvideobind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.defaultvideobind.vo.*;
import com.sn.platform.module.security.dal.dataobject.defaultvideobind.DefaultVideoBindDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 安全管理默认摄像选择 Service 接口
 *
 * @author ZhangHH
 */
public interface DefaultVideoBindService {

    /**
     * 创建安全管理默认摄像选择
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createDefaultVideoBind(@Valid DefaultVideoBindCreateReqVO createReqVO);

    /**
     * 更新安全管理默认摄像选择
     *
     * @param updateReqVO 更新信息
     */
    void updateDefaultVideoBind(@Valid DefaultVideoBindUpdateReqVO updateReqVO);

    /**
     * 删除安全管理默认摄像选择
     *
     * @param id 编号
     */
    void deleteDefaultVideoBind(String id);

    /**
    * 批量删除安全管理默认摄像选择
    * @param ids ids
    */
    void deleteBatchDefaultVideoBind(Set<String> ids);

    /**
     * 获得安全管理默认摄像选择
     *
     * @param id 编号
     * @return 安全管理默认摄像选择
     */
    DefaultVideoBindDO getDefaultVideoBind(String id);

    /**
     * 获得安全管理默认摄像选择列表
     *
     * @param ids 编号
     * @return 安全管理默认摄像选择列表
     */
    List<DefaultVideoBindDO> getDefaultVideoBindList(Collection<String> ids);

    /**
     * 获得安全管理默认摄像选择分页
     *
     * @param pageReqVO 分页查询
     * @return 安全管理默认摄像选择分页
     */
    PageResult<DefaultVideoBindDO> getDefaultVideoBindPage(DefaultVideoBindPageReqVO pageReqVO);

    /**
     * 获得安全管理默认摄像选择列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 安全管理默认摄像选择列表
     */
    List<DefaultVideoBindDO> getDefaultVideoBindList(DefaultVideoBindExportReqVO exportReqVO);

    void updateDefaultVideoBindConfig(@Valid DefaultVideoBindConfigReqVO updateReqVO);
}
