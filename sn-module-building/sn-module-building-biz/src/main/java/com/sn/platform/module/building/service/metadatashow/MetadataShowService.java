package com.sn.platform.module.building.service.metadatashow;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.metadatashow.vo.MetadataShowPageReqVO;
import com.sn.platform.module.building.controller.admin.metadatashow.vo.MetadataShowSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.metadatashow.MetadataShowDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 信息发布节目 Service 接口
 *
 * @author laona
 * @date 2024年12月16日
 */
public interface MetadataShowService extends IService<MetadataShowDO> {

    /**
     * 创建信息发布节目
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createMetadataShow(@Valid MetadataShowSaveReqVO createReqVO);

    /**
     * 更新信息发布节目
     *
     * @param updateReqVO 更新信息
     */
    void updateMetadataShow(@Valid MetadataShowSaveReqVO updateReqVO);

    /**
     * 删除信息发布节目
     *
     * @param id 编号
     */
    void deleteMetadataShow(String id);

    /**
     * 获得信息发布节目
     *
     * @param id 编号
     * @return 信息发布节目
     */
    MetadataShowDO getMetadataShow(String id);

    /**
    * 获得所有信息发布节目列表
    *
    * @param pageReqVO 查询参数
    * @return 所有信息发布节目列表
    */
    List<MetadataShowDO> getAllMetadataShowList(MetadataShowPageReqVO pageReqVO);

    /**
     * 获得信息发布节目分页
     *
     * @param pageReqVO 分页查询
     * @return 信息发布节目分页
     */
    PageResult<MetadataShowDO> getMetadataShowPage(MetadataShowPageReqVO pageReqVO);

    /**
     * 批量创建信息发布节目
     *
     * @param createReqVOList 创建信息
     * @return 成功的数量
     */
    Boolean createBatchMetadataShow(@Valid List<MetadataShowSaveReqVO> createReqVOList);
}