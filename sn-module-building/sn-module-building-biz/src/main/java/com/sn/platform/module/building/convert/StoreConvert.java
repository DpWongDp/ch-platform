package com.sn.platform.module.building.convert;

import cn.hutool.core.collection.CollUtil;
import com.sn.platform.module.assets.enums.space.SpaceIdEnum;
import com.sn.platform.module.building.controller.admin.storeconfig.vo.StoreConfigTreeRespVO;
import com.sn.platform.module.building.dal.dataobject.storeconfig.StoreConfigDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.slf4j.LoggerFactory;

import java.util.*;

import static com.sn.platform.framework.common.util.collection.CollectionUtils.filterList;

/**
 * 空间信息 Convert
 *
 * @author lidongming
 */
@Mapper
public interface StoreConvert {

    StoreConvert INSTANCE = Mappers.getMapper(StoreConvert.class);

    StoreConfigTreeRespVO convertTreeNode(StoreConfigDO spaceDO);

    /**
     * 将列表，构建成树
     *
     * @param instanceList 实例列表
     * @return 树
     */
    default List<StoreConfigTreeRespVO> buildSpaceTree(String id, List<StoreConfigDO> instanceList) {
        if (CollUtil.isEmpty(instanceList)) {
            return Collections.emptyList();
        }
        // 移除按钮
//        spaceList.removeIf(menu -> menu.getType().equals(MenuTypeEnum.BUTTON.getType()));
//        // 排序，保证空间的有序性
//        instanceList.sort(Comparator.comparing(SpaceDO::getSort));

        // 构建菜单树
        // 使用 LinkedHashMap 的原因，是为了排序 。实际也可以用 Stream API ，就是太丑了。
        Map<Long, StoreConfigTreeRespVO> treeNodeMap = new LinkedHashMap<>();
        instanceList.forEach(instance -> treeNodeMap.put(instance.getId(), StoreConvert.INSTANCE.convertTreeNode(instance)));
        // 处理父子关系
        treeNodeMap.values().stream().filter(node -> !node.getParentId().equals(SpaceIdEnum.ROOT.getId())).forEach(childNode -> {
            // 获得父节点
            StoreConfigTreeRespVO parentNode = treeNodeMap.get(childNode.getParentId());
            if (parentNode == null) {
                LoggerFactory.getLogger(getClass()).error("[buildRouterTree][resource({}) 找不到父资源({})]",
                        childNode.getId(), childNode.getParentId());
                return;
            }
            // 将自己添加到父节点中
            if (parentNode.getChildren() == null) {
                parentNode.setChildren(new ArrayList<>());
            }
            parentNode.getChildren().add(childNode);
        });
        // 获得到所有的根节点
        return filterList(treeNodeMap.values(), node -> id.equals(String.valueOf(node.getParentId())));
    }

}
