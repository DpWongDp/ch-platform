package com.sn.platform.module.security.service.videobind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.videobind.vo.*;
import com.sn.platform.module.security.dal.dataobject.videobind.VideoBindDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 安全管理摄像绑定 Service 接口
 *
 * @author ZhangHH
 */
public interface VideoBindService {

    /**
     * 创建安全管理摄像绑定
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createVideoBind(@Valid VideoBindCreateReqVO createReqVO);

    /**
     * 更新安全管理摄像绑定
     *
     * @param updateReqVO 更新信息
     */
    void updateVideoBind(@Valid VideoBindUpdateReqVO updateReqVO);

    /**
     * 删除安全管理摄像绑定
     *
     * @param id 编号
     */
    void deleteVideoBind(String id);

    /**
    * 批量删除安全管理摄像绑定
    * @param ids ids
    */
    void deleteBatchVideoBind(Set<String> ids);

    /**
     * 获得安全管理摄像绑定
     *
     * @param id 编号
     * @return 安全管理摄像绑定
     */
    VideoBindDO getVideoBind(String id);

    /**
     * 获得安全管理摄像绑定列表
     *
     * @param ids 编号
     * @return 安全管理摄像绑定列表
     */
    List<VideoBindDO> getVideoBindList(Collection<String> ids);

    /**
     * 获得安全管理摄像绑定分页
     *
     * @param pageReqVO 分页查询
     * @return 安全管理摄像绑定分页
     */
    PageResult<VideoBindDO> getVideoBindPage(VideoBindPageReqVO pageReqVO);

    /**
     * 获得安全管理摄像绑定列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 安全管理摄像绑定列表
     */
    List<VideoBindDO> getVideoBindList(VideoBindExportReqVO exportReqVO);

    /**
     * 更新安全管理摄像绑定
     *
     * @param updateReqVO 更新信息
     */
    void updateVideoBindConfig(@Valid List<VideoBindConfigUpdateReqVO> updateReqVO);

}
