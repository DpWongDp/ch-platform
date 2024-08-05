package com.sn.platform.module.rules.service.scriptnodetable;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.scriptnodetable.vo.ScriptNodeTableCreateReqVO;
import com.sn.platform.module.rules.controller.admin.scriptnodetable.vo.ScriptNodeTableExportReqVO;
import com.sn.platform.module.rules.controller.admin.scriptnodetable.vo.ScriptNodeTablePageReqVO;
import com.sn.platform.module.rules.controller.admin.scriptnodetable.vo.ScriptNodeTableUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.scriptnodetable.ScriptNodeTableDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 规则引擎脚本节点 Service 接口
 *
 * @author 超级管理员
 */
public interface ScriptNodeTableService {

    /**
     * 创建规则引擎脚本节点
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createScriptNodeTable(@Valid ScriptNodeTableCreateReqVO createReqVO);

    /**
     * 更新规则引擎脚本节点
     *
     * @param updateReqVO 更新信息
     */
    void updateScriptNodeTable(@Valid ScriptNodeTableUpdateReqVO updateReqVO);

    /**
     * 删除规则引擎脚本节点
     *
     * @param id 编号
     */
    void deleteScriptNodeTable(String id);

    /**
    * 批量删除规则引擎脚本节点
    * @param ids ids
    */
    void deleteBatchScriptNodeTable(Set<String> ids);

    /**
     * 获得规则引擎脚本节点
     *
     * @param id 编号
     * @return 规则引擎脚本节点
     */
    ScriptNodeTableDO getScriptNodeTable(String id);

    /**
     * 获得规则引擎脚本节点列表
     *
     * @param ids 编号
     * @return 规则引擎脚本节点列表
     */
    List<ScriptNodeTableDO> getScriptNodeTableList(Collection<String> ids);

    /**
     * 获得规则引擎脚本节点分页
     *
     * @param pageReqVO 分页查询
     * @return 规则引擎脚本节点分页
     */
    PageResult<ScriptNodeTableDO> getScriptNodeTablePage(ScriptNodeTablePageReqVO pageReqVO);

    /**
     * 获得规则引擎脚本节点列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 规则引擎脚本节点列表
     */
    List<ScriptNodeTableDO> getScriptNodeTableList(ScriptNodeTableExportReqVO exportReqVO);


    /**
    * 获得所有规则引擎脚本节点列表
    *
    * @return 规则引擎脚本节点列表
    */
    List<ScriptNodeTableDO> getAllScriptNodeTableList();

}
