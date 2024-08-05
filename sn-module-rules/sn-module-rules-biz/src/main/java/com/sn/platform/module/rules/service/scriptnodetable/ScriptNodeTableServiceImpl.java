package com.sn.platform.module.rules.service.scriptnodetable;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.scriptnodetable.vo.ScriptNodeTableCreateReqVO;
import com.sn.platform.module.rules.controller.admin.scriptnodetable.vo.ScriptNodeTableExportReqVO;
import com.sn.platform.module.rules.controller.admin.scriptnodetable.vo.ScriptNodeTablePageReqVO;
import com.sn.platform.module.rules.controller.admin.scriptnodetable.vo.ScriptNodeTableUpdateReqVO;
import com.sn.platform.module.rules.convert.scriptnodetable.ScriptNodeTableConvert;
import com.sn.platform.module.rules.dal.dataobject.scriptnodetable.ScriptNodeTableDO;
import com.sn.platform.module.rules.dal.mysql.scriptnodetable.ScriptNodeTableMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.SCRIPT_NODE_TABLE_NOT_EXISTS;

/**
 * 规则引擎脚本节点 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class ScriptNodeTableServiceImpl implements ScriptNodeTableService {

    @Resource
    private ScriptNodeTableMapper scriptNodeTableMapper;

    @Override
    public String createScriptNodeTable(ScriptNodeTableCreateReqVO createReqVO) {
        // 插入
        ScriptNodeTableDO scriptNodeTable = ScriptNodeTableConvert.INSTANCE.convert(createReqVO);
        scriptNodeTableMapper.insert(scriptNodeTable);
        // 返回
        return scriptNodeTable.getId();
    }

    @Override
    public void updateScriptNodeTable(ScriptNodeTableUpdateReqVO updateReqVO) {
        // 校验存在
        validateScriptNodeTableExists(updateReqVO.getId());
        // 更新
        ScriptNodeTableDO updateObj = ScriptNodeTableConvert.INSTANCE.convert(updateReqVO);
        scriptNodeTableMapper.updateById(updateObj);
    }

    @Override
    public void deleteScriptNodeTable(String id) {
        // 校验存在
        validateScriptNodeTableExists(id);
        // 删除
        scriptNodeTableMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private ScriptNodeTableDO validateScriptNodeTableExists(String id) {
        ScriptNodeTableDO result = scriptNodeTableMapper.selectById(id);
        if (result == null) {
            throw exception(SCRIPT_NODE_TABLE_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchScriptNodeTable(Set<String> ids) {
        // 校验存在
        validateScriptNodeTableExists(ids);
        // 删除
        scriptNodeTableMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<ScriptNodeTableDO> validateScriptNodeTableExists(Set<String> ids) {
        List<ScriptNodeTableDO> resultList = scriptNodeTableMapper
            .selectList(ScriptNodeTableDO::getId, ids);
        Set<String> idResult = resultList
            .stream()
            .map(ScriptNodeTableDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            SCRIPT_NODE_TABLE_NOT_EXISTS.getCode(),
            SCRIPT_NODE_TABLE_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public ScriptNodeTableDO getScriptNodeTable(String id) {
        return scriptNodeTableMapper.selectById(id);
    }

    @Override
    public List<ScriptNodeTableDO> getScriptNodeTableList(Collection<String> ids) {
        return scriptNodeTableMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<ScriptNodeTableDO> getScriptNodeTablePage(ScriptNodeTablePageReqVO pageReqVO) {
        return scriptNodeTableMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ScriptNodeTableDO> getScriptNodeTableList(ScriptNodeTableExportReqVO exportReqVO) {
        return scriptNodeTableMapper.selectList(exportReqVO);
    }

    @Override
    public List<ScriptNodeTableDO> getAllScriptNodeTableList() {
        return scriptNodeTableMapper.selectList(new ScriptNodeTableExportReqVO());
    }

}
