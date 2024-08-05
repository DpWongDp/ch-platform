package com.sn.platform.module.maintenance.service.patrolstandarditems;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.patrolstandarditems.vo.PatrolStandardItemsCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolstandarditems.vo.PatrolStandardItemsExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolstandarditems.vo.PatrolStandardItemsPageReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolstandarditems.vo.PatrolStandardItemsUpdateReqVO;
import com.sn.platform.module.maintenance.convert.patrolstandarditems.PatrolStandardItemsConvert;
import com.sn.platform.module.maintenance.dal.dataobject.patrolstandarditems.PatrolStandardItemsDO;
import com.sn.platform.module.maintenance.dal.mysql.patrolstandarditems.PatrolStandardItemsMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.maintenance.enums.ErrorCodeConstants.PATROL_STANDARD_ITEMS_NOT_EXISTS;

/**
 * 维保标准关联项目表(保养,巡检) Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class PatrolStandardItemsServiceImpl implements PatrolStandardItemsService {

    @Resource
    private PatrolStandardItemsMapper patrolStandardItemsMapper;

    @Override
    public Long createPatrolStandardItems(PatrolStandardItemsCreateReqVO createReqVO) {
        // 插入
        PatrolStandardItemsDO patrolStandardItems = PatrolStandardItemsConvert.INSTANCE.convert(createReqVO);
        patrolStandardItemsMapper.insert(patrolStandardItems);
        // 返回
        return patrolStandardItems.getId();
    }

    @Override
    public void updatePatrolStandardItems(PatrolStandardItemsUpdateReqVO updateReqVO) {
        // 校验存在
        validatePatrolStandardItemsExists(updateReqVO.getId());
        // 更新
        PatrolStandardItemsDO updateObj = PatrolStandardItemsConvert.INSTANCE.convert(updateReqVO);
        patrolStandardItemsMapper.updateById(updateObj);
    }

    @Override
    public void deletePatrolStandardItems(Long id) {
        // 校验存在
        validatePatrolStandardItemsExists(id);
        // 删除
        patrolStandardItemsMapper.deleteById(id);
    }

    private void validatePatrolStandardItemsExists(Long id) {
        if (patrolStandardItemsMapper.selectById(id) == null) {
            throw exception(PATROL_STANDARD_ITEMS_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchPatrolStandardItems(Set<Long> ids) {
        // 校验存在
        validatePatrolStandardItemsExists(ids);
        // 删除
        patrolStandardItemsMapper.deleteBatchIds(ids);
    }

    private void validatePatrolStandardItemsExists(Set<Long> ids) {
        Set<Long> idResult = patrolStandardItemsMapper
            .selectList(PatrolStandardItemsDO::getId, ids)
            .stream()
            .map(PatrolStandardItemsDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            PATROL_STANDARD_ITEMS_NOT_EXISTS.getCode(),
            PATROL_STANDARD_ITEMS_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public PatrolStandardItemsDO getPatrolStandardItems(Long id) {
        return patrolStandardItemsMapper.selectById(id);
    }

    @Override
    public List<PatrolStandardItemsDO> getPatrolStandardItemsList(Collection<Long> ids) {
        return patrolStandardItemsMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<PatrolStandardItemsDO> getPatrolStandardItemsPage(PatrolStandardItemsPageReqVO pageReqVO) {
        return patrolStandardItemsMapper.selectPage(pageReqVO);
    }

    @Override
    public List<PatrolStandardItemsDO> getPatrolStandardItemsList(PatrolStandardItemsExportReqVO exportReqVO) {
        return patrolStandardItemsMapper.selectList(exportReqVO);
    }

}
