package com.sn.platform.module.energy.service.warningconfig;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.warningconfig.vo.WarningConfigCreateReqVO;
import com.sn.platform.module.energy.controller.admin.warningconfig.vo.WarningConfigExportReqVO;
import com.sn.platform.module.energy.controller.admin.warningconfig.vo.WarningConfigPageReqVO;
import com.sn.platform.module.energy.controller.admin.warningconfig.vo.WarningConfigUpdateReqVO;
import com.sn.platform.module.energy.convert.warningconfig.WarningConfigConvert;
import com.sn.platform.module.energy.dal.dataobject.warningconfig.WarningConfigDO;
import com.sn.platform.module.energy.dal.dataobject.warningconfigdevice.WarningConfigDeviceDO;
import com.sn.platform.module.energy.dal.dataobject.warningthreshold.WarningThresholdDO;
import com.sn.platform.module.energy.dal.mysql.warningconfig.WarningConfigMapper;
import com.sn.platform.module.energy.dal.mysql.warningconfigdevice.WarningConfigDeviceMapper;
import com.sn.platform.module.energy.dal.mysql.warningthreshold.WarningThresholdMapper;
import com.sn.platform.module.energy.enums.DataTypeConstants;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.WARNING_CONFIG_NOT_EXISTS;

/**
 * 用能预警配置 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class WarningConfigServiceImpl implements WarningConfigService {

    @Resource
    private WarningConfigMapper warningConfigMapper;
    @Resource
    private WarningThresholdMapper warningThresholdMapper;
    @Resource
    private WarningConfigDeviceMapper warningConfigDeviceMapper;

    @Override
    public Long createWarningConfig(WarningConfigCreateReqVO createReqVO) {
        // 插入
        WarningConfigDO warningConfig = WarningConfigConvert.INSTANCE.convert(createReqVO);
        warningConfig.setStrategyCode(DataTypeConstants.ENERGY_WARNING +System.currentTimeMillis());
        warningConfigMapper.insert(warningConfig);
        //插入所关联的阈值
        List<WarningThresholdDO> warningThresholdDOS=createReqVO.getThresholdList();
        warningThresholdDOS.stream().forEach(r->{
            r.setWarningConfigId(warningConfig.getId());
        });
        warningThresholdMapper.insertBatch(warningThresholdDOS);
        // 返回
        return warningConfig.getId();
    }

    @Override
    public void updateWarningConfig(WarningConfigUpdateReqVO updateReqVO) {
        // 校验存在
        validateWarningConfigExists(updateReqVO.getId());
        // 更新
        WarningConfigDO updateObj = WarningConfigConvert.INSTANCE.convert(updateReqVO);
        warningConfigMapper.updateById(updateObj);
        if (updateReqVO.getThresholdList().size()>0){
            for (WarningThresholdDO warningThresholdDO: updateReqVO.getThresholdList()) {
                warningThresholdDO.setWarningConfigId(updateReqVO.getId());
            }
            warningThresholdMapper.updateBatch(updateReqVO.getThresholdList());
        }
    }

    @Override
    public void updateWarningConfigByStatus(WarningConfigUpdateReqVO updateReqVO) {
        WarningConfigDO warningConfigDO=new WarningConfigDO();
        warningConfigDO.setEnable(updateReqVO.getEnable());
        LambdaQueryWrapper<WarningConfigDO> lqw =Wrappers.lambdaQuery();
        lqw.eq(true,WarningConfigDO::getId,updateReqVO.getId());
        warningConfigMapper.update(warningConfigDO,lqw);
    }

    @Override
    public void deleteWarningConfig(Long id) {
        // 校验存在
        validateWarningConfigExists(id);
        // 删除
        warningConfigMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private WarningConfigDO validateWarningConfigExists(Long id) {
        WarningConfigDO result = warningConfigMapper.selectById(id);
        if (result == null) {
            throw exception(WARNING_CONFIG_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchWarningConfig(Set<Long> ids) {
        // 校验存在
        validateWarningConfigExists(ids);
        // 删除
        warningConfigMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<WarningConfigDO> validateWarningConfigExists(Set<Long> ids) {
        List<WarningConfigDO> resultList = warningConfigMapper
            .selectList(WarningConfigDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(WarningConfigDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            WARNING_CONFIG_NOT_EXISTS.getCode(),
            WARNING_CONFIG_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public WarningConfigDO getWarningConfig(Long id) {
       WarningConfigDO warningConfigDO=warningConfigMapper.selectById(id);
       LambdaQueryWrapper<WarningThresholdDO> lqw=Wrappers.lambdaQuery();
       lqw.eq(true,WarningThresholdDO::getWarningConfigId,id);
       warningConfigDO.setWarningThresholdDOList(warningThresholdMapper.selectList(lqw));
        return warningConfigDO;
    }

    @Override
    public List<WarningConfigDO> getWarningConfigList(Collection<Long> ids) {
        return warningConfigMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<WarningConfigDO> getWarningConfigPage(WarningConfigPageReqVO pageReqVO) {
        PageResult<WarningConfigDO> pageResult=warningConfigMapper.selectPage(pageReqVO);
        if (pageResult.getList().size()>0){
            pageResult.getList().stream().forEach(e->{
                LambdaQueryWrapper<WarningConfigDeviceDO> lqw = Wrappers.lambdaQuery();
                lqw.eq(true,WarningConfigDeviceDO::getWarningConfigId,e.getId());
                e.setTotal(warningConfigDeviceMapper.selectCount(lqw));
            });
        }
        return pageResult;
    }

    @Override
    public List<WarningConfigDO> getWarningConfigList(WarningConfigExportReqVO exportReqVO) {
        return warningConfigMapper.selectList(exportReqVO);
    }

    @Override
    public List<WarningConfigDO> getAllWarningConfigList() {
        return warningConfigMapper.selectList(new WarningConfigExportReqVO());
    }

}
