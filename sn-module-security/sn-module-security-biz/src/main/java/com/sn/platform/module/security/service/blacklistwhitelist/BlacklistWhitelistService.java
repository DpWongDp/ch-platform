package com.sn.platform.module.security.service.blacklistwhitelist;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo.BlacklistWhitelistCreateReqVO;
import com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo.BlacklistWhitelistExportReqVO;
import com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo.BlacklistWhitelistPageReqVO;
import com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo.BlacklistWhitelistUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.blacklistwhitelist.BlacklistWhitelistDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 黑白名单管理 Service 接口
 *
 * @author 超级管理员
 */
public interface BlacklistWhitelistService {

    /**
     * 创建黑白名单管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createBlacklistWhitelist(@Valid BlacklistWhitelistCreateReqVO createReqVO);

    /**
     * 更新黑白名单管理
     *
     * @param updateReqVO 更新信息
     */
    void updateBlacklistWhitelist(@Valid BlacklistWhitelistUpdateReqVO updateReqVO);

    /**
     * 删除黑白名单管理
     *
     * @param id 编号
     */
    void deleteBlacklistWhitelist(Long id);

    /**
    * 批量删除黑白名单管理
    * @param ids ids
    */
    void deleteBatchBlacklistWhitelist(Set<Long> ids);

    /**
     * 获得黑白名单管理
     *
     * @param id 编号
     * @return 黑白名单管理
     */
    BlacklistWhitelistDO getBlacklistWhitelist(Long id);

    /**
     * 获得黑白名单管理列表
     *
     * @param ids 编号
     * @return 黑白名单管理列表
     */
    List<BlacklistWhitelistDO> getBlacklistWhitelistList(Collection<Long> ids);

    /**
     * 获得黑白名单管理分页
     *
     * @param pageReqVO 分页查询
     * @return 黑白名单管理分页
     */
    PageResult<BlacklistWhitelistDO> getBlacklistWhitelistPage(BlacklistWhitelistPageReqVO pageReqVO);

    /**
     * 获得黑白名单管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 黑白名单管理列表
     */
    List<BlacklistWhitelistDO> getBlacklistWhitelistList(BlacklistWhitelistExportReqVO exportReqVO);


    /**
    * 获得所有黑白名单管理列表
    *
    * @return 黑白名单管理列表
    */
    List<BlacklistWhitelistDO> getAllBlacklistWhitelistList();
    
    /**
     * 通过 EventAlarm 创建黑白名单
     * @param groupName {@link com.sn.platform.module.security.enums.security.BlackWhiteListGroupEnum} 黑白名单-分组枚举类
     * @param eventAlarmIds {@link com.sn.platform.module.security.dal.dataobject.alarm.AlarmEventDO} 数据 ID 集合
     * @return 创建后数据的 ID 集合
     */
    Set<Long> createBlacklistWhitelistByEventAlarmIds(String groupName, Set<String> eventAlarmIds);
}
