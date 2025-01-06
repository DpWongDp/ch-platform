package com.sn.platform.module.assets.convert.product;

import cn.hutool.core.collection.CollUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.api.product.dto.ProductCategoryRespDTO;
import com.sn.platform.module.assets.controller.admin.device.vo.DeviceRespVO;
import com.sn.platform.module.assets.controller.admin.product.vo.category.*;
import com.sn.platform.module.assets.controller.admin.product.vo.product.ProductRespVO;
import com.sn.platform.module.assets.convert.device.DeviceConvert;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryTreeDO;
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
 * 产品分类信息 Convert
 *
 * @author lidongming
 */
@Mapper
public interface ProductCategoryConvert {

    ProductCategoryConvert INSTANCE = Mappers.getMapper(ProductCategoryConvert.class);

    ProductCategoryDO convert(ProductCategoryCreateReqVO bean);
    List<ProductCategoryDeviceRespVO> convertDeviceRespList(List<ProductCategoryDO> bean);
    ProductCategoryDO convert(ProductCategoryUpdateReqVO bean);
    ProductCategoryRespDTO convertDTO(ProductCategoryDO bean);

    ProductCategoryRespVO convert(ProductCategoryDO bean);

    List<ProductCategoryRespVO> convertList(List<ProductCategoryDO> list);

    PageResult<ProductCategoryRespVO> convertPage(PageResult<ProductCategoryDO> page);

    List<ProductCategoryExcelVO> convertList02(List<ProductCategoryDO> list);
    List<ProductCategorySimpleRespVO> convertList03(List<ProductCategoryDO> list);

    @Mappings(value = {
            @Mapping(source = "categoryName", target = "label")
    })
    ProductCategoryTreeRespVO convertTreeNode(ProductCategoryTreeDO spaceDO);
    @Mappings(value = {
            @Mapping(source = "categoryName", target = "label")
    })
    ProductCategoryDeviceTreeRespVO convertTreeNodeOnCode(ProductCategoryTreeDO spaceDO);
    List<ProductCategorySimpleTreeRespVO> treeRespVO2SimpleRespVOList(List<ProductCategoryTreeRespVO> list);

    List<ProductCategoryRespDTO> convertListDto(List<ProductCategoryTreeRespVO> list);

    /**
     * 将列表，构建成树
     *
     * @param instanceList 列表
     * @param isProduct 是否带出产品信息
     * @return 树
     */
    default List<ProductCategoryTreeRespVO> buildProductTree(String id, List<ProductCategoryTreeDO> instanceList, boolean isProduct) {
        if (CollUtil.isEmpty(instanceList)) {
            return Collections.emptyList();
        }
        // 移除按钮
//        spaceList.removeIf(menu -> menu.getType().equals(MenuTypeEnum.BUTTON.getType()));
        // 排序，保证空间的有序性
        instanceList.sort(Comparator.comparing(ProductCategoryTreeDO::getSortIndex));

        // 构建菜单树
        // 使用 LinkedHashMap 的原因，是为了排序 。实际也可以用 Stream API ，就是太丑了。
        Map<String, ProductCategoryTreeRespVO> treeNodeMap = new LinkedHashMap<>();
        if (isProduct) {
            instanceList.forEach(instance -> treeNodeMap.put(instance.getId(), ProductCategoryConvert.INSTANCE.convertTreeProductNodeData(instance)));
        }else {
            instanceList.forEach(instance -> treeNodeMap.put(instance.getId(), ProductCategoryConvert.INSTANCE.convertTreeNode(instance)));
        }
        // 处理父子关系
        treeNodeMap.values().stream().filter(node -> !node.getParentId().equals(SpaceIdEnum.ROOT.getId())).forEach(childNode -> {
            // 获得父节点
            ProductCategoryTreeRespVO parentNode = treeNodeMap.get(childNode.getParentId());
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
        if (id != null) {
            return filterList(treeNodeMap.values(), node -> id.equals(node.getParentId()));
        }
        return filterList(treeNodeMap.values(), node -> SpaceIdEnum.ROOT.getId().equals(node.getParentId()));
    }

    default ProductCategoryTreeRespVO convertTreeProductNodeData(ProductCategoryTreeDO tran){
        List<ProductRespVO> productRespVOS = ProductConvert.INSTANCE.convertList(tran.getProductDOList());
        ProductCategoryTreeRespVO re =  ProductCategoryConvert.INSTANCE.convertTreeNode(tran);
        if (productRespVOS==null){
            productRespVOS=new ArrayList<>();
        }
        if (productRespVOS.size()>0) {
            productRespVOS.forEach(productRespVO -> {
                ProductCategoryTreeRespVO te = new ProductCategoryTreeRespVO();
                BeanUtils.copyProperties(productRespVO,te);
                if (re.getChildren() == null) {
                    re.setChildren(new ArrayList<>());
                }
                re.getChildren().add(te);
            });
        }
        return re;
    }

    List<ProductCategoryTreeDO> convertList05(List<ProductCategoryDO> selectList);

    ProductCategoryTreeDO convertCategoryDO(ProductCategoryDO productCategoryDO);
    default ProductCategoryDeviceTreeRespVO convertTreeProductDeviceNodeData(ProductCategoryTreeDO tran){
        List<DeviceRespVO> deviceRespVOS = DeviceConvert.INSTANCE.convertList(tran.getDeviceDOList());
        ProductCategoryDeviceTreeRespVO re =  ProductCategoryConvert.INSTANCE.convertTreeNodeOnCode(tran);
        if (deviceRespVOS==null){
            deviceRespVOS=new ArrayList<>();
        }
        if (deviceRespVOS.size()>0) {
            deviceRespVOS.forEach(deviceRespVO -> {
                ProductCategoryDeviceTreeRespVO te = new ProductCategoryDeviceTreeRespVO();
                deviceRespVO.setLabel(deviceRespVO.getDeviceName());
                BeanUtils.copyProperties(deviceRespVO,te);
                if (re.getChildren() == null) {
                    re.setChildren(new ArrayList<>());
                }
                re.getChildren().add(te);
            });
        }
        return re;
    }
    /**
     * 将列表，构建成树
     *
     * @param instanceList 列表
     * @param isProduct 是否带出产品信息
     * @return 树
     */
    default List<ProductCategoryDeviceTreeRespVO> buildProductTreeOnCode(List<ProductCategoryTreeDO> instanceList, boolean isProduct,String parentId) {
        if (CollUtil.isEmpty(instanceList)) {
            return Collections.emptyList();
        }
        // 移除按钮
//        spaceList.removeIf(menu -> menu.getType().equals(MenuTypeEnum.BUTTON.getType()));
        // 排序，保证空间的有序性
        instanceList.sort(Comparator.comparing(ProductCategoryTreeDO::getSortIndex));

        // 构建菜单树
        // 使用 LinkedHashMap 的原因，是为了排序 。实际也可以用 Stream API ，就是太丑了。
        Map<String, ProductCategoryDeviceTreeRespVO> treeNodeMap = new LinkedHashMap<>();
            instanceList.forEach(instance -> treeNodeMap.put(instance.getId(), ProductCategoryConvert.INSTANCE.convertTreeProductDeviceNodeData(instance)));

        // 处理父子关系
        treeNodeMap.values().stream().filter(node -> !node.getParentId().equals(SpaceIdEnum.ROOT.getId())).forEach(childNode -> {
            if (!Objects.equals(childNode.getId(), parentId)){
                // 获得父节点
                ProductCategoryDeviceTreeRespVO parentNode = treeNodeMap.get(childNode.getParentId());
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
            }

        });
        System.out.println(treeNodeMap);
        // 获得到所有的根节点
        return filterList(treeNodeMap.values(), node -> parentId.equals(node.getParentId()));
    }
}
