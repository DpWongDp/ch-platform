package com.sn.platform.module.building.convert;

import com.sn.platform.module.assets.enums.space.SpaceIdEnum;
import com.sn.platform.module.building.controller.admin.storeconfig.vo.StoreConfigTreeRespVO;
import com.sn.platform.module.building.dal.dataobject.storeconfig.StoreConfigDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 空间信息 Convert
 *
 * @author lidongming
 */
@Mapper
public interface StoreConvert {

    StoreConvert INSTANCE = Mappers.getMapper(StoreConvert.class);

    Logger logger = LoggerFactory.getLogger(StoreConvert.class);

    StoreConfigTreeRespVO convertTreeNode(StoreConfigDO spaceDO);

    /**
     * 将 StoreConfigDO 列表构建成树形结构。
     *
     * @param rootId       根节点的 ID
     * @param storeConfigs StoreConfigDO 列表
     * @return 树形结构的 StoreConfigTreeRespVO 列表
     */
    default List<StoreConfigTreeRespVO> buildSpaceTree(String rootId, List<StoreConfigDO> storeConfigs) {
        if (CollectionUtils.isEmpty(storeConfigs)) {
            return Collections.emptyList();
        }

        // 将 StoreConfigDO 转换为 StoreConfigTreeRespVO 并存入 Map
        Map<Long, StoreConfigTreeRespVO> nodeMap = storeConfigs.stream()
                .collect(Collectors.toMap(StoreConfigDO::getId, StoreConvert.INSTANCE::convertTreeNode, (existing, replacement) -> existing, LinkedHashMap::new));

        // 构建父子关系
        storeConfigs.forEach(config -> {
            Long parentId = config.getParentId();
            if (!Objects.equals(String.valueOf(parentId), SpaceIdEnum.ROOT.getId())) {
                StoreConfigTreeRespVO parentNode = nodeMap.get(parentId);
                if (parentNode != null) {
                    parentNode.addChild(nodeMap.get(config.getId()));
                } else {
                    logger.error("[buildTree][StoreConfigDO(id={}) 找不到父节点(parentId={})]", config.getId(), parentId);
                }
            }
        });

        // 过滤根节点
        return nodeMap.values().stream()
                .filter(node -> Objects.equals(node.getParentId(), Long.parseLong(rootId)))
                .collect(Collectors.toList());
    }

}
