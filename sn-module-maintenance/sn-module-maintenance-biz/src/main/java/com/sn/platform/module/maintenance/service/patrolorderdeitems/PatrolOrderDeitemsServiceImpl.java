package com.sn.platform.module.maintenance.service.patrolorderdeitems;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdeitems.vo.PatrolOrderDeitemsCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdeitems.vo.PatrolOrderDeitemsExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdeitems.vo.PatrolOrderDeitemsPageReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorderdeitems.vo.PatrolOrderDeitemsUpdateReqVO;
import com.sn.platform.module.maintenance.convert.patrolorderdeitems.PatrolOrderDeitemsConvert;
import com.sn.platform.module.maintenance.dal.dataobject.patrolorderdeitems.PatrolOrderDeitemsDO;
import com.sn.platform.module.maintenance.dal.mysql.patrolorderdeitems.PatrolOrderDeitemsMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.maintenance.enums.ErrorCodeConstants.PATROL_ORDER_DEITEMS_NOT_EXISTS;

/**
 * 巡检工单关联设备填写管理 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class PatrolOrderDeitemsServiceImpl implements PatrolOrderDeitemsService {

    @Resource
    private PatrolOrderDeitemsMapper patrolOrderDeitemsMapper;

    @Override
    public Long createPatrolOrderDeitems(PatrolOrderDeitemsCreateReqVO createReqVO) {
        // 插入
        PatrolOrderDeitemsDO patrolOrderDeitems = PatrolOrderDeitemsConvert.INSTANCE.convert(createReqVO);
        patrolOrderDeitemsMapper.insert(patrolOrderDeitems);
        // 返回
        return patrolOrderDeitems.getId();
    }

    @Override
    public void updatePatrolOrderDeitems(PatrolOrderDeitemsUpdateReqVO updateReqVO) {
        // 校验存在
        validatePatrolOrderDeitemsExists(updateReqVO.getId());
        // 更新
        PatrolOrderDeitemsDO updateObj = PatrolOrderDeitemsConvert.INSTANCE.convert(updateReqVO);
        patrolOrderDeitemsMapper.updateById(updateObj);
    }

    @Override
    public void deletePatrolOrderDeitems(Long id) {
        // 校验存在
        validatePatrolOrderDeitemsExists(id);
        // 删除
        patrolOrderDeitemsMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private PatrolOrderDeitemsDO validatePatrolOrderDeitemsExists(Long id) {
        PatrolOrderDeitemsDO result = patrolOrderDeitemsMapper.selectById(id);
        if (result == null) {
            throw exception(PATROL_ORDER_DEITEMS_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchPatrolOrderDeitems(Set<Long> ids) {
        // 校验存在
        validatePatrolOrderDeitemsExists(ids);
        // 删除
        patrolOrderDeitemsMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<PatrolOrderDeitemsDO> validatePatrolOrderDeitemsExists(Set<Long> ids) {
        List<PatrolOrderDeitemsDO> resultList = patrolOrderDeitemsMapper
            .selectList(PatrolOrderDeitemsDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(PatrolOrderDeitemsDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            PATROL_ORDER_DEITEMS_NOT_EXISTS.getCode(),
            PATROL_ORDER_DEITEMS_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public PatrolOrderDeitemsDO getPatrolOrderDeitems(Long id) {
        return patrolOrderDeitemsMapper.selectById(id);
    }

    @Override
    public List<PatrolOrderDeitemsDO> getPatrolOrderDeitemsList(Collection<Long> ids) {
        return patrolOrderDeitemsMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<PatrolOrderDeitemsDO> getPatrolOrderDeitemsPage(PatrolOrderDeitemsPageReqVO pageReqVO) {
        return patrolOrderDeitemsMapper.selectPage(pageReqVO);
    }

    @Override
    public List<PatrolOrderDeitemsDO> getPatrolOrderDeitemsList(PatrolOrderDeitemsExportReqVO exportReqVO) {
        return patrolOrderDeitemsMapper.selectList(exportReqVO);
    }

    @Override
    public List<PatrolOrderDeitemsDO> getAllPatrolOrderDeitemsList() {
        return patrolOrderDeitemsMapper.selectList(new PatrolOrderDeitemsExportReqVO());
    }

}
