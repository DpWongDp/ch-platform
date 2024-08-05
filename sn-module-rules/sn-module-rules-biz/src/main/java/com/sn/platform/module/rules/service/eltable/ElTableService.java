package com.sn.platform.module.rules.service.eltable;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.eltable.vo.ElTableCreateReqVO;
import com.sn.platform.module.rules.controller.admin.eltable.vo.ElTableExportReqVO;
import com.sn.platform.module.rules.controller.admin.eltable.vo.ElTablePageReqVO;
import com.sn.platform.module.rules.controller.admin.eltable.vo.ElTableUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.eltable.ElTableDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 规格引擎EL表达式 Service 接口
 *
 * @author 超级管理员
 */
public interface ElTableService {

    /**
     * 创建规格引擎EL表达式
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createElTable(@Valid ElTableCreateReqVO createReqVO);

    /**
     * 更新规格引擎EL表达式
     *
     * @param updateReqVO 更新信息
     */
    void updateElTable(@Valid ElTableUpdateReqVO updateReqVO);

    /**
     * 删除规格引擎EL表达式
     *
     * @param id 编号
     */
    void deleteElTable(String id);

    /**
    * 批量删除规格引擎EL表达式
    * @param ids ids
    */
    void deleteBatchElTable(Set<String> ids);

    /**
     * 获得规格引擎EL表达式
     *
     * @param id 编号
     * @return 规格引擎EL表达式
     */
    ElTableDO getElTable(String id);

    /**
     * 获得规格引擎EL表达式列表
     *
     * @param ids 编号
     * @return 规格引擎EL表达式列表
     */
    List<ElTableDO> getElTableList(Collection<String> ids);

    /**
     * 获得规格引擎EL表达式分页
     *
     * @param pageReqVO 分页查询
     * @return 规格引擎EL表达式分页
     */
    PageResult<ElTableDO> getElTablePage(ElTablePageReqVO pageReqVO);

    /**
     * 获得规格引擎EL表达式列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 规格引擎EL表达式列表
     */
    List<ElTableDO> getElTableList(ElTableExportReqVO exportReqVO);


    /**
    * 获得所有规格引擎EL表达式列表
    *
    * @return 规格引擎EL表达式列表
    */
    List<ElTableDO> getAllElTableList();

}
