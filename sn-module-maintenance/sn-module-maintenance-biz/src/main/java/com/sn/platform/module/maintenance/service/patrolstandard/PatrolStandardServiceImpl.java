package com.sn.platform.module.maintenance.service.patrolstandard;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.maintenance.controller.admin.patrolstandard.vo.PatrolStandardCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolstandard.vo.PatrolStandardExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolstandard.vo.PatrolStandardPageReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolstandard.vo.PatrolStandardUpdateReqVO;
import com.sn.platform.module.maintenance.convert.patrolstandard.PatrolStandardConvert;
import com.sn.platform.module.maintenance.dal.dataobject.patrolstandard.PatrolStandardDO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolstandarditems.PatrolStandardItemsDO;
import com.sn.platform.module.maintenance.dal.mysql.patrolstandard.PatrolStandardMapper;
import com.sn.platform.module.maintenance.dal.mysql.patrolstandarditems.PatrolStandardItemsMapper;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.maintenance.enums.ErrorCodeConstants.*;

/**
 * 巡检标准配置 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class PatrolStandardServiceImpl implements PatrolStandardService {

    @Resource
    private PatrolStandardMapper patrolStandardMapper;

    @Resource
    private PatrolStandardItemsMapper patrolStandardItemsMapper;
    @Resource
    private DeviceApi deviceApi;
    @Resource
    private AdminUserApi adminUserApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createPatrolStandard(PatrolStandardCreateReqVO createReqVO) {
        LambdaQueryWrapper<PatrolStandardDO> lqw=Wrappers.lambdaQuery();
        lqw.eq(true,PatrolStandardDO::getTemplateCode,createReqVO.getTemplateCode());
        Long aLong = patrolStandardMapper.selectCount(lqw);
        if (aLong>0){
            throw exception(PATROL_STANDARD_CODE_EXISTS);
        }
        LambdaQueryWrapper<PatrolStandardDO> product=Wrappers.lambdaQuery();
        product.eq(true,PatrolStandardDO::getDeviceTypeId,createReqVO.getDeviceTypeId());
        Long productLong = patrolStandardMapper.selectCount(product);
        if (productLong>0){
            throw exception(PATROL_DEVICE_TYPE_CODE_EXISTS);
        }
        // 插入
        PatrolStandardDO patrolStandard = PatrolStandardConvert.INSTANCE.convert(createReqVO);
        patrolStandardMapper.insert(patrolStandard);
        // 处理携带的项目数据
        if (createReqVO.getPatrolStandardItemsDOList().size()>0){
            createReqVO.getPatrolStandardItemsDOList().stream().forEach(e->{
                e.setTemplateId(patrolStandard.getId());
            });
        }
        patrolStandardItemsMapper.insertBatch(createReqVO.getPatrolStandardItemsDOList());
        return patrolStandard.getId();
    }

    @Override
    public void updatePatrolStandard(PatrolStandardUpdateReqVO updateReqVO) {
        // 校验存在
        validatePatrolStandardExists(updateReqVO.getId());
        // 更新
        PatrolStandardDO updateObj = PatrolStandardConvert.INSTANCE.convert(updateReqVO);
        patrolStandardMapper.updateById(updateObj);
        //更改项目
        LambdaQueryWrapper<PatrolStandardItemsDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true,PatrolStandardItemsDO::getTemplateId,updateReqVO.getId());
        patrolStandardItemsMapper.delete(lqw);
        // 处理携带的项目数据
        if (updateReqVO.getPatrolStandardItemsDOList().size()>0){
            updateReqVO.getPatrolStandardItemsDOList().stream().forEach(e->{
                e.setTemplateId(updateReqVO.getId());
            });
        }
        patrolStandardItemsMapper.insertBatch(updateReqVO.getPatrolStandardItemsDOList());
    }

    @Override
    public void deletePatrolStandard(Long id) {
        // 校验存在
        validatePatrolStandardExists(id);
        // 删除
        patrolStandardMapper.deleteById(id);
        //更改项目
        LambdaQueryWrapper<PatrolStandardItemsDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true,PatrolStandardItemsDO::getTemplateId,id);
        patrolStandardItemsMapper.delete(lqw);
    }

    private void validatePatrolStandardExists(Long id) {
        if (patrolStandardMapper.selectById(id) == null) {
            throw exception(PATROL_STANDARD_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchPatrolStandard(Set<Long> ids) {
        // 校验存在
        validatePatrolStandardExists(ids);
        // 删除
        patrolStandardMapper.deleteBatchIds(ids);
    }

    private void validatePatrolStandardExists(Set<Long> ids) {
        Set<Long> idResult = patrolStandardMapper
            .selectList(PatrolStandardDO::getId, ids)
            .stream()
            .map(PatrolStandardDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            PATROL_STANDARD_NOT_EXISTS.getCode(),
            PATROL_STANDARD_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public PatrolStandardDO getPatrolStandard(Long id) {
        PatrolStandardDO patrolStandardDO=patrolStandardMapper.selectById(id);
        LambdaQueryWrapper<PatrolStandardItemsDO> lqw=Wrappers.lambdaQuery();
        lqw.eq(true,PatrolStandardItemsDO::getTemplateId,id);
        patrolStandardDO.setPatrolStandardItemsDOList(patrolStandardItemsMapper.selectList(lqw));
        return patrolStandardDO;
    }
    public PatrolStandardDO getPatrolStandardByProductId(Long id) {
        LambdaQueryWrapper<PatrolStandardDO> lqws=Wrappers.lambdaQuery();
        lqws.eq(true,PatrolStandardDO::getDeviceTypeId,id);
        PatrolStandardDO patrolStandardDO=patrolStandardMapper.selectOne(lqws);
        if (ObjectUtil.isNotEmpty(patrolStandardDO)){
            LambdaQueryWrapper<PatrolStandardItemsDO> lqw=Wrappers.lambdaQuery();
            lqw.eq(true,PatrolStandardItemsDO::getTemplateId,patrolStandardDO.getId());
            patrolStandardDO.setPatrolStandardItemsDOList(patrolStandardItemsMapper.selectList(lqw));
        }
        return patrolStandardDO;
    }
    @Override
    public List<PatrolStandardDO> getPatrolStandardList(Collection<Long> ids) {
        return patrolStandardMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<PatrolStandardDO> getPatrolStandardPage(PatrolStandardPageReqVO pageReqVO) {
        PageResult<PatrolStandardDO> pageResult=patrolStandardMapper.selectPage(pageReqVO);
        if (pageResult.getList().size()>0){
            List<PatrolStandardDO> list=pageResult.getList();
            list.forEach(e->{
                if (StringUtils.isNotEmpty(e.getUpdater())){
                    AdminUserRespDTO data = adminUserApi.getUser(Long.valueOf(e.getUpdater())).getData();
                    if (ObjectUtil.isNotEmpty(data)){
                        e.setUpdater(data.getNickname());
                    }else{
                        e.setUpdater(" ");
                    }

                }

            });
            pageResult.setList(list);
        }
        return pageResult;
    }

    @Override
    public List<PatrolStandardDO> getPatrolStandardList(PatrolStandardExportReqVO exportReqVO) {
        return patrolStandardMapper.selectList(exportReqVO);
    }

    @Override
    public PatrolStandardDO getInfoByDeviceId(String id) {
        CommonResult<DeviceRespDTO> device = deviceApi.getDevice(id);
        return this.getPatrolStandardByProductId(Long.valueOf(device.getData().getProductId()));
    }

}
