package com.sn.platform.module.assets.convert.space;

import cn.hutool.core.collection.CollUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.api.space.dto.SpaceRespDTO;
import com.sn.platform.module.assets.controller.admin.space.vo.*;
import com.sn.platform.module.assets.convert.device.DeviceConvert;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceDO;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceDeviceDO;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceTreeDO;
import com.sn.platform.module.assets.enums.space.SpaceIdEnum;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;

import java.util.*;

import static com.sn.platform.framework.common.util.collection.CollectionUtils.filterList;

/**
 * 空间信息 Convert
 *
 * @author lidongming
 */
@Mapper
public interface SpaceConvert {

    SpaceConvert INSTANCE = Mappers.getMapper(SpaceConvert.class);

    SpaceDO convert(SpaceCreateReqVO bean);

    SpaceDO convert(SpaceUpdateReqVO bean);

    SpaceRespVO convert(SpaceDO bean);

    List<SpaceRespVO> convertList(List<SpaceDO> list);

    PageResult<SpaceRespVO> convertPage(PageResult<SpaceDO> page);

    List<SpaceExcelVO> convertList02(List<SpaceDO> list);

    List<SpaceSimpleRespVO> convertList03(List<SpaceTreeDO> list);

    List<SpaceRespDTO> convertList04(List<SpaceTreeRespVO> list);

    SpaceRespDTO convert03(SpaceDO bean);

    List<SpaceTreeRespVO> convert05(List<SpaceTreeDO> list);

    List<SpaceTreeDO> convertListSpaceDO2SpaceTreeDO(List<SpaceDO> list);

    List<SpaceSimpleTreeRespVO> treeRespVO2SimpleRespVOList(List<SpaceTreeRespVO> list);
    @Mappings(value = {
            @Mapping(source = "spaceName", target = "label")
    })
    SpaceTreeRespVO convertTreeNode(SpaceDO spaceDO);

    List<SpaceDeviceDO> convertList05(List<SpaceDO> list);
    @Mappings(value = {
            @Mapping(source = "spaceName", target = "label")
    })
    SpaceTreeRespVO convertTreeDeviceNode(SpaceDeviceDO spaceDO);
    /**
     * 将列表，构建成树
     *
     * @param instanceList 实例列表
     * @return 树
     */
    default List<SpaceTreeRespVO> buildSpaceTree(String id, List<SpaceDO> instanceList) {
        if (CollUtil.isEmpty(instanceList)) {
            return Collections.emptyList();
        }
        // 移除按钮
//        spaceList.removeIf(menu -> menu.getType().equals(MenuTypeEnum.BUTTON.getType()));
        // 排序，保证空间的有序性
        instanceList.sort(Comparator.comparing(SpaceDO::getSort));

        // 构建菜单树
        // 使用 LinkedHashMap 的原因，是为了排序 。实际也可以用 Stream API ，就是太丑了。
        Map<String, SpaceTreeRespVO> treeNodeMap = new LinkedHashMap<>();
        instanceList.forEach(instance -> treeNodeMap.put(instance.getId(), SpaceConvert.INSTANCE.convertTreeNode(instance)));
        // 处理父子关系
        treeNodeMap.values().stream().filter(node -> !node.getParentId().equals(SpaceIdEnum.ROOT.getId())).forEach(childNode -> {
            // 获得父节点
            SpaceTreeRespVO parentNode = treeNodeMap.get(childNode.getParentId());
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
        return filterList(treeNodeMap.values(), node -> id.equals(node.getParentId()));
    }

    /**
     * 将设备列表，构建成树
     *
     * @param instanceList 实例列表
     * @return 树
     */
    default List<SpaceTreeRespVO> buildSpaceDeviceTree(String id, List<SpaceDeviceDO> instanceList) {
        if (CollUtil.isEmpty(instanceList)) {
            return Collections.emptyList();
        }
        // 移除按钮
//        spaceList.removeIf(menu -> menu.getType().equals(MenuTypeEnum.BUTTON.getType()));
        // 排序，保证空间的有序性
        instanceList.sort(Comparator.comparing(SpaceDeviceDO::getSort));

        // 构建菜单树
        // 使用 LinkedHashMap 的原因，是为了排序 。实际也可以用 Stream API ，就是太丑了。
        Map<String, SpaceTreeRespVO> treeNodeMap = new LinkedHashMap<>();
        instanceList.forEach(instance -> treeNodeMap.put(instance.getId(), convertTreeDeviceNodeData(instance)));
        // 处理父子关系
        treeNodeMap.values().stream().filter(node -> !node.getParentId().equals(SpaceIdEnum.ROOT.getId())).forEach(childNode -> {
            // 获得父节点
            SpaceTreeRespVO parentNode = treeNodeMap.get(childNode.getParentId());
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
        return filterList(treeNodeMap.values(), node -> id.equals(node.getParentId()));
    }

    default SpaceTreeRespVO convertTreeDeviceNodeData(SpaceDeviceDO tran){
        List<SpaceDeviceRespVO> spaceDeviceRespVOS = DeviceConvert.INSTANCE.convertVoList(tran.getDeviceDOList());
        SpaceTreeRespVO re =  SpaceConvert.INSTANCE.convertTreeDeviceNode(tran);
        if (spaceDeviceRespVOS.size()>0) {
            spaceDeviceRespVOS.forEach(spaceDeviceRespVO -> {
                SpaceTreeRespVO te = new SpaceTreeRespVO();
                BeanUtils.copyProperties(spaceDeviceRespVO,te);
                if (re.getChildren() == null) {
                    re.setChildren(new ArrayList<>());
                }
                re.getChildren().add(te);
            });
        }
        return re;
    }

    /**
     * 将设备列表，构建成树
     *
     * @param instanceList 实例列表
     * @return 树
     */
    default List<SpaceTreeRespVO> buildSpaceFullDeviceTree(Long id, List<SpaceDeviceDO> instanceList) {
        if (CollUtil.isEmpty(instanceList)) {
            return Collections.emptyList();
        }
        // 移除按钮
//        spaceList.removeIf(menu -> menu.getType().equals(MenuTypeEnum.BUTTON.getType()));
        // 排序，保证空间的有序性
        instanceList.sort(Comparator.comparing(SpaceDeviceDO::getSort));

        // 构建菜单树
        // 使用 LinkedHashMap 的原因，是为了排序 。实际也可以用 Stream API ，就是太丑了。
        Map<String, SpaceTreeRespVO> treeNodeMap = new LinkedHashMap<>();
        instanceList.forEach(instance -> treeNodeMap.put(instance.getId(), convertTreeDeviceNodeData(instance)));
        // 处理父子关系
        treeNodeMap.values().stream().filter(node -> !node.getParentId().equals(SpaceIdEnum.ROOT.getId())).forEach(childNode -> {
            // 获得父节点
            SpaceTreeRespVO parentNode = treeNodeMap.get(childNode.getParentId());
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
//            if (childNode.getChildren() != null && childNode.getChildren().size() > 0) {
//                if (StringUtil.isNotBlank(childNode.getChildren().get(0).getDeviceName())) {
//                    parentNode.getChildren().add(childNode);
//                }
//            }
        });
        // 获得到所有的根节点
        return filterList(treeNodeMap.values(), node -> id.equals(node.getParentId()));
    }
}
