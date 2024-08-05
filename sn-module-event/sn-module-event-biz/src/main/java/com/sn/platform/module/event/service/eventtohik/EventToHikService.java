package com.sn.platform.module.event.service.eventtohik;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.event.controller.admin.eventtohik.vo.EventToHikCreateReqVO;
import com.sn.platform.module.event.controller.admin.eventtohik.vo.EventToHikExportReqVO;
import com.sn.platform.module.event.controller.admin.eventtohik.vo.EventToHikPageReqVO;
import com.sn.platform.module.event.controller.admin.eventtohik.vo.EventToHikUpdateReqVO;
import com.sn.platform.module.event.dal.dataobject.eventtohik.EventToHikDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 事件类型-海康事件编码映射 Service 接口
 *
 * @author ZHH
 */
public interface EventToHikService {

    /**
     * 创建事件类型-海康事件编码映射
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createToHik(@Valid EventToHikCreateReqVO createReqVO);

    /**
     * 更新事件类型-海康事件编码映射
     *
     * @param updateReqVO 更新信息
     */
    void updateToHik(@Valid EventToHikUpdateReqVO updateReqVO);

    /**
     * 删除事件类型-海康事件编码映射
     *
     * @param id 编号
     */
    void deleteToHik(String id);

    /**
    * 批量删除事件类型-海康事件编码映射
    * @param ids ids
    */
    void deleteBatchToHik(Set<String> ids);

    /**
     * 获得事件类型-海康事件编码映射
     *
     * @param id 编号
     * @return 事件类型-海康事件编码映射
     */
    EventToHikDO getToHik(String id);

    /**
     * 获得事件类型-海康事件编码映射列表
     *
     * @param ids 编号
     * @return 事件类型-海康事件编码映射列表
     */
    List<EventToHikDO> getToHikList(Collection<String> ids);

    /**
     * 获得事件类型-海康事件编码映射分页
     *
     * @param pageReqVO 分页查询
     * @return 事件类型-海康事件编码映射分页
     */
    PageResult<EventToHikDO> getToHikPage(EventToHikPageReqVO pageReqVO);

    /**
     * 获得事件类型-海康事件编码映射列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 事件类型-海康事件编码映射列表
     */
    List<EventToHikDO> getToHikList(EventToHikExportReqVO exportReqVO);


    /**
    * 获得所有事件类型-海康事件编码映射列表
    *
    * @return 事件类型-海康事件编码映射列表
    */
    List<EventToHikDO> getAllToHikList();

}
