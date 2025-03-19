package com.sn.platform.module.building.service.rfidconfig;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.building.controller.admin.rfidconfig.vo.RfidConfigPageReqVO;
import com.sn.platform.module.building.controller.admin.rfidconfig.vo.RfidConfigSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.rfidconfig.RfidConfigDO;
import com.sn.platform.module.building.dal.mysql.rfidconfig.RfidConfigMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.RFID_CONFIG_NOT_EXISTS;

/**
 * RFID信息管理 Service 实现类
 *
 * @author 顺德农商行
 */
@Service
@Validated
public class RfidConfigServiceImpl implements RfidConfigService {

    @Resource
    private RfidConfigMapper rfidConfigMapper;

    @Override
    public Long createRfidConfig(RfidConfigSaveReqVO createReqVO) {
        // 插入
        RfidConfigDO rfidConfig = BeanUtils.toBean(createReqVO, RfidConfigDO.class);
        RfidConfigDO rfidConfigDO = rfidConfigMapper.selectOne(RfidConfigDO::getRfidCode, createReqVO.getRfidCode());
        if (ObjectUtil.isNotNull(rfidConfigDO)) {
            throw exception("RFID编号已存在，请重新输入!");
        }
        rfidConfigMapper.insert(rfidConfig);
        // 返回
        return rfidConfig.getId();
    }

    @Override
    public void updateRfidConfig(RfidConfigSaveReqVO updateReqVO) {
        // 校验存在
        validateRfidConfigExists(updateReqVO.getId());
        // 更新
        RfidConfigDO updateObj = BeanUtils.toBean(updateReqVO, RfidConfigDO.class);
        rfidConfigMapper.updateById(updateObj);
    }

    @Override
    public void deleteRfidConfig(Long id) {
        // 校验存在
        validateRfidConfigExists(id);
        // 删除
        rfidConfigMapper.deleteById(id);
    }

    private void validateRfidConfigExists(Long id) {
        if (rfidConfigMapper.selectById(id) == null) {
            throw exception(RFID_CONFIG_NOT_EXISTS);
        }
    }

    @Override
    public RfidConfigDO getRfidConfig(Long id) {
        return rfidConfigMapper.selectById(id);
    }

    @Override
    public PageResult<RfidConfigDO> getRfidConfigPage(RfidConfigPageReqVO pageReqVO) {
        return rfidConfigMapper.selectPage(pageReqVO);
    }

    @Override
    public Boolean insertBatch(List<RfidConfigDO> list) {
        return rfidConfigMapper.insertBatch(list);
    }

    @Override
    public List<RfidConfigDO> getRfidConfigList(RfidConfigDO rfidConfigDO) {
        LambdaQueryWrapper<RfidConfigDO> lqw = Wrappers.lambdaQuery();
        //根据需求可增加条件
        return rfidConfigMapper.selectList(lqw);
    }

}