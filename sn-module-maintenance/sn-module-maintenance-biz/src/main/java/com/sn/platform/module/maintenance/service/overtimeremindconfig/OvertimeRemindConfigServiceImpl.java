package com.sn.platform.module.maintenance.service.overtimeremindconfig;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.maintenance.controller.admin.overtimeremindconfig.vo.OvertimeRemindConfigPageReqVO;
import com.sn.platform.module.maintenance.controller.admin.overtimeremindconfig.vo.OvertimeRemindConfigSaveReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.overtimeremindconfig.OvertimeRemindConfigDO;
import com.sn.platform.module.maintenance.dal.mysql.overtimeremindconfig.OvertimeRemindConfigMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;


/**
 * 工单超时配置 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class OvertimeRemindConfigServiceImpl extends ServiceImpl<OvertimeRemindConfigMapper, OvertimeRemindConfigDO> implements OvertimeRemindConfigService {

    @Resource
    private OvertimeRemindConfigMapper overtimeRemindConfigMapper;

    @Override
    public Long createOvertimeRemindConfig(OvertimeRemindConfigSaveReqVO createReqVO) {
        // 插入
        OvertimeRemindConfigDO overtimeRemindConfig = BeanUtils.toBean(createReqVO, OvertimeRemindConfigDO.class);
        overtimeRemindConfigMapper.insert(overtimeRemindConfig);
        // 返回
        return overtimeRemindConfig.getId();
    }

    @Override
    public void updateOvertimeRemindConfig(OvertimeRemindConfigSaveReqVO updateReqVO) {
        // 校验存在
        validateOvertimeRemindConfigExists(updateReqVO.getId());
        // 更新
        OvertimeRemindConfigDO updateObj = BeanUtils.toBean(updateReqVO, OvertimeRemindConfigDO.class);
        overtimeRemindConfigMapper.updateById(updateObj);
    }

    @Override
    public void deleteOvertimeRemindConfig(Long id) {
        // 校验存在
        validateOvertimeRemindConfigExists(id);
        // 删除
        overtimeRemindConfigMapper.deleteById(id);
    }

    private OvertimeRemindConfigDO validateOvertimeRemindConfigExists(Long id) {
        OvertimeRemindConfigDO entity = (OvertimeRemindConfigDO) overtimeRemindConfigMapper.selectById(id);
        if (entity == null) {
            throw exception("工单超时配置不存在");
        }
        return entity;
    }

    @Override
    public OvertimeRemindConfigDO getOvertimeRemindConfig(Long id) {
        return overtimeRemindConfigMapper.selectById(id);
    }

    @Override
    public PageResult<OvertimeRemindConfigDO> getOvertimeRemindConfigPage(OvertimeRemindConfigPageReqVO pageReqVO) {
        return overtimeRemindConfigMapper.selectPage(pageReqVO);
    }

    @Override
    @TenantIgnore
    public List<OvertimeRemindConfigDO> getAllOvertimeRemindConfigList(OvertimeRemindConfigPageReqVO pageReqVO) {
        return overtimeRemindConfigMapper.selectAllList(pageReqVO);
    }

}