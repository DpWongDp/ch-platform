package com.sn.platform.module.building.service.typeconfig;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.assets.enums.space.SpaceIdEnum;
import com.sn.platform.module.building.controller.admin.typeconfig.vo.TypeConfigPageReqVO;
import com.sn.platform.module.building.controller.admin.typeconfig.vo.TypeConfigSaveReqVO;
import com.sn.platform.module.building.controller.admin.typeconfig.vo.TypeConfigTreeRespVO;
import com.sn.platform.module.building.dal.dataobject.typeconfig.TypeConfigDO;
import com.sn.platform.module.building.dal.mysql.typeconfig.TypeConfigMapper;
import com.sn.platform.module.building.enums.account.AccountTypeEnum;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.framework.common.util.collection.CollectionUtils.convertSet;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.TYPE_CONFIG_NOT_EXISTS;

/**
 * 资产类型信息管理 Service 实现类
 *
 * @author 顺德农商行
 */
@Service
@Validated
public class TypeConfigServiceImpl implements TypeConfigService {

    @Resource
    private TypeConfigMapper typeConfigMapper;

    @Override
    public Long createTypeConfig(TypeConfigSaveReqVO createReqVO) {
        // 插入
        TypeConfigDO typeConfig = BeanUtils.toBean(createReqVO, TypeConfigDO.class);
        TypeConfigDO typeConfigDO = typeConfigMapper.selectOne(TypeConfigDO::getTypeCode, typeConfig.getTypeCode());
        if (ObjectUtil.isNotNull(typeConfigDO)) {
            throw exception("分类编码已存在，请重新输入！");
        }
        typeConfigMapper.insert(typeConfig);
        // 返回
        return typeConfig.getId();
    }

    @Override
    public void updateTypeConfig(TypeConfigSaveReqVO updateReqVO) {
        // 校验存在
        validateTypeConfigExists(updateReqVO.getId());
        // 更新
        TypeConfigDO updateObj = BeanUtils.toBean(updateReqVO, TypeConfigDO.class);
        typeConfigMapper.updateById(updateObj);
    }

    @Override
    public void deleteTypeConfig(Long id) {
        // 校验存在
        validateTypeConfigExists(id);
        // 删除
        typeConfigMapper.deleteById(id);
    }

    private void validateTypeConfigExists(Long id) {
        if (typeConfigMapper.selectById(id) == null) {
            throw exception(TYPE_CONFIG_NOT_EXISTS);
        }
    }

    @Override
    public TypeConfigDO getTypeConfig(Long id) {
        return typeConfigMapper.selectById(id);
    }

    @Override
    public PageResult<TypeConfigDO> getTypeConfigPage(TypeConfigPageReqVO pageReqVO) {
        return typeConfigMapper.selectPage(pageReqVO);
    }

    @Override
    public List<TypeConfigDO> getTypeConfigList(String id) {
        if (ObjectUtil.isNull(id)) {
            id = SpaceIdEnum.ROOT.getId();
        }
        return this.getChildSpaceList(Long.valueOf(id));
    }

    @Override
    public List<TypeConfigTreeRespVO> getTypeConfigTree(Long id) {
        List<TypeConfigTreeRespVO> treeRespVOList = new LinkedList<>();
        if (NumberUtil.equals(AccountTypeEnum.ROOT.getId(), id)) {
            TypeConfigDO rootTypeConfigDO = typeConfigMapper.selectOne(TypeConfigDO::getParentId, id);
            if (ObjectUtil.isNull(rootTypeConfigDO)) {
                return List.of();
            }
            treeRespVOList.add(BeanUtils.toBean(rootTypeConfigDO, TypeConfigTreeRespVO.class));
        } else {
            TypeConfigDO rootTypeConfigDO = typeConfigMapper.selectById(id);
            if (ObjectUtil.isNull(rootTypeConfigDO)) {
                return List.of();
            }
            treeRespVOList.add(BeanUtils.toBean(rootTypeConfigDO, TypeConfigTreeRespVO.class));
        }
        Map<Long, TypeConfigTreeRespVO> cacheMap = new ConcurrentHashMap<>();
        for (TypeConfigTreeRespVO typeConfigTreeRespVO : treeRespVOList) {
            cacheMap.put(typeConfigTreeRespVO.getId(), typeConfigTreeRespVO);
        }
        return buildTypeConfigTree(Collections.singleton(id), treeRespVOList, cacheMap);
    }

    private List<TypeConfigTreeRespVO> buildTypeConfigTree(Collection<Long> parentIds,
                                                           List<TypeConfigTreeRespVO> treeRepVOList,
                                                           final Map<Long, TypeConfigTreeRespVO> cacheMap) {
        if (CollUtil.isEmpty(parentIds)) {
            return treeRepVOList;
        }
        List<TypeConfigDO> typeConfigDOS = typeConfigMapper.selectListByParentId(parentIds);
        if (CollUtil.isEmpty(typeConfigDOS)) {
            return treeRepVOList;
        }
        List<TypeConfigTreeRespVO> childTypeConfigDOList = BeanUtils.toBean(typeConfigDOS, TypeConfigTreeRespVO.class);
        childTypeConfigDOList.forEach(childTypeConfigDO ->
                cacheMap.putIfAbsent(childTypeConfigDO.getId(), childTypeConfigDO));
        Map<Long, List<TypeConfigTreeRespVO>> childRespVOMap = childTypeConfigDOList.stream()
                .collect(Collectors.groupingBy(TypeConfigTreeRespVO::getParentId));
        childRespVOMap.forEach((k, v) -> {
            TypeConfigTreeRespVO root = cacheMap.get(k);
            if (ObjectUtil.isNull(root)) {
                return;
            }
            if (CollectionUtil.isEmpty(root.getChildren())) {
                root.setChildren(v);
            } else {
                root.getChildren().addAll(v);
            }
        });

        return buildTypeConfigTree(convertSet(childTypeConfigDOList, TypeConfigTreeRespVO::getId), treeRepVOList, cacheMap);
    }

    public List<TypeConfigDO> getChildSpaceList(Long id) {
        List<TypeConfigDO> children = new LinkedList<>();
        // 遍历每一层
        Collection<Long> parentIds = Collections.singleton(id);
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            // 查询当前层，所有的子项
            List<TypeConfigDO> spaces = typeConfigMapper.selectListByParentId(parentIds);
            // 1. 如果没有子项，则结束遍历
            if (CollUtil.isEmpty(spaces)) {
                break;
            }
            // 2. 如果有子项，继续遍历
            children.addAll(spaces);
            parentIds = convertSet(spaces, TypeConfigDO::getId);
        }
        return children;
    }
}