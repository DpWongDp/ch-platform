package com.sn.platform.module.assets.service.processtype;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.processdetailtype.vo.ProcessDetailTypeRespVO;
import com.sn.platform.module.assets.controller.admin.processtype.vo.*;
import com.sn.platform.module.assets.convert.processtype.ProcessTypeConvert;
import com.sn.platform.module.assets.dal.dataobject.processdetailtype.ProcessDetailTypeDO;
import com.sn.platform.module.assets.dal.dataobject.processtype.ProcessTypeDO;
import com.sn.platform.module.assets.dal.dataobject.processtypelink.ProcessTypeLinkDO;
import com.sn.platform.module.assets.dal.mysql.processdetailtype.ProcessDetailTypeMapper;
import com.sn.platform.module.assets.dal.mysql.processtype.ProcessTypeMapper;
import com.sn.platform.module.assets.dal.mysql.processtypelink.ProcessTypeLinkMapper;
import org.apache.commons.collections4.SetUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.PROCESS_TYPE_NOT_EXISTS;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.PROCESS_TYPE_REPEAT;

/**
 * 生产工艺类型宏观 Service 实现类
 *
 * @author ZhangHH
 */
@Service
@Validated
public class ProcessTypeServiceImpl implements ProcessTypeService {

    @Resource
    private ProcessTypeMapper processTypeMapper;

    @Resource
    private ProcessDetailTypeMapper processDetailTypeMapper;

    @Resource
    private ProcessTypeLinkMapper processTypeLinkMapper;

    @Override
    public Long createProcessType(ProcessTypeCreateReqVO createReqVO) {
        // 插入
        ProcessTypeDO processType = ProcessTypeConvert.INSTANCE.convert(createReqVO);
        validateRepeat(processType);
        processTypeMapper.insert(processType);
        Long id = processType.getId();
        deleteAndInsert(createReqVO, id);
        // 返回
        return id;
    }

    private void deleteAndInsert(ProcessTypeBaseVO processType, Long id) {
        LambdaQueryWrapper<ProcessTypeLinkDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, ProcessTypeLinkDO::getProcessTypeId, id);
        int delete = processTypeLinkMapper.delete(lqw);
        List<ProcessTypeLinkDO> processTypeLinkDOS = new ArrayList<>();
        if (StringUtils.isNotBlank(processType.getProcessDetailIds())) {
            String[] link = processType.getProcessDetailIds().split(",");
            for (String detail : link) {
                ProcessTypeLinkDO temp = new ProcessTypeLinkDO();
                temp.setProcessTypeId(id);
                temp.setProcessTypeDeId(Long.valueOf(detail));
                processTypeLinkDOS.add(temp);
            }
        }
        processTypeLinkMapper.insertBatch(processTypeLinkDOS);
    }

    @Override
    public void updateProcessType(ProcessTypeUpdateReqVO updateReqVO) {
        // 校验存在
        validateProcessTypeExists(updateReqVO.getId());
        // 更新
        ProcessTypeDO updateObj = ProcessTypeConvert.INSTANCE.convert(updateReqVO);
        validateRepeat(updateObj);
        deleteAndInsert(updateReqVO, updateObj.getId());
        processTypeMapper.updateById(updateObj);
    }

    @Override
    public void deleteProcessType(Long id) {
        // 校验存在
        validateProcessTypeExists(id);
        // 删除
        processTypeMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private ProcessTypeDO validateProcessTypeExists(Long id) {
        ProcessTypeDO result = processTypeMapper.selectById(id);
        if (result == null) {
            throw exception(PROCESS_TYPE_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchProcessType(Set<Long> ids) {
        // 校验存在
        validateProcessTypeExists(ids);
        // 删除
        processTypeMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<ProcessTypeDO> validateProcessTypeExists(Set<Long> ids) {
        List<ProcessTypeDO> resultList = processTypeMapper
            .selectList(ProcessTypeDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(ProcessTypeDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            PROCESS_TYPE_NOT_EXISTS.getCode(),
            PROCESS_TYPE_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public ProcessTypeDO getProcessType(Long id) {
        return processTypeMapper.selectById(id);
    }

    @Override
    public List<ProcessTypeDO> getProcessTypeList(Collection<Long> ids) {
        return processTypeMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<ProcessTypeDO> getProcessTypePage(ProcessTypePageReqVO pageReqVO) {
        return processTypeMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ProcessTypeDO> getProcessTypeList(ProcessTypeExportReqVO exportReqVO) {
        return processTypeMapper.selectList(exportReqVO);
    }

    @Override
    public List<ProcessTypeDO> getAllProcessTypeList() {
        return processTypeMapper.selectList(new ProcessTypeExportReqVO());
    }

    @Override
    public List<ProcessTypeRespVO> getProcessTypeListAll(ProcessTypeCreateReqVO createReqVO) {
        ProcessTypeExportReqVO processTypeExportReqVO = new ProcessTypeExportReqVO();
        List<ProcessTypeRespVO> result = new ArrayList<>();
        ProcessTypeDO processTypeDO = new ProcessTypeDO();
        List<ProcessTypeDO> processTypeDOS = new ArrayList<>();
        if (StringUtils.isNotBlank(createReqVO.getId())) {
            processTypeDO = processTypeMapper.selectById(createReqVO.getId());
            processTypeDOS.add(processTypeDO);
        }else {
            processTypeDOS = processTypeMapper.selectList(processTypeExportReqVO);
        }
        if (processTypeDOS.size() > 0) {
            for (ProcessTypeDO typeDO : processTypeDOS) {
                boolean find;
                ProcessTypeRespVO temp = new ProcessTypeRespVO();
                BeanUtils.copyProperties(typeDO, temp);
                LambdaQueryWrapper<ProcessTypeLinkDO> lqw = Wrappers.lambdaQuery();
                lqw.eq(true,ProcessTypeLinkDO::getProcessTypeId, typeDO.getId());
                List<ProcessTypeLinkDO> link = processTypeLinkMapper.selectList(lqw);
                List<ProcessDetailTypeRespVO> detail = new ArrayList<>();
                //加载关联关系
                find = loadConnect(link, createReqVO, detail);
                temp.setDetailTypeRespVOList(detail);
                if (find) {
                    result.add(temp);
                }
            }
        }
        return result;
    }

    private boolean loadConnect(List<ProcessTypeLinkDO> link, ProcessTypeCreateReqVO createReqVO, List<ProcessDetailTypeRespVO> detail) {
        if (link.size() > 0) {
            List<ProcessDetailTypeDO> processDetailTypeDOS = processDetailTypeMapper.selectBatchIds(link.stream().map(ProcessTypeLinkDO::getProcessTypeDeId).collect(Collectors.toList()));
            AtomicBoolean flag = new AtomicBoolean(false);
            processDetailTypeDOS.forEach(de->{
                if (!StringUtils.isNotBlank(createReqVO.getProcessDetailId())) {
                    flag.set(true);
                }else if (StringUtils.isNotBlank(createReqVO.getProcessDetailId()) && de.getId().toString().equals(createReqVO.getProcessDetailId())) {
                    flag.set(true);
                }
            });
            if (flag.get()) {
                processDetailTypeDOS.forEach(a->{
                    ProcessDetailTypeRespVO deTemp = new ProcessDetailTypeRespVO();
                    BeanUtils.copyProperties(a, deTemp);
                    detail.add(deTemp);
                });
            }
            //筛选查询
            if (processDetailTypeDOS.size() > 0) {
                if (detail.size() == 0) {
                    return false;
                }
            }
        }else {
            if (StringUtils.isNotBlank(createReqVO.getProcessDetailId())) {
                return false;
            }
        }
        return true;
    }

    private void validateRepeat(ProcessTypeDO processTypeDO) {
        List<ProcessTypeDO> ProcessTypeDOS = processTypeMapper.selectList(new LambdaQueryWrapperX<ProcessTypeDO>()
                .eqIfPresent(ProcessTypeDO::getProcessName, processTypeDO.getProcessName()));
        if (ProcessTypeDOS.size() > 0) {
            Optional<ProcessTypeDO> any = ProcessTypeDOS.stream().filter(a -> !a.getId().equals(processTypeDO.getId())).findAny();
            if (any.isPresent()) {
                throw exception(PROCESS_TYPE_REPEAT);
            }
        }
    }
}
