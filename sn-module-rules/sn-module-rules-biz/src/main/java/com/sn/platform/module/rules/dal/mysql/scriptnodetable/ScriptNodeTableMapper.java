package com.sn.platform.module.rules.dal.mysql.scriptnodetable;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.rules.controller.admin.scriptnodetable.vo.ScriptNodeTableExportReqVO;
import com.sn.platform.module.rules.controller.admin.scriptnodetable.vo.ScriptNodeTablePageReqVO;
import com.sn.platform.module.rules.dal.dataobject.scriptnodetable.ScriptNodeTableDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 规则引擎脚本节点 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface ScriptNodeTableMapper extends BaseMapperX<ScriptNodeTableDO> {

    default PageResult<ScriptNodeTableDO> selectPage(ScriptNodeTablePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ScriptNodeTableDO>()
                .likeIfPresent(ScriptNodeTableDO::getApplicationName, reqVO.getApplicationName())
                .eqIfPresent(ScriptNodeTableDO::getScriptNodeId, reqVO.getScriptNodeId())
                .likeIfPresent(ScriptNodeTableDO::getScriptNodeName, reqVO.getScriptNodeName())
                .eqIfPresent(ScriptNodeTableDO::getScriptNodeType, reqVO.getScriptNodeType())
                .eqIfPresent(ScriptNodeTableDO::getScriptNodeData, reqVO.getScriptNodeData())
                .eqIfPresent(ScriptNodeTableDO::getScriptLanguage, reqVO.getScriptLanguage())
                .orderByDesc(ScriptNodeTableDO::getId));
    }

    default List<ScriptNodeTableDO> selectList(ScriptNodeTableExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ScriptNodeTableDO>()
                .likeIfPresent(ScriptNodeTableDO::getApplicationName, reqVO.getApplicationName())
                .eqIfPresent(ScriptNodeTableDO::getScriptNodeId, reqVO.getScriptNodeId())
                .likeIfPresent(ScriptNodeTableDO::getScriptNodeName, reqVO.getScriptNodeName())
                .eqIfPresent(ScriptNodeTableDO::getScriptNodeType, reqVO.getScriptNodeType())
                .eqIfPresent(ScriptNodeTableDO::getScriptNodeData, reqVO.getScriptNodeData())
                .eqIfPresent(ScriptNodeTableDO::getScriptLanguage, reqVO.getScriptLanguage())
                .orderByDesc(ScriptNodeTableDO::getId));
    }

}
