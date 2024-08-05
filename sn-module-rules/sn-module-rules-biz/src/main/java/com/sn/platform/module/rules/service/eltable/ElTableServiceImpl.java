package com.sn.platform.module.rules.service.eltable;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.eltable.vo.ElTableCreateReqVO;
import com.sn.platform.module.rules.controller.admin.eltable.vo.ElTableExportReqVO;
import com.sn.platform.module.rules.controller.admin.eltable.vo.ElTablePageReqVO;
import com.sn.platform.module.rules.controller.admin.eltable.vo.ElTableUpdateReqVO;
import com.sn.platform.module.rules.convert.eltable.ElTableConvert;
import com.sn.platform.module.rules.dal.dataobject.eltable.ElTableDO;
import com.sn.platform.module.rules.dal.mysql.eltable.ElTableMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.EL_TABLE_NOT_EXISTS;

/**
 * 规格引擎EL表达式 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class ElTableServiceImpl implements ElTableService {

    @Resource
    private ElTableMapper elTableMapper;

    @Override
    public String createElTable(ElTableCreateReqVO createReqVO) {
        // 插入
        ElTableDO elTable = ElTableConvert.INSTANCE.convert(createReqVO);
        elTableMapper.insert(elTable);
        // 返回
        return elTable.getId();
    }

    @Override
    public void updateElTable(ElTableUpdateReqVO updateReqVO) {
        // 校验存在
        validateElTableExists(updateReqVO.getId());
        // 更新
        ElTableDO updateObj = ElTableConvert.INSTANCE.convert(updateReqVO);
        elTableMapper.updateById(updateObj);
    }

    @Override
    public void deleteElTable(String id) {
        // 校验存在
        validateElTableExists(id);
        // 删除
        elTableMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private ElTableDO validateElTableExists(String id) {
        ElTableDO result = elTableMapper.selectById(id);
        if (result == null) {
            throw exception(EL_TABLE_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchElTable(Set<String> ids) {
        // 校验存在
        validateElTableExists(ids);
        // 删除
        elTableMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<ElTableDO> validateElTableExists(Set<String> ids) {
        List<ElTableDO> resultList = elTableMapper
            .selectList(ElTableDO::getId, ids);
        Set<String> idResult = resultList
            .stream()
            .map(ElTableDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            EL_TABLE_NOT_EXISTS.getCode(),
            EL_TABLE_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public ElTableDO getElTable(String id) {
        return elTableMapper.selectById(id);
    }

    @Override
    public List<ElTableDO> getElTableList(Collection<String> ids) {
        return elTableMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<ElTableDO> getElTablePage(ElTablePageReqVO pageReqVO) {
        return elTableMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ElTableDO> getElTableList(ElTableExportReqVO exportReqVO) {
        return elTableMapper.selectList(exportReqVO);
    }

    @Override
    public List<ElTableDO> getAllElTableList() {
        return elTableMapper.selectList(new ElTableExportReqVO());
    }

}
