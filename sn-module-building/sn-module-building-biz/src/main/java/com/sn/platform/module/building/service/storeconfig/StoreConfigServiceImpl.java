package com.sn.platform.module.building.service.storeconfig;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.assets.enums.space.SpaceIdEnum;
import com.sn.platform.module.building.controller.admin.storeconfig.vo.StoreConfigPageReqVO;
import com.sn.platform.module.building.controller.admin.storeconfig.vo.StoreConfigSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.storeconfig.StoreConfigDO;
import com.sn.platform.module.building.dal.mysql.storeconfig.StoreConfigMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.framework.common.util.collection.CollectionUtils.convertSet;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.STORE_CONFIG_NOT_EXISTS;

/**
 * 仓库信息管理 Service 实现类
 *
 * @author 顺德农商行
 */
@Service
@Validated
public class StoreConfigServiceImpl implements StoreConfigService {

    @Resource
    private StoreConfigMapper storeConfigMapper;

    @Override
    public Long createStoreConfig(StoreConfigSaveReqVO createReqVO) {
        // 插入
        StoreConfigDO storeConfig = BeanUtils.toBean(createReqVO, StoreConfigDO.class);
        storeConfigMapper.insert(storeConfig);
        // 返回
        return storeConfig.getId();
    }

    @Override
    public void updateStoreConfig(StoreConfigSaveReqVO updateReqVO) {
        // 校验存在
        validateStoreConfigExists(updateReqVO.getId());
        // 更新
        StoreConfigDO updateObj = BeanUtils.toBean(updateReqVO, StoreConfigDO.class);
        storeConfigMapper.updateById(updateObj);
    }

    @Override
    public void deleteStoreConfig(Long id) {
        // 校验存在
        validateStoreConfigExists(id);
        // 删除
        storeConfigMapper.deleteById(id);
    }

    private void validateStoreConfigExists(Long id) {
        if (storeConfigMapper.selectById(id) == null) {
            throw exception(STORE_CONFIG_NOT_EXISTS);
        }
    }

    @Override
    public StoreConfigDO getStoreConfig(Long id) {
        return storeConfigMapper.selectById(id);
    }

    @Override
    public PageResult<StoreConfigDO> getStoreConfigPage(StoreConfigPageReqVO pageReqVO) {
        return storeConfigMapper.selectPage(pageReqVO);
    }

    @Override
    public List<StoreConfigDO> getStoreList(String id) {
        if(ObjectUtil.isNull(id)){
            id = SpaceIdEnum.ROOT.getId();
        }
        return this.getChildSpaceList(Long.valueOf(id));
    }

    public List<StoreConfigDO> getChildSpaceList(Long id) {
        List<StoreConfigDO> children = new LinkedList<>();
        // 遍历每一层
        Collection<Long> parentIds = Collections.singleton(id);
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            // 查询当前层，所有的子项
            List<StoreConfigDO> spaces = storeConfigMapper.selectListByParentId(parentIds);
            // 1. 如果没有子项，则结束遍历
            if (CollUtil.isEmpty(spaces)) {
                break;
            }
            // 2. 如果有子项，继续遍历
            children.addAll(spaces);
            parentIds = convertSet(spaces, StoreConfigDO::getId);
        }
        return children;
    }
}