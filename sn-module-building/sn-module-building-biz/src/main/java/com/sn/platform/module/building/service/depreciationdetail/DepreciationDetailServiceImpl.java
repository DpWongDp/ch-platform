package com.sn.platform.module.building.service.depreciationdetail;

import cn.hutool.core.lang.UUID;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import com.sn.platform.module.building.controller.admin.depreciationdetail.vo.*;
import com.sn.platform.module.building.dal.dataobject.depreciationdetail.DepreciationDetailDO;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.util.object.BeanUtils;

import com.sn.platform.module.building.dal.mysql.depreciationdetail.DepreciationDetailMapper;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.*;

/**
 * 资产折旧明细记录 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class DepreciationDetailServiceImpl extends ServiceImpl<DepreciationDetailMapper, DepreciationDetailDO> implements DepreciationDetailService {

    @Resource
    private DepreciationDetailMapper depreciationDetailMapper;

    @Override
    public String createDepreciationDetail(DepreciationDetailSaveReqVO createReqVO) {
        // 插入
        DepreciationDetailDO depreciationDetail = BeanUtils.toBean(createReqVO, DepreciationDetailDO.class);
        depreciationDetailMapper.insert(depreciationDetail);
        // 返回
        return depreciationDetail.getId();
    }

    @Override
    public void updateDepreciationDetail(DepreciationDetailSaveReqVO updateReqVO) {
        // 校验存在
        validateDepreciationDetailExists(updateReqVO.getId());
        // 更新
        DepreciationDetailDO updateObj = BeanUtils.toBean(updateReqVO, DepreciationDetailDO.class);
        depreciationDetailMapper.updateById(updateObj);
    }

    @Override
    public void deleteDepreciationDetail(String id) {
        // 校验存在
        validateDepreciationDetailExists(id);
        // 删除
        depreciationDetailMapper.deleteById(id);
    }

    private DepreciationDetailDO validateDepreciationDetailExists(String id) {
        var entity = depreciationDetailMapper.selectById(id);
        if (entity == null) {
            throw exception(DEPRECIATION_DETAIL_NOT_EXISTS);
        }
        return entity;
    }

    @Override
    public DepreciationDetailDO getDepreciationDetail(String id) {
        return depreciationDetailMapper.selectById(id);
    }

    @Override
    public PageResult<DepreciationDetailDO> getDepreciationDetailPage(DepreciationDetailPageReqVO pageReqVO) {
        return depreciationDetailMapper.selectPage(pageReqVO);
    }

    @Override
    public List<DepreciationDetailDO> getAllDepreciationDetailList(DepreciationDetailPageReqVO pageReqVO) {
        return depreciationDetailMapper.selectAllList(pageReqVO);
    }

}