package com.sn.platform.module.building.service.patrolorderdevice;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.building.controller.admin.patrolorderdevice.vo.PatrolOrderDevicePageReqVO;
import com.sn.platform.module.building.controller.admin.patrolorderdevice.vo.PatrolOrderDeviceSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.patrolorderdevice.PatrolOrderDeviceDO;
import com.sn.platform.module.building.dal.mysql.patrolorderdevice.PatrolOrderDeviceMapper;
import com.sn.platform.module.building.service.account.AccountService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.PATROL_ORDER_DEVICE_NOT_EXISTS;

/**
 * 资产计划设备 Service 实现类
 *
 * @author 顺德农商行
 */
@Service
@Validated
public class PatrolOrderDeviceServiceImpl implements PatrolOrderDeviceService {

    @Resource
    private PatrolOrderDeviceMapper patrolOrderDeviceMapper;
    @Resource
    private AccountService accountService;
    @Override
    public Long createPatrolOrderDevice(PatrolOrderDeviceSaveReqVO createReqVO) {
        // 插入
        PatrolOrderDeviceDO patrolOrderDevice = BeanUtils.toBean(createReqVO, PatrolOrderDeviceDO.class);
        patrolOrderDeviceMapper.insert(patrolOrderDevice);
        // 返回
        return patrolOrderDevice.getId();
    }

    @Override
    public void updatePatrolOrderDevice(PatrolOrderDeviceSaveReqVO updateReqVO) {
        // 校验存在
        validatePatrolOrderDeviceExists(updateReqVO.getId());
        // 更新
        PatrolOrderDeviceDO updateObj = BeanUtils.toBean(updateReqVO, PatrolOrderDeviceDO.class);
        patrolOrderDeviceMapper.updateById(updateObj);
    }

    @Override
    public void deletePatrolOrderDevice(Long id) {
        // 校验存在
        validatePatrolOrderDeviceExists(id);
        // 删除
        patrolOrderDeviceMapper.deleteById(id);
    }

    private void validatePatrolOrderDeviceExists(Long id) {
        if (patrolOrderDeviceMapper.selectById(id) == null) {
            throw exception(PATROL_ORDER_DEVICE_NOT_EXISTS);
        }
    }

    @Override
    public PatrolOrderDeviceDO getPatrolOrderDevice(Long id) {
        return patrolOrderDeviceMapper.selectById(id);
    }

    @Override
    public PageResult<PatrolOrderDeviceDO> getPatrolOrderDevicePage(PatrolOrderDevicePageReqVO pageReqVO) {
        if (ObjectUtil.isEmpty(pageReqVO.getIsKeepWatch())){
            pageReqVO.setIsKeepWatch(false);
        }
        PageResult<PatrolOrderDeviceDO> patrolOrderDeviceDOPage = patrolOrderDeviceMapper.selectPage(pageReqVO);
        if (ObjectUtil.isNotEmpty(patrolOrderDeviceDOPage.getList())&&patrolOrderDeviceDOPage.getList().size()>0){
            patrolOrderDeviceDOPage.getList().forEach(e->{
                AccountDO accountDO = accountService.getAccount(Long.valueOf(e.getPropertyId()));
                e.setAccountDO(accountDO);
            });
        }
        return patrolOrderDeviceDOPage;
    }

}