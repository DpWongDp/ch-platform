package com.sn.platform.module.visitor.service.visitrecord;

import cn.hutool.core.lang.UUID;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.sn.platform.module.visitor.controller.admin.visitrecord.vo.*;
import com.sn.platform.module.visitor.dal.dataobject.visitrecord.VisitRecordDO;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.util.object.BeanUtils;

import com.sn.platform.module.visitor.dal.mysql.visitrecord.VisitRecordMapper;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.visitor.enums.ErrorCodeConstants.*;

/**
 * 访客到访记录 Service 实现类
 *
 * @author 系统管理员
 */
@Service
@Validated
public class VisitRecordServiceImpl extends ServiceImpl<VisitRecordMapper, VisitRecordDO> implements VisitRecordService {

    @Resource
    private VisitRecordMapper visitRecordMapper;

    @Override
    public String createVisitRecord(VisitRecordSaveReqVO createReqVO) {
        // 插入
        VisitRecordDO visitRecord = BeanUtils.toBean(createReqVO, VisitRecordDO.class);
        visitRecord.setId(UUID.randomUUID().toString());
        visitRecordMapper.insert(visitRecord);
        // 返回
        return visitRecord.getId();
    }

    @Override
    public void updateVisitRecord(VisitRecordSaveReqVO updateReqVO) {
        // 校验存在
        validateVisitRecordExists(updateReqVO.getId());
        // 更新
        VisitRecordDO updateObj = BeanUtils.toBean(updateReqVO, VisitRecordDO.class);
        visitRecordMapper.updateById(updateObj);
    }

    @Override
    public void deleteVisitRecord(String id) {
        // 校验存在
        validateVisitRecordExists(id);
        // 删除
        visitRecordMapper.deleteById(id);
    }

    private void validateVisitRecordExists(String id) {
        if (visitRecordMapper.selectById(id) == null) {
            throw exception(VISIT_RECORD_NOT_EXISTS);
        }
    }

    @Override
    public VisitRecordDO getVisitRecord(String id) {
        return visitRecordMapper.selectById(id);
    }

    @Override
    public PageResult<VisitRecordDO> getVisitRecordPage(VisitRecordPageReqVO pageReqVO) {
        return visitRecordMapper.selectPage(pageReqVO);
    }

    @Override
    public List<VisitRecordDO> getAllVisitRecordList(VisitRecordPageReqVO pageReqVO) {
        return visitRecordMapper.selectAllList(pageReqVO);
    }

}