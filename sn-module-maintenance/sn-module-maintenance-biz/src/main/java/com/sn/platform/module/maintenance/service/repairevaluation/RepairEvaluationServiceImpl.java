package com.sn.platform.module.maintenance.service.repairevaluation;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.enums.CountTypeEnum;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.repairevaluation.vo.*;
import com.sn.platform.module.maintenance.convert.repairevaluation.RepairEvaluationConvert;
import com.sn.platform.module.maintenance.dal.dataobject.repairevaluation.RepairEvaluationDO;
import com.sn.platform.module.maintenance.dal.mysql.repairevaluation.RepairEvaluationMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.maintenance.enums.ErrorCodeConstants.REPAIR_EVALUATION_NOT_EXISTS;

/**
 * 报修工单评价管理 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class RepairEvaluationServiceImpl implements RepairEvaluationService {

    @Resource
    private RepairEvaluationMapper repairEvaluationMapper;

    @Override
    public Long createRepairEvaluation(RepairEvaluationCreateReqVO createReqVO) {
        // 插入
        RepairEvaluationDO repairEvaluation = RepairEvaluationConvert.INSTANCE.convert(createReqVO);
        repairEvaluationMapper.insert(repairEvaluation);
        // 返回
        return repairEvaluation.getId();
    }

    @Override
    public void updateRepairEvaluation(RepairEvaluationUpdateReqVO updateReqVO) {
        // 校验存在
        validateRepairEvaluationExists(updateReqVO.getId());
        // 更新
        RepairEvaluationDO updateObj = RepairEvaluationConvert.INSTANCE.convert(updateReqVO);
        repairEvaluationMapper.updateById(updateObj);
    }

    @Override
    public void deleteRepairEvaluation(Long id) {
        // 校验存在
        validateRepairEvaluationExists(id);
        // 删除
        repairEvaluationMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private RepairEvaluationDO validateRepairEvaluationExists(Long id) {
        RepairEvaluationDO result = repairEvaluationMapper.selectById(id);
        if (result == null) {
            throw exception(REPAIR_EVALUATION_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchRepairEvaluation(Set<Long> ids) {
        // 校验存在
        validateRepairEvaluationExists(ids);
        // 删除
        repairEvaluationMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<RepairEvaluationDO> validateRepairEvaluationExists(Set<Long> ids) {
        List<RepairEvaluationDO> resultList = repairEvaluationMapper
            .selectList(RepairEvaluationDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(RepairEvaluationDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            REPAIR_EVALUATION_NOT_EXISTS.getCode(),
            REPAIR_EVALUATION_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public RepairEvaluationDO getRepairEvaluation(Long id) {
        return repairEvaluationMapper.selectById(id);
    }

    @Override
    public List<RepairEvaluationDO> getRepairEvaluationList(Collection<Long> ids) {
        return repairEvaluationMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<RepairEvaluationDO> getRepairEvaluationPage(RepairEvaluationPageReqVO pageReqVO) {
        return repairEvaluationMapper.selectPage(pageReqVO);
    }

    @Override
    public List<RepairEvaluationDO> getRepairEvaluationList(RepairEvaluationExportReqVO exportReqVO) {
        return repairEvaluationMapper.selectList(exportReqVO);
    }

    @Override
    public List<RepairEvaluationDO> getAllRepairEvaluationList() {
        return repairEvaluationMapper.selectList(new RepairEvaluationExportReqVO());
    }
    @Override
    public Map countEvaluation(String type) {
        if (ObjectUtil.isNull(type)) {
            throw new IllegalArgumentException("非法统计类型");
        }
        Map map=new HashMap();
        int capacity;
        Date endDate = new Date();
        Date startDate = null;
        List<RepairEvaluationCountRespVO> evaluationVoList=this.data();
        if (CountTypeEnum.WEEK.getValue().equals(type)) {
            // 近七天(7天)
            capacity = -7;
            startDate= DateUtil.offsetDay(endDate,capacity);
        } else if (CountTypeEnum.MONTH.getValue().equals(type)) {
            // 近一个月
            capacity = -1;
            startDate= DateUtil.offsetMonth(endDate,capacity);
        } else if (CountTypeEnum.YEAR.getValue().equals(type)) {
            // 近一年(12个月)
            capacity = -12;
            startDate= DateUtil.offsetMonth(endDate,capacity);
        }
        for (RepairEvaluationCountRespVO vo:
                evaluationVoList) {
            vo.setValue(BigDecimal.valueOf(repairEvaluationMapper.countEvaluationByTime(vo.getDimension(),DateUtil.format(startDate,"yyyy-MM-dd HH:mm:ss"),DateUtil.format(endDate,"yyyy-MM-dd HH:mm:ss"))));
        }
        map.put("evaluationVoList",evaluationVoList);
        LambdaQueryWrapper<RepairEvaluationDO> lqw= Wrappers.lambdaQuery();
        lqw.between(true,RepairEvaluationDO::getCreateTime,startDate,endDate);
        Long count = repairEvaluationMapper.selectCount(lqw);
        map.put("total",count);
        return map;
    }
    public List<RepairEvaluationCountRespVO> data(){
        List<RepairEvaluationCountRespVO> list=new ArrayList<>();
        list.add(new RepairEvaluationCountRespVO("1",null));
        list.add(new RepairEvaluationCountRespVO("2",null));
        list.add(new RepairEvaluationCountRespVO("3",null));
        list.add(new RepairEvaluationCountRespVO("4",null));
        list.add(new RepairEvaluationCountRespVO("5",null));
        return list;
    }

}
