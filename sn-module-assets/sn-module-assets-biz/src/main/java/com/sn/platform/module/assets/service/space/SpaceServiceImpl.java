package com.sn.platform.module.assets.service.space;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.google.common.collect.Lists;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.controller.admin.space.vo.*;
import com.sn.platform.module.assets.convert.space.SpaceConvert;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductDO;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceDO;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceDeviceDO;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceTreeDO;
import com.sn.platform.module.assets.dal.mysql.space.SpaceMapper;
import com.sn.platform.module.assets.service.device.DeviceService;
import com.sn.platform.module.assets.service.product.ProductCategoryService;
import com.sn.platform.module.assets.service.product.ProductService;
import com.sn.platform.module.assets.util.CustomSpaceCache;
import jakarta.annotation.Resource;
import org.apache.commons.collections4.SetUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.framework.common.util.collection.CollectionUtils.convertSet;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.SPACE_NOT_EXISTS;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.SPACE_REPEAT;
import static com.sn.platform.module.assets.enums.space.SpaceIdEnum.ROOT;

/**
 * 空间信息 Service 实现类
 *
 * @author lidongming
 */
@Service
@Validated
public class SpaceServiceImpl implements SpaceService {

    @Resource
    private SpaceMapper spaceMapper;

    @Resource
    private CustomSpaceCache customSpaceCache;

    @Resource
    private ProductService productService;
    @Resource
    private DeviceService deviceService;
    @Autowired
    private ProductCategoryService productCategoryService;
    @Autowired
    private ResourceLoader resourceLoader;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String createSpace(SpaceCreateReqVO createReqVO) {
        // 插入
        SpaceDO space = SpaceConvert.INSTANCE.convert(createReqVO);
        // 校验空间编号是否重复
        validateSpaceRepeat(space);
        spaceMapper.insert(space);
        // 更新父子关系缓存
        customSpaceCache.updateChildParentCache();
        customSpaceCache.updateRelationCache(space.getParentId());
        // 返回
        return space.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSpace(SpaceUpdateReqVO updateReqVO) {
        // 校验存在
        SpaceDO spaceDO = validateSpaceExists(updateReqVO.getId());

        Set<String> childSpaceList = getChildSpaceList(updateReqVO.getId())
                .stream().map(SpaceDO::getId).collect(Collectors.toSet());
        childSpaceList.add(updateReqVO.getId());
        if(StrUtil.isNotBlank(updateReqVO.getParentId()) && childSpaceList.contains(updateReqVO.getParentId())){
            throw exception("上级区域不能是自己和自己子级，请重新选择");
        }
        // 更新
        SpaceDO updateObj = SpaceConvert.INSTANCE.convert(updateReqVO);
        // 校验空间编号是否重复
        validateSpaceRepeat(updateObj);
        spaceMapper.updateById(updateObj);

        // 修改了父节点
        if (!Objects.equals(spaceDO.getParentId(), updateObj.getParentId())){
            customSpaceCache.updateChildParentCache();
            customSpaceCache.updateRelationCache(spaceDO.getParentId());
            customSpaceCache.updateRelationCache(updateObj.getParentId());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteSpace(String id) {
        // 1.校验存在
        SpaceDO space = validateSpaceExists(id);

        // 2.逻辑删除时，给space_code添加删除标记和时间戳，避免唯一约束冲突
        String deletedSpaceCode = space.getSpaceCode() + "_deleted_" + System.currentTimeMillis();

        // 3.修改space_code
        SpaceDO updateDO = new SpaceDO();
        updateDO.setId(id);
        updateDO.setSpaceCode(deletedSpaceCode);
        spaceMapper.updateById(updateDO);
        // 4删除
        spaceMapper.deleteById(id);

        customSpaceCache.updateChildParentCache();
        customSpaceCache.updateRelationCache(space.getParentId());
    }

    private SpaceDO validateSpaceExists(String id) {
        SpaceDO spaceDO = spaceMapper.selectById(id);
        if (spaceDO == null) {
            throw exception(SPACE_NOT_EXISTS);
        }
        return spaceDO;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteBatchSpace(Set<String> ids) {
        // 校验存在
        List<SpaceDO> spaceDOS = validateSpaceExists(ids);
        // 删除
        spaceMapper.deleteBatchIds(ids);

        customSpaceCache.updateChildParentCache();
        spaceDOS.stream().map(SpaceDO::getParentId)
                .collect(Collectors.toSet())
                .forEach(s -> customSpaceCache.updateRelationCache(s));
    }

    private List<SpaceDO> validateSpaceExists(Set<String> ids) {
        List<SpaceDO> spaceDOS = spaceMapper
                .selectList(SpaceDO::getId, ids);
        Set<String> idResult = spaceDOS
                .stream()
                .map(SpaceDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    SPACE_NOT_EXISTS.getCode(),
                    SPACE_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return spaceDOS;
    }

    @Override
    public SpaceDO getSpace(String id) {
        return spaceMapper.selectById(id);
    }

    @Override
    public SpaceDO getSpaceByCode(String code) {
        return spaceMapper.selectOne(
                Wrappers.<SpaceDO>lambdaQuery()
                        .eq(SpaceDO::getSpaceCode, code)
        );
    }

    @Override
    public List<SpaceDO> getSpaceList(Collection<Long> ids) {
        return spaceMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<SpaceDO> getSpacePage(SpacePageReqVO pageReqVO) {
        return spaceMapper.selectPage(pageReqVO);
    }

    @Override
    public List<SpaceDO> getSpaceList(SpaceExportReqVO exportReqVO) {
        return spaceMapper.selectList(exportReqVO);
    }

    @Override
    public List<SpaceDO> getSpaceList(String id) {
        if(ObjectUtil.isNull(id)){
            id = ROOT.getId();
        }
        return this.getChildSpaceList(id);
    }

    @Override
    public List<SpaceDO> getSpaceList(String id, String categoryCode) {
        if (ObjectUtil.isNull(id)) {
            id = ROOT.getId();
        }
        List<SpaceDO> children = new LinkedList<>();
        // 遍历每一层
        Collection<String> parentIds = Collections.singleton(id);
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            if (CollUtil.isEmpty(parentIds)) {
                break;
            }
            // 查询当前层，所有的子项
            List<SpaceDO> spaces = spaceMapper.selectListByParentId(parentIds);
            // 1. 如果没有子项，则结束遍历
            if (CollUtil.isEmpty(spaces)) {
                break;
            }
            // 过滤没有设备的区域
            List<SpaceDO> spaceDOS = spaces.stream().filter(u -> {
                        Long deviceCount = customSpaceCache.getDeviceCount(u.getId(), categoryCode);
                        return deviceCount != null && deviceCount > 0;
                    }).toList();
            // 跟节点都没有设备
            if (i == 0 && spaceDOS.isEmpty()) {
                return spaces;
            }
            // 2. 如果有子项，继续遍历
            children.addAll(spaceDOS);
            parentIds = convertSet(spaceDOS, SpaceDO::getId);
        }
        return children;
    }

    @Override
    public List<SpaceDO> getChildSpaceList(String id) {
        List<SpaceDO> children = new LinkedList<>();
        // 遍历每一层
        Collection<String> parentIds = Collections.singleton(id);
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            // 查询当前层，所有的子项
            List<SpaceDO> spaces = spaceMapper.selectListByParentId(parentIds);
            // 1. 如果没有子项，则结束遍历
            if (CollUtil.isEmpty(spaces)) {
                break;
            }
            // 2. 如果有子项，继续遍历
            children.addAll(spaces);
            parentIds = convertSet(spaces, SpaceDO::getId);
        }
        return children;
    }

    @Override
    public List<SpaceDeviceDO> getSpaceDeviceTree(String id,String productCategoryCode) {
        if(ObjectUtil.isNull(id)){
            id = ROOT.getId();
        }
        return this.getChildSpaceDeviceList(id, productCategoryCode);
    }

    @Override
    public List<SpaceDO> getSpaceListWithDevice(String spaceId, String productCode, String categoryCode) {
        // 1. 处理根节点
        if (ObjectUtil.isNull(spaceId)) {
            spaceId = "0"; // 根据表中 parent_id 根节点值为 '0' 的约定
        }

        // 2. 递归获取当前空间下所有子空间（包含自身）
        List<SpaceDO> allSpaces = new ArrayList<>();
        SpaceDO currentSpace = spaceMapper.selectById(spaceId);
        if (currentSpace != null) {
            allSpaces.add(currentSpace);
            allSpaces.addAll(getChildSpaceList(spaceId)); // 包含所有子孙空间
        }

        // 3. 根据条件查询设备列表
        List<DeviceDO> deviceList;
        if (StrUtil.isNotBlank(productCode)) {
            deviceList = deviceService.getDeviceListByProductCode(productCode);
        } else {
            deviceList = deviceService.getDeviceListByCategoryCode(categoryCode);
        }

        // 4. 收集需要保留的空间ID（设备所在空间及其祖先）
        Set<String> requiredSpaceIds = new HashSet<>();
        for (DeviceDO device : deviceList) {
            String deviceSpaceId = device.getSpaceId();
            collectAncestorSpaceIds(deviceSpaceId, requiredSpaceIds, allSpaces);
        }

        // 5. 过滤出需要保留的空间（包括父路径）
        List<SpaceDO> filteredSpaces = allSpaces.stream()
                .filter(space -> requiredSpaceIds.contains(space.getId()))
                .collect(Collectors.toList());

        // 6. 按原始层级关系构建树形列表（平铺结构，通过 parentId 隐含层级）
        return filteredSpaces;
    }

    // 辅助方法：递归收集设备空间及其父空间ID
    private void collectAncestorSpaceIds(String spaceId, Set<String> requiredSpaceIds, List<SpaceDO> allSpaces) {
        if (StrUtil.isBlank(spaceId) || requiredSpaceIds.contains(spaceId)) {
            return;
        }

        // 在本地缓存的空间列表中查找
        Optional<SpaceDO> currentSpaceOpt = allSpaces.stream()
                .filter(s -> s.getId().equals(spaceId))
                .findFirst();

        if (currentSpaceOpt.isPresent()) {
            requiredSpaceIds.add(spaceId);
            // 递归处理父空间
            collectAncestorSpaceIds(currentSpaceOpt.get().getParentId(), requiredSpaceIds, allSpaces);
        }
    }

    /**
     * 根据上级Id向下递归生成树结构
     * @param parentId 上级目录ID
     * @param list 所有数据
     * @return List
     * */
    private List<SpaceTreeDO> getTreeTable(Long parentId, List<SpaceDO> list) {
        List<SpaceTreeDO> spaceTreeDOS = SpaceConvert.INSTANCE.convertListSpaceDO2SpaceTreeDO(list);
        List<SpaceTreeDO> childrens = Lists.newArrayList();
        for(SpaceTreeDO spaceTree : spaceTreeDOS){
            if( ObjectUtil.isNotNull(spaceTree.getParentId())
                    && parentId.equals(spaceTree.getParentId())){
                spaceTree.setNode(getTreeTable(spaceTree.getId(), list));
                childrens.add(spaceTree);
            }
        }
        return childrens;
    }

    @Override
    public List<SpaceDeviceDO> getChildSpaceDeviceList(String id, String productCategoryCode) {
        List<SpaceDeviceDO> children = new LinkedList<>();
        // 遍历每一层
        Collection<String> parentIds = Collections.singleton(id);
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            // 查询当前层，所有的子项
            List<SpaceDeviceDO> spaces = spaceMapper.selectSpaceDeviceListByParentId(parentIds);
            // 1. 如果没有子项，则结束遍历
            if (CollUtil.isEmpty(spaces)) {
                break;
            }
            for (SpaceDeviceDO space : spaces) {
                List<DeviceDO> deviceDOList = deviceService.getDeviceList(space.getId(), productCategoryCode, null);
                space.setDeviceDOList(deviceDOList);
            }
            // 2. 如果有子项，继续遍历
            children.addAll(spaces);
            parentIds = convertSet(spaces, SpaceDeviceDO::getId);
        }
        return children;
    }

    @Override
    public List<SpaceDO> getAllSpaceList(SpaceExportReqVO query) {
        return spaceMapper.selectList(query);
    }

    /**
     * 校验空间编号是否重复
     * @param spaceDO
     */
    private void validateSpaceRepeat(SpaceDO spaceDO) {
        Long tenantId = spaceDO.getTenantId();
        if (tenantId == null) {
            tenantId = TenantContextHolder.getTenantId(); // 获取当前租户ID
        }

        boolean exists = spaceMapper.exists(new LambdaQueryWrapperX<SpaceDO>()
                .eq(SpaceDO::getTenantId, tenantId)
                .eq(SpaceDO::getSpaceCode, spaceDO.getSpaceCode())
                .eq(SpaceDO::getDeleted, false)  // 只检查未删除的记录
                .ne(spaceDO.getId() != null, SpaceDO::getId, spaceDO.getId())); // 更新时排除自身

        if (exists) {
            throw exception(SPACE_REPEAT);
        }
    }
    @Override
    public List<SpaceDeviceDO> getSpaceFullDeviceTree(String spaceId, String productCategoryCode) {
        if(ObjectUtil.isNull(spaceId)){
            spaceId = ROOT.getId();
        }
        return this.getChildSpaceFullDeviceList(spaceId, productCategoryCode);
    }

    @Override
    public List<SpaceDeviceDO> getChildSpaceFullDeviceList(String spaceId, String productCategoryCode) {
        List<SpaceDeviceDO> children = new LinkedList<>();
        return dealData(spaceId, productCategoryCode,children, 0);
    }

    @Override
    public List<SpaceTreeRespVO> getFullTreeDevice(Long id, String categoryCode) {
        // 1. 查询所有空间
        List<SpaceDO> spaces = spaceMapper.selectList();

        // 2. 查询所有产品类别，获取匹配 categoryCode 的类别 ID
        List<String> matchingCategoryIds = new ArrayList<>();
        if (categoryCode != null && !categoryCode.isEmpty()) {
            LambdaQueryWrapper<ProductCategoryDO> categoryWrapper = new LambdaQueryWrapper<>();
            categoryWrapper.eq(ProductCategoryDO::getCategoryCode, categoryCode);
            List<ProductCategoryDO> matchingCategories = productCategoryService.getBaseMapper().selectList(categoryWrapper);
            matchingCategoryIds = matchingCategories.stream()
                    .map(ProductCategoryDO::getId)
                    .map(String::valueOf)
                    .collect(Collectors.toList());
        }

        // 3. 查询符合条件的产品
        List<String> matchingProductIds = new ArrayList<>();
        if (!matchingCategoryIds.isEmpty()) {
            LambdaQueryWrapperX<ProductDO> productWrapper = new LambdaQueryWrapperX<>();
            productWrapper.in(ProductDO::getClassifiedId, matchingCategoryIds);
            List<ProductDO> matchingProducts = productService.getBaseMapper().selectList(productWrapper);
            matchingProductIds = matchingProducts.stream()
                    .map(ProductDO::getId)
                    .collect(Collectors.toList());
        }

        // 4. 查询设备，并按 productId 筛选
        LambdaQueryWrapper<DeviceDO> deviceWrapper = new LambdaQueryWrapper<>();
        if (!matchingProductIds.isEmpty()) {
            deviceWrapper.in(DeviceDO::getProductId, matchingProductIds);
        }
        List<DeviceDO> devices = deviceService.getBaseMapper().selectList(deviceWrapper);

        // 按 spaceId 分组设备
        Map<String, List<DeviceDO>> deviceMap = devices.stream()
                .filter(device -> device.getSpaceId() != null)
                .collect(Collectors.groupingBy(DeviceDO::getSpaceId));

        // 5. 构建空间树
        Map<String, SpaceTreeRespVO> nodeMap = spaces.stream()
                .map(space -> {
                    SpaceTreeRespVO respVO = new SpaceTreeRespVO();
                    BeanUtils.copyProperties(space, respVO);
                    respVO.setLabel(space.getSpaceName());
                    return respVO;
                })
                .collect(Collectors.toMap(SpaceTreeRespVO::getId, node -> node));

        List<SpaceTreeRespVO> rootNodes = new ArrayList<>();
        for (SpaceTreeRespVO node : nodeMap.values()) {
            if ("0".equals(node.getParentId())) {
                rootNodes.add(node);
            } else {
                SpaceTreeRespVO parent = nodeMap.get(node.getParentId());
                if (parent != null) {
                    if (parent.getChildren() == null) {
                        parent.setChildren(new LinkedList<>());
                    }
                    parent.getChildren().add(node);
                }
            }
        }

        // 6. 挂载设备到空间节点
        nodeMap.values().forEach(node -> {
            List<DeviceDO> nodeDevices = deviceMap.get(node.getId());
            if (nodeDevices != null) {
                List<SpaceTreeRespVO> deviceList = nodeDevices.stream().map(dev -> {
                            SpaceTreeRespVO spaceTreeRespVO = new SpaceTreeRespVO();
                            BeanUtils.copyProperties(dev, spaceTreeRespVO);
                            spaceTreeRespVO.setThirdId(dev.getThirdId());
                            spaceTreeRespVO.setLabel(dev.getDeviceName());
                            return spaceTreeRespVO;
                        })
                        .toList();
                if (node.getChildren() != null) {
                    node.getChildren().addAll(deviceList);
                } else {
                    node.setChildren(deviceList);
                }
            }
        });

        // 7. 格式化将所有区域没有挂设备的进行去除
        this.delNullNode(rootNodes);

        // 8. 排序
        this.sortNode(rootNodes);

        return rootNodes;
    }

    /**
     * 重新排序
     * @param rootNodes 排序节点
     */
    private void sortNode(List<SpaceTreeRespVO> rootNodes){
        for (SpaceTreeRespVO next : rootNodes) {
            if (StrUtil.isBlank(next.getDeviceCode())) {
                // 区域节点,有节点说明是区域节点
                if (next.getChildren() != null && !next.getChildren().isEmpty()) {
                    rootNodes.sort((s1, s2) -> {
                        Integer sort1 = Optional.ofNullable(s1.getSort()).orElse(999);
                        Integer sort2 = Optional.ofNullable(s2.getSort()).orElse(999);
                        return sort1.compareTo(sort2);
                    });
                    // 有子节点往下遍历
                    this.sortNode(next.getChildren());
                }
            } else {
                // 设备节点,直接退出，因为不会继续排序
                break;
            }
        }
    }

    /**
     * 格式化将所有区域没有挂设备的进行去除
     * @param rootNodes 所有节点列表
     */
    private void delNullNode(List<SpaceTreeRespVO> rootNodes){
        Iterator<SpaceTreeRespVO> rootIterator = rootNodes.iterator();
        while (rootIterator.hasNext()) {
            SpaceTreeRespVO next = rootIterator.next();
            if(StrUtil.isBlank(next.getDeviceCode())){
                // 区域节点,如果没有任何子节点说明是空的则直接删除
                if(next.getChildren() == null || next.getChildren().isEmpty()){
                    rootIterator.remove();
                }else {
                    // 有子节点往下遍历
                    this.delNullNode(next.getChildren());
                }
            }else {
                // 设备节点,直接退出，因为不会在往下挂
                break;
            }
        }
    }

    /**
     * 根据空间ID获取节点及子节点信息
     *
     * @param spaceId   空间ID
     * @param rootNodes 根节点列表
     * @return 指定节点的完整信息
     */
    public SpaceTreeRespVO getSpaceAndDevices(Long spaceId, List<SpaceTreeRespVO> rootNodes) {
        for (SpaceTreeRespVO node : rootNodes) {
            SpaceTreeRespVO result = findNodeById(spaceId, node);
            if (result != null) {
                return result;
            }
        }
        return null;
    }

    private SpaceTreeRespVO findNodeById(Long spaceId, SpaceTreeRespVO currentNode) {
        if (currentNode.getId().equals(spaceId)) {
            return currentNode;
        }
        for (SpaceTreeRespVO child : currentNode.getChildren()) {
            SpaceTreeRespVO result = findNodeById(spaceId, child);
            if (result != null) {
                return result;
            }
        }
        return null;
    }

    private List<SpaceDeviceDO>  dealData(String spaceId, String productCategoryCode, List<SpaceDeviceDO> children, int countChange) {
        Collection<String> parentIds = Collections.singleton(spaceId);
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            // 查询当前层，所有的子项
            List<SpaceDeviceDO> spaces = new ArrayList<>();
            if (children.size() > 0 && parentIds.size() == 1 && parentIds.contains(spaceId)) {
                Collection<String> finalParentIds = parentIds;
                spaces = children.stream().filter(a-> finalParentIds.contains(a.getParentId())).collect(Collectors.toList());
            }else {
                spaces =  spaceMapper.selectSpaceDeviceListByParentId(parentIds);
            }
            if (countChange > 3) {
                break;
            }
            // 1. 如果没有子项，则结束遍历
            if (CollUtil.isEmpty(spaces) || (parentIds.size() == 1 && parentIds.contains(spaceId)) && children.size() > 0 && countChange < 3) {
                //查询所有下一级子节点地点
                List<SpaceDO> spaceDOS = spaceMapper.selectList(SpaceDO::getId, children.stream().map(SpaceDeviceDO::getId).collect(Collectors.toList()));
                int count = 0;
                for (SpaceDO parentId : spaceDOS) {
                    //查询特定位置与产品下的所有设备
                    List<DeviceDO> deviceDOList = deviceService.getDeviceList(parentId.getId(), productCategoryCode, null);
                    //查询地点下所有设备
                    List<SpaceDeviceDO> spaceDeviceDOS = children.stream().filter(a-> parentId.getId().equals(a.getParentId())).collect(Collectors.toList());
                    //当前节点子节点无设备统计
                    if (deviceDOList.size() == 0 && spaceDeviceDOS.size() == 0) {
                        children = children.stream().filter(a-> !parentId.getId().equals(a.getId())).collect(Collectors.toList());
                        count ++;
                    }
                }
                //无空设备子节点返回
                if (count == 0) {
                    return children;
                }else {
                    countChange = countChange+1;
                    //继续
                    dealData(spaceId, productCategoryCode, children, countChange);
                }
            }
            //添加非空子节点
            List<SpaceDeviceDO> spacesFull = new ArrayList<>();
            for (SpaceDeviceDO space : spaces) {
                List<DeviceDO> deviceDOList = deviceService.getDeviceList(space.getId(), productCategoryCode, null);
                space.setDeviceDOList(deviceDOList);
                List<SpaceDeviceDO> spaceTe = spaceMapper.selectSpaceDeviceListByParentId(Collections.singleton(space.getId()));
                if (CollUtil.isEmpty(spaceTe) && deviceDOList.size() > 0) {
                    spacesFull.add(space);
                }
                if (!CollUtil.isEmpty(spaceTe)) {
                    spacesFull.add(space);
                }
            }
            // 2. 如果有子项，继续遍历
            children.addAll(spacesFull);
            parentIds = convertSet(spacesFull, SpaceDeviceDO::getId);
        }
        return children;
    }

    @Override
    public List<SpaceDO> getSpaceByParentId(String parentId) {
        List<String> parentIdList = new ArrayList<>();
        parentIdList.add(parentId);
        return spaceMapper.selectListByParentId(parentIdList);
    }

    @Override
    public Map<String, Object> getDeviceCountByParentSpaceId(String parentId) {
        return spaceMapper.getDeviceCountByParentSpaceId(parentId);
    }
}
