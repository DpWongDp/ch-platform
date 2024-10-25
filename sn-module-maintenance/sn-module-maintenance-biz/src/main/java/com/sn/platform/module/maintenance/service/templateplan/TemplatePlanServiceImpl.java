package com.sn.platform.module.maintenance.service.templateplan;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.maintenance.controller.admin.templateplan.vo.TemplatePlanCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateplan.vo.TemplatePlanExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateplan.vo.TemplatePlanPageReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateplan.vo.TemplatePlanUpdateReqVO;
import com.sn.platform.module.maintenance.convert.templateplan.TemplatePlanConvert;
import com.sn.platform.module.maintenance.dal.dataobject.template.TemplateDO;
import com.sn.platform.module.maintenance.dal.dataobject.templateplan.TemplatePlanDO;
import com.sn.platform.module.maintenance.dal.dataobject.templateplandevice.TemplatePlanDeviceDO;
import com.sn.platform.module.maintenance.dal.mysql.template.TemplateMapper;
import com.sn.platform.module.maintenance.dal.mysql.templateplan.TemplatePlanMapper;
import com.sn.platform.module.maintenance.dal.mysql.templateplandevice.TemplatePlanDeviceMapper;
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
import static com.sn.platform.module.maintenance.enums.ErrorCodeConstants.TEMPLATE_DEVICE_STANDARD_NOT_EXISTS;
import static com.sn.platform.module.maintenance.enums.ErrorCodeConstants.TEMPLATE_PLAN_NOT_EXISTS;

/**
 * 保养计划 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class TemplatePlanServiceImpl implements TemplatePlanService {

    @Resource
    private TemplatePlanMapper templatePlanMapper;
    @Resource
    private TemplatePlanDeviceMapper templatePlanDeviceMapper;
    @Resource
    private TemplateMapper templateMapper;
   @Resource
   private JobUtils jobUtils;
   @Resource
   private DeviceApi deviceApi;
    @Value("${xxl.job.admin.addresses}")
    private String jobUrl;
    @Value("${spring.application.name}")
    private String applicationName;

    @Override
    public Long createTemplatePlan(TemplatePlanCreateReqVO createReqVO)  {
        // 插入
        TemplatePlanDO templatePlan = TemplatePlanConvert.INSTANCE.convert(createReqVO);
        System.out.println(templatePlan);
        templatePlanMapper.insert(templatePlan);
        return templatePlan.getId();
    }

    @Override
    @Transactional(rollbackFor =Exception.class)
    public Long createPlan(TemplatePlanCreateReqVO createReqVO) {
        Long id = this.createTemplatePlan(createReqVO);
        //插入关联的设备列表
        if (createReqVO.getList().size() > 0) {
            createReqVO.getList().stream().forEach(e -> {
                CommonResult<DeviceRespDTO> device = deviceApi.getDevice(e.getDeviceId());
                //查询设备关联的type,反查所关联的标准数据
                if (device.getCode() == 0) {
                    LambdaQueryWrapper<TemplateDO> lqw = Wrappers.lambdaQuery();
                    lqw.eq(true, TemplateDO::getDeviceTypeId, device.getData().getProductId());
                    TemplateDO templateDO = templateMapper.selectOne(lqw);
                    if (ObjectUtil.isEmpty(templateDO)) {
                        throw exception(TEMPLATE_DEVICE_STANDARD_NOT_EXISTS);
                    }
                }
                e.setMaintenancePlanId(id);
            });
            templatePlanDeviceMapper.insertBatch(createReqVO.getList());
        }
        return id;
    }
    @Override
    @Transactional(rollbackFor =Exception.class)
    public void updateTemplatePlan(TemplatePlanUpdateReqVO updateReqVO) {
        // 校验存在
        validateTemplatePlanExists(updateReqVO.getId());
        // 更新
        TemplatePlanDO updateObj = TemplatePlanConvert.INSTANCE.convert(updateReqVO);
        //更新计划关联的设备
        LambdaQueryWrapper<TemplatePlanDeviceDO> lqw=Wrappers.lambdaQuery();
        lqw.eq(true,TemplatePlanDeviceDO::getMaintenancePlanId,updateReqVO.getId());
        templatePlanDeviceMapper.delete(lqw);
        //插入关联的设备列表
        if (updateReqVO.getList().size()>0){
            updateReqVO.getList().stream().forEach(e->{
                e.setMaintenancePlanId(updateReqVO.getId());
                //查询设备关联的type,反查所关联的标准数据
                CommonResult<DeviceRespDTO> device = deviceApi.getDevice(e.getDeviceId());
                if (device.getCode() == 0) {
                    LambdaQueryWrapper<TemplateDO> lqws = Wrappers.lambdaQuery();
                    lqws.eq(true, TemplateDO::getDeviceTypeId, device.getData().getProductId());
                    TemplateDO templateDO = templateMapper.selectOne(lqws);
                    if (ObjectUtil.isEmpty(templateDO)) {
                       throw exception(TEMPLATE_DEVICE_STANDARD_NOT_EXISTS);
                    }
               }
            });
            templatePlanDeviceMapper.insertBatch(updateReqVO.getList());
        }
        templatePlanMapper.updateById(updateObj);
    }

    @Override
    public void deleteTemplatePlan(Long id) {
        // 校验存在
        validateTemplatePlanExists(id);
        // 删除
        templatePlanMapper.deleteById(id);
        //更新计划关联的设备
        LambdaQueryWrapper<TemplatePlanDeviceDO> lqw=Wrappers.lambdaQuery();
        lqw.eq(true,TemplatePlanDeviceDO::getMaintenancePlanId,id);
        templatePlanDeviceMapper.delete(lqw);


    }

    private void validateTemplatePlanExists(Long id) {
        if (templatePlanMapper.selectById(id) == null) {
            throw exception(TEMPLATE_PLAN_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchTemplatePlan(Set<Long> ids) {
        // 校验存在
        validateTemplatePlanExists(ids);
        // 删除
        templatePlanMapper.deleteBatchIds(ids);
    }

    private void validateTemplatePlanExists(Set<Long> ids) {
        Set<Long> idResult = templatePlanMapper
            .selectList(TemplatePlanDO::getId, ids)
            .stream()
            .map(TemplatePlanDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            TEMPLATE_PLAN_NOT_EXISTS.getCode(),
            TEMPLATE_PLAN_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public TemplatePlanDO getTemplatePlan(Long id) {
        TemplatePlanDO templatePlanDO=templatePlanMapper.selectById(id);
        LambdaQueryWrapper<TemplatePlanDeviceDO> lambdaQueryWrapper=Wrappers.lambdaQuery();
        lambdaQueryWrapper.eq(true,TemplatePlanDeviceDO::getMaintenancePlanId,id);
        List<TemplatePlanDeviceDO> list=templatePlanDeviceMapper.selectList(lambdaQueryWrapper);
        if (list.size()>0){
            for (TemplatePlanDeviceDO te:list) {
                te.setDeviceRespDTO(deviceApi.getDevice(Long.valueOf(te.getDeviceId())).getData());
            }
        }
        templatePlanDO.setList(list);
        //查询关联的设备list
        return templatePlanDO;
    }

    @Override
    public List<TemplatePlanDO> getTemplatePlanList(Collection<Long> ids) {
        return templatePlanMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<TemplatePlanDO> getTemplatePlanPage(TemplatePlanPageReqVO pageReqVO) {
        return templatePlanMapper.selectPage(pageReqVO);
    }

    @Override
    public List<TemplatePlanDO> getTemplatePlanList(TemplatePlanExportReqVO exportReqVO) {
        return templatePlanMapper.selectList(exportReqVO);
    }

    @Override
    public void updateStatusById(Integer status, Long id) {

        TemplatePlanDO templatePlan=templatePlanMapper.selectById(id);
        if (ObjectUtil.isNotEmpty(templatePlan)){
            templatePlan.setStatus(status);
            templatePlanMapper.updateById(templatePlan);
        }

    }
    @Transactional(rollbackFor = Exception.class)
    public void updateStatus() {
        LambdaQueryWrapper<TemplatePlanDO> lqw= Wrappers.lambdaQuery();
        lqw.lt(true,TemplatePlanDO::getPeriodEndTime,new Date());
        TemplatePlanDO templatePlanDO=new TemplatePlanDO();
        templatePlanDO.setStatus(2);
        templatePlanMapper.update(templatePlanDO,lqw);
    }
}
