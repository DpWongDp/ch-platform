package com.sn.platform.module.assets.service.space;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.google.common.collect.Lists;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.space.vo.SpaceCreateReqVO;
import com.sn.platform.module.assets.controller.admin.space.vo.SpaceExportReqVO;
import com.sn.platform.module.assets.controller.admin.space.vo.SpacePageReqVO;
import com.sn.platform.module.assets.controller.admin.space.vo.SpaceUpdateReqVO;
import com.sn.platform.module.assets.convert.space.SpaceConvert;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceDO;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceDeviceDO;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceTreeDO;
import com.sn.platform.module.assets.dal.mysql.space.SpaceMapper;
import com.sn.platform.module.assets.enums.space.SpaceIdEnum;
import com.sn.platform.module.assets.service.device.DeviceService;
import com.sn.platform.module.assets.service.product.ProductService;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.framework.common.util.collection.CollectionUtils.convertSet;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.SPACE_NOT_EXISTS;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.SPACE_REPEAT;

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
    private ProductService productService;
    @Resource
    private DeviceService deviceService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createSpace(SpaceCreateReqVO createReqVO) {
        // 插入
        SpaceDO space = SpaceConvert.INSTANCE.convert(createReqVO);
        validateSpaceRepeat(space);
        spaceMapper.insert(space);
        // 返回
        return space.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSpace(SpaceUpdateReqVO updateReqVO) {
        // 校验存在
        validateSpaceExists(updateReqVO.getId());
        // 更新
        SpaceDO updateObj = SpaceConvert.INSTANCE.convert(updateReqVO);
        validateSpaceRepeat(updateObj);
        spaceMapper.updateById(updateObj);
    }

    @Override
    public void deleteSpace(Long id) {
        // 校验存在
        validateSpaceExists(id);
        // 删除
        spaceMapper.deleteById(id);
    }

    private void validateSpaceExists(Long id) {
        if (spaceMapper.selectById(id) == null) {
            throw exception(SPACE_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchSpace(Set<Long> ids) {
        // 校验存在
        validateSpaceExists(ids);
        // 删除
        spaceMapper.deleteBatchIds(ids);
    }

    private void validateSpaceExists(Set<Long> ids) {
        Set<Long> idResult = spaceMapper
            .selectList(SpaceDO::getId, ids)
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
    }

    @Override
    public SpaceDO getSpace(Long id) {
        return spaceMapper.selectById(id);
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
    public List<SpaceDO> getSpaceList(Long id) {
        if(ObjectUtil.isNull(id)){
            id = SpaceIdEnum.ROOT.getId();
        }
        return this.getChildSpaceList(id);
    }

    @Override
    public List<SpaceDO> getChildSpaceList(Long id) {
        List<SpaceDO> children = new LinkedList<>();
        // 遍历每一层
        Collection<Long> parentIds = Collections.singleton(id);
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
    public List<SpaceDeviceDO> getSpaceDeviceTree(Long id,String productCategoryCode) {
        if(ObjectUtil.isNull(id)){
            id = SpaceIdEnum.ROOT.getId();
        }
        return this.getChildSpaceDeviceList(id, productCategoryCode);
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
    public List<SpaceDeviceDO> getChildSpaceDeviceList(Long id, String productCategoryCode) {
        List<SpaceDeviceDO> children = new LinkedList<>();
        // 遍历每一层
        Collection<Long> parentIds = Collections.singleton(id);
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

    private void validateSpaceRepeat(SpaceDO spaceDO) {
        List<SpaceDO> spaceDOS = spaceMapper.selectList(new LambdaQueryWrapperX<SpaceDO>()
                .eqIfPresent(SpaceDO::getSpaceCode, spaceDO.getSpaceCode()));
        if (spaceDOS.size() > 0) {
            Optional<SpaceDO> any = spaceDOS.stream().filter(a -> !a.getId().equals(spaceDO.getId())).findAny();
            if (any.isPresent()) {
                throw exception(SPACE_REPEAT);
            }
        }
    }
    @Override
    public List<SpaceDeviceDO> getSpaceFullDeviceTree(Long id,String productCategoryCode) {
        if(ObjectUtil.isNull(id)){
            id = SpaceIdEnum.ROOT.getId();
        }
        return this.getChildSpaceFullDeviceList(id, productCategoryCode);
    }

    @Override
    public List<SpaceDeviceDO> getChildSpaceFullDeviceList(Long id, String productCategoryCode) {
        List<SpaceDeviceDO> children = new LinkedList<>();
        return dealData(id, productCategoryCode,children, 0);
    }

    private List<SpaceDeviceDO>  dealData(Long id, String productCategoryCode, List<SpaceDeviceDO> children, int countChange) {
        Collection<Long> parentIds = Collections.singleton(id);
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            // 查询当前层，所有的子项
            List<SpaceDeviceDO> spaces = new ArrayList<>();
            if (children.size() > 0 && parentIds.size() == 1 && parentIds.contains(id)) {
                Collection<Long> finalParentIds = parentIds;
                spaces = children.stream().filter(a-> finalParentIds.contains(a.getParentId())).collect(Collectors.toList());
            }else {
                spaces =  spaceMapper.selectSpaceDeviceListByParentId(parentIds);
            }
            if (countChange > 3) {
                break;
            }
            // 1. 如果没有子项，则结束遍历
            if (CollUtil.isEmpty(spaces) || (parentIds.size() == 1 && parentIds.contains(id)) && children.size() > 0 && countChange < 3) {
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
                    dealData(id, productCategoryCode, children, countChange);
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
}
