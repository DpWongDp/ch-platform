package com.sn.platform.module.building.service.depreciationrecord;

import cn.hutool.core.lang.UUID;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.sn.platform.module.building.controller.admin.depreciationrecord.vo.*;
import com.sn.platform.module.building.dal.dataobject.depreciationrecord.DepreciationRecordDO;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.util.object.BeanUtils;

import com.sn.platform.module.building.dal.mysql.depreciationrecord.DepreciationRecordMapper;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.*;

/**
 * 资产折旧处置记录 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class DepreciationRecordServiceImpl extends ServiceImpl<DepreciationRecordMapper, DepreciationRecordDO> implements DepreciationRecordService {

    @Resource
    private DepreciationRecordMapper depreciationRecordMapper;

    @Override
    public String createDepreciationRecord(DepreciationRecordSaveReqVO createReqVO) {
        // 插入
        DepreciationRecordDO depreciationRecord = BeanUtils.toBean(createReqVO, DepreciationRecordDO.class);
        depreciationRecordMapper.insert(depreciationRecord);
        // 返回
        return depreciationRecord.getId();
    }

    @Override
    public void updateDepreciationRecord(DepreciationRecordSaveReqVO updateReqVO) {
        // 校验存在
        validateDepreciationRecordExists(updateReqVO.getId());
        // 更新
        DepreciationRecordDO updateObj = BeanUtils.toBean(updateReqVO, DepreciationRecordDO.class);
        depreciationRecordMapper.updateById(updateObj);
    }

    @Override
    public void deleteDepreciationRecord(String id) {
        // 校验存在
        validateDepreciationRecordExists(id);
        // 删除
        depreciationRecordMapper.deleteById(id);
    }

    private DepreciationRecordDO validateDepreciationRecordExists(String id) {
        var entity = depreciationRecordMapper.selectById(id);
        if (entity == null) {
            throw exception(DEPRECIATION_RECORD_NOT_EXISTS);
        }
        return entity;
    }

    @Override
    public DepreciationRecordDO getDepreciationRecord(String id) {
        return depreciationRecordMapper.selectById(id);
    }

    @Override
    public PageResult<DepreciationRecordDO> getDepreciationRecordPage(DepreciationRecordPageReqVO pageReqVO) {
        return depreciationRecordMapper.selectPage(pageReqVO);
    }

    @Override
    public List<DepreciationRecordDO> getAllDepreciationRecordList(DepreciationRecordPageReqVO pageReqVO) {
        return depreciationRecordMapper.selectAllList(pageReqVO);
    }

}