package com.sn.platform.module.maintenance.service.patrolplan;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.maintenance.controller.admin.patrolplan.vo.PatrolPlanCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolplan.vo.PatrolPlanExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolplan.vo.PatrolPlanPageReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolplan.vo.PatrolPlanUpdateReqVO;
import com.sn.platform.module.maintenance.convert.patrolplan.PatrolPlanConvert;
import com.sn.platform.module.maintenance.dal.dataobject.patrolplan.PatrolPlanDO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolplandevice.PatrolPlanDeviceDO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolstandard.PatrolStandardDO;
import com.sn.platform.module.maintenance.dal.mysql.patrolplan.PatrolPlanMapper;
import com.sn.platform.module.maintenance.dal.mysql.patrolplandevice.PatrolPlanDeviceMapper;
import com.sn.platform.module.maintenance.dal.mysql.patrolstandard.PatrolStandardMapper;
import com.sn.platform.module.maintenance.utils.JobUtils;
import org.apache.commons.collections4.SetUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.maintenance.enums.ErrorCodeConstants.PATROL_DEVICE_STANDARD_NOT_EXISTS;
import static com.sn.platform.module.maintenance.enums.ErrorCodeConstants.PATROL_PLAN_NOT_EXISTS;

/**
 * 巡检计划 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class PatrolPlanServiceImpl implements PatrolPlanService {

    @Resource
    private PatrolPlanMapper patrolPlanMapper;
    @Resource
    private PatrolPlanDeviceMapper patrolPlanDeviceMapper;
    @Resource
    private PatrolStandardMapper  patrolStandardMapper;
    @Resource
    private JobUtils jobUtils;
    @Resource
    private DeviceApi deviceApi;
    @Value("${xxl.job.admin.addresses}")
    private String jobUrl;
    @Value("${spring.application.name}")
    private String applicationName;
    @Override
    @Transactional(rollbackFor =Exception.class)
    public Long createPatrolPlan(PatrolPlanCreateReqVO createReqVO) {
        // 插入
        PatrolPlanDO patrolPlan = PatrolPlanConvert.INSTANCE.convert(createReqVO);
        patrolPlanMapper.insert(patrolPlan);
        // 返回
        if (createReqVO.getList().size()>0){
            createReqVO.getList().stream().forEach(e->{
                e.setMaintenancePlanId(patrolPlan.getId());
               //获取device详细信息---->设备关联的产品
                CommonResult<DeviceRespDTO> device = deviceApi.getDevice(Long.valueOf(e.getDeviceId()));
                if (device.getCode()==0){
                    LambdaQueryWrapper<PatrolStandardDO> lqw =Wrappers.lambdaQuery();
                    lqw.eq(true,PatrolStandardDO::getDeviceTypeId,device.getData().getProductId());
                    PatrolStandardDO patrolStandardDO=patrolStandardMapper.selectOne(lqw);
                    if (ObjectUtil.isEmpty(patrolStandardDO)){
                        throw exception(PATROL_DEVICE_STANDARD_NOT_EXISTS);
                    }
                }
            });
        }
        patrolPlanDeviceMapper.insertBatch(createReqVO.getList());
        return patrolPlan.getId();
    }

    @Override
    @Transactional(rollbackFor =Exception.class)
    public void updatePatrolPlan(PatrolPlanUpdateReqVO updateReqVO) {
        // 校验存在
        validatePatrolPlanExists(updateReqVO.getId());
        // 更新
        PatrolPlanDO updateObj = PatrolPlanConvert.INSTANCE.convert(updateReqVO);
        patrolPlanMapper.updateById(updateObj);
        LambdaQueryWrapper<PatrolPlanDeviceDO> lqw= Wrappers.lambdaQuery();
        lqw.eq(true,PatrolPlanDeviceDO::getMaintenancePlanId,updateReqVO.getId());
        patrolPlanDeviceMapper.delete(lqw);
        if (updateReqVO.getList().size()>0){
            updateReqVO.getList().stream().forEach(e->{
                e.setMaintenancePlanId(updateReqVO.getId());
                //获取device详细信息---->设备关联的产品
                CommonResult<DeviceRespDTO> device = deviceApi.getDevice(Long.valueOf(e.getDeviceId()));
                if (device.getCode()==0){
                    LambdaQueryWrapper<PatrolStandardDO> det =Wrappers.lambdaQuery();
                    det.eq(true,PatrolStandardDO::getDeviceTypeId,device.getData().getProductId());
                    PatrolStandardDO patrolStandardDO=patrolStandardMapper.selectOne(det);
                    if (ObjectUtil.isEmpty(patrolStandardDO)){
                        throw exception(PATROL_DEVICE_STANDARD_NOT_EXISTS);
                    }
                }
            });
        }
        patrolPlanDeviceMapper.insertBatch(updateReqVO.getList());
    }

    @Override
    public void deletePatrolPlan(Long id) {
        // 校验存在
        validatePatrolPlanExists(id);
        // 删除
        patrolPlanMapper.deleteById(id);
        LambdaQueryWrapper<PatrolPlanDeviceDO> lqw= Wrappers.lambdaQuery();
        lqw.eq(true,PatrolPlanDeviceDO::getMaintenancePlanId,id);
        patrolPlanDeviceMapper.delete(lqw);
    }

    @SuppressWarnings("ALL")
    private PatrolPlanDO validatePatrolPlanExists(Long id) {
        PatrolPlanDO result = patrolPlanMapper.selectById(id);
        if (result == null) {
            throw exception(PATROL_PLAN_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchPatrolPlan(Set<Long> ids) {
        // 校验存在
        validatePatrolPlanExists(ids);
        // 删除
        patrolPlanMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<PatrolPlanDO> validatePatrolPlanExists(Set<Long> ids) {
        List<PatrolPlanDO> resultList = patrolPlanMapper
            .selectList(PatrolPlanDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(PatrolPlanDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            PATROL_PLAN_NOT_EXISTS.getCode(),
            PATROL_PLAN_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public PatrolPlanDO getPatrolPlan(Long id) {
        PatrolPlanDO patrolPlanDO=patrolPlanMapper.selectById(id);
        LambdaQueryWrapper<PatrolPlanDeviceDO> lqw =Wrappers.lambdaQuery();
        lqw.eq(true,PatrolPlanDeviceDO::getMaintenancePlanId,id);
        List<PatrolPlanDeviceDO> list=patrolPlanDeviceMapper.selectList(lqw);
        patrolPlanDO.setList(list);
        if (list.size()>0){
            for (PatrolPlanDeviceDO p:list) {
                p.setDeviceRespDTO(deviceApi.getDevice(Long.valueOf(p.getDeviceId())).getData());
            }
        }
        return patrolPlanDO;
    }

    @Override
    public List<PatrolPlanDO> getPatrolPlanList(Collection<Long> ids) {
        return patrolPlanMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<PatrolPlanDO> getPatrolPlanPage(PatrolPlanPageReqVO pageReqVO) {
        return patrolPlanMapper.selectPage(pageReqVO);
    }

    @Override
    public List<PatrolPlanDO> getPatrolPlanList(PatrolPlanExportReqVO exportReqVO) {
        return patrolPlanMapper.selectList(exportReqVO);
    }

    @Override
    public void updateStatusById(Integer status, Long id) {
        PatrolPlanDO patrolPlanDO=patrolPlanMapper.selectById(id);
        if (ObjectUtil.isNotEmpty(patrolPlanDO)){
            patrolPlanDO.setStatus(status);
            patrolPlanMapper.updateById(patrolPlanDO);
        }
    }
    @Transactional(rollbackFor = Exception.class)
    public void updateStatus() {
            LambdaQueryWrapper<PatrolPlanDO> lqw= Wrappers.lambdaQuery();
            lqw.lt(true,PatrolPlanDO::getPeriodEndTime,new Date());
            PatrolPlanDO patrolPlanDO=new PatrolPlanDO();
            patrolPlanDO.setStatus(2);
            patrolPlanMapper.update(patrolPlanDO,lqw);
    }
}
