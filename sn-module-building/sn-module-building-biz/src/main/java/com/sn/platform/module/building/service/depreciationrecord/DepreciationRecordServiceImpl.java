package com.sn.platform.module.building.service.depreciationrecord;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.module.building.controller.admin.depreciationrecord.vo.DepreciationRecordPageReqVO;
import com.sn.platform.module.building.controller.admin.depreciationrecord.vo.DepreciationRecordSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.depreciationrecord.DepreciationRecordDO;
import com.sn.platform.module.building.dal.mysql.depreciationrecord.DepreciationRecordMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.DEPRECIATION_RECORD_NOT_EXISTS;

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
        depreciationRecord.setCode("CZ" + StrUtil.subSufByLength("" + System.currentTimeMillis(), 8));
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
    public Boolean approveDepreciationRecord(DepreciationRecordSaveReqVO createReqVO) {
        DepreciationRecordDO recordDO = validateDepreciationRecordExists(createReqVO.getId());
        // 状态(0待审批,1审批通过,2审批驳回)
        if (0 != recordDO.getStatus()) {
            throw exception("当前数据不能进行审批");
        }
        Long loginUserId = SecurityFrameworkUtils.getLoginUserId();
        if (loginUserId == null) {
            throw exception("请登录后尝试!");
        }
        if (ObjectUtil.notEqual(loginUserId, recordDO.getApprover())) {
            throw exception("当前用户不是审批人");
        }
        recordDO.setStatus(createReqVO.getStatus());
        depreciationRecordMapper.updateById(recordDO);
        return true;
    }

    @Override
    public List<DepreciationRecordDO> getAllDepreciationRecordList(DepreciationRecordPageReqVO pageReqVO) {
        return depreciationRecordMapper.selectAllList(pageReqVO);
    }

}