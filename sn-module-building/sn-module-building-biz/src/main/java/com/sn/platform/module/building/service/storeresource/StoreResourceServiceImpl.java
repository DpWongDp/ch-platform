package com.sn.platform.module.building.service.storeresource;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.building.controller.admin.storeresource.vo.StoreResourcePageReqVO;
import com.sn.platform.module.building.controller.admin.storeresource.vo.StoreResourceSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.storeresource.StoreResourceDO;
import com.sn.platform.module.building.dal.mysql.storeresource.StoreResourceMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.STORE_RESOURCE_NOT_EXISTS;

/**
 * 资产仓库台账信息中间 Service 实现类
 *
 * @author 顺德农商行
 */
@Service
@Validated
public class StoreResourceServiceImpl implements StoreResourceService {

    @Resource
    private StoreResourceMapper storeResourceMapper;

    @Override
    public Long createStoreResource(StoreResourceSaveReqVO createReqVO) {
        // 插入
        StoreResourceDO storeResource = BeanUtils.toBean(createReqVO, StoreResourceDO.class);
        storeResourceMapper.insert(storeResource);
        // 返回
        return storeResource.getId();
    }

    @Override
    public void updateStoreResource(StoreResourceSaveReqVO updateReqVO) {
        // 校验存在
        validateStoreResourceExists(updateReqVO.getId());
        // 更新
        StoreResourceDO updateObj = BeanUtils.toBean(updateReqVO, StoreResourceDO.class);
        storeResourceMapper.updateById(updateObj);
    }

    @Override
    public void deleteStoreResource(Long id) {
        // 校验存在
        validateStoreResourceExists(id);
        // 删除
        storeResourceMapper.deleteById(id);
    }

    private void validateStoreResourceExists(Long id) {
        if (storeResourceMapper.selectById(id) == null) {
            throw exception(STORE_RESOURCE_NOT_EXISTS);
        }
    }

    @Override
    public StoreResourceDO getStoreResource(Long id) {
        return storeResourceMapper.selectById(id);
    }

    @Override
    public PageResult<StoreResourceDO> getStoreResourcePage(StoreResourcePageReqVO pageReqVO) {
        return storeResourceMapper.selectPage(pageReqVO);
    }

}