package com.sn.platform.module.assets.util;

import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.assets.controller.admin.product.vo.category.ProductCategoryListReqVO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryDO;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceDO;
import com.sn.platform.module.assets.dal.mysql.product.ProductCategoryMapper;
import com.sn.platform.module.assets.dal.mysql.space.SpaceMapper;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.*;
import java.util.stream.Collectors;

/**
 * 空间 -> 设备数量本地缓存
 * SPACE_PARENT_CHILDREN： 表示当前节点与当前节点的子孙节点的关系： pId：childrenIds
 * SPACE_CHILDREN_PARENT：表示当前节点与当前节点所有父节点的关系： id：pIds
 * SPACE_DEVICE_COUNT: 空间 -> 设备数量本地缓存 (key + categoryCode) : MAP( id: deviceCount)
 */
@Component
public class CustomSpaceCache {
    @Autowired
    private SpaceMapper spaceMapper;

    @Autowired
    private RedisUtil redisUtil;

    @Resource
    private ProductCategoryMapper productCategoryMapper;

    private final String SPACE_CHILDREN_PARENT_KEY = "assets:space:children:all:ids:";

    private final String SPACE_DEVICE_COUNT_KEY = "assets:space:device:count:";

    private final String SPACE_PARENT_CHILDREN_KEY = "assets:space:parent:all:ids:";

    private final ConcurrentHashMap<String, String> SPACE_PARENT_CHILDREN = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, String> SPACE_CHILDREN_PARENT = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Map<String, String>> SPACE_DEVICE_COUNT = new ConcurrentHashMap<>();

    @PostConstruct
    public void init() {
        // 获取子父关系
        updateChildParentCache();

        // 获取每个空间的设备数量
        List<SpaceDO> spaceDOS = spaceMapper.selectList();
        int processors = Runtime.getRuntime().availableProcessors();
        ThreadPoolExecutor executor = new ThreadPoolExecutor(processors * 2, processors * 2,
                0, TimeUnit.SECONDS, new ArrayBlockingQueue<>(spaceDOS.size()));
        List<ProductCategoryDO> productCategoryDOS = productCategoryMapper.selectList(new ProductCategoryListReqVO());
        Set<String> categoryCodes = productCategoryDOS.stream().map(ProductCategoryDO::getCategoryCode).collect(Collectors.toSet());
        CountDownLatch countDownLatch = new CountDownLatch(spaceDOS.size());
        for (SpaceDO spaceDO : spaceDOS) {
            executor.execute(() -> {
                try {
                    String id = spaceDO.getId();
                    // 获取父子关系
                    List<Long> allSpaceIdsByParentId = spaceMapper.getAllSpaceIdsByParentId(id);
                    String pChildkey = SPACE_PARENT_CHILDREN_KEY + id;
//                    redisUtil.del(pChildkey);
                    if (allSpaceIdsByParentId.isEmpty()) {
                        return;
                    }
                    String childrenIds = StrUtil.join(",", allSpaceIdsByParentId);
                    if (allSpaceIdsByParentId.size() > 1) {
//                        redisUtil.set(pChildkey, childrenIds);
                        SPACE_PARENT_CHILDREN.put(pChildkey, childrenIds);
                    }

                    // 获取不同品类的空间设备数量，如空间 2挂着不同产品的设备
                    for (Map<String, Object> map : spaceMapper.getDeviceCountBySpaceCategoryList(childrenIds, categoryCodes)) {
                        String code = (String) map.get("code");
                        if (code == null) {
                            continue;
                        }
                        // 产品类型
                        String key = SPACE_DEVICE_COUNT_KEY + code;
                        Long deviceCountBySpaceCategory = (Long) map.getOrDefault("total_devices", 0);
                        // 空间 设备数量
                        Map<String, String> countMap = SPACE_DEVICE_COUNT.getOrDefault(key, new HashMap<>());
                        countMap.put(id, String.valueOf(deviceCountBySpaceCategory));
//                        keyCountMap.put(key, countMap);
                        SPACE_DEVICE_COUNT.put(key, countMap);
                    }
                } finally {
                    countDownLatch.countDown();
                }
            });
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
//        keyCountMap.forEach((k, v) -> {
//            redisUtil.del(k);
//            redisUtil.setCacheMap(k, v);
//        });
        executor.shutdown();
    }


    public void updateRelationCache(String parentId) {
        if (StrUtil.isNotBlank(parentId)) {
//            Map<String, String> cacheMap = redisUtil.getCacheMap(SPACE_PARENT_CHILDREN_KEY);
            for (String id : SPACE_PARENT_CHILDREN.get(parentId).split(",")) {
                List<Long> allSpaceIdsByParentId1 = spaceMapper.getAllSpaceIdsByParentId(id);
                if (allSpaceIdsByParentId1.size() < 2) {
                    return;
                }
                String allSpaceIdsByParentId = StrUtil.join(",", allSpaceIdsByParentId1);
                SPACE_PARENT_CHILDREN.put(parentId, allSpaceIdsByParentId);
//                String key = SPACE_PARENT_CHILDREN_KEY + id;
//                redisUtil.set(key, allSpaceIdsByParentId);

            }
        }
    }


    /**
     * 空间子父关系缓存预热 id ->parentIdsString
     */
    public void updateChildParentCache() {
        Map<String, String> chPIds = spaceMapper.getAllParentIds().stream()
                .collect(Collectors.toMap(
                        m -> m.get("id"),
                        m -> m.get("path"),
                        (existing, replacement) -> replacement)
                );
//        redisUtil.del(SPACE_CHILDREN_PARENT_KEY);
//        redisUtil.setCacheMap(SPACE_CHILDREN_PARENT_KEY, chPIds);
        SPACE_CHILDREN_PARENT.putAll(chPIds);
    }

    public Long getDeviceCount(String spaceId, String productCategoryCode) {
        long count = 0;
        for (String code : productCategoryCode.split(",")) {
            String key = SPACE_DEVICE_COUNT_KEY + code.trim();
//        String s = redisUtil.getCacheMapValue(key, spaceId);
            Map<String, String> countMap = SPACE_DEVICE_COUNT.getOrDefault(key, new HashMap<>());
            String s = countMap.get(spaceId);
            if (StrUtil.isBlank(s)) {
                continue;
            }
            count += Long.parseLong(s);
        }

        return count;
    }

    public void deviceCountChange(String spaceId, String productId, int count) {
        // 需要同时更新父节点的设备数量, 获取父节点
        if (StrUtil.isBlank(productId)) {
            throw new SecurityException("请选择设备的产品！");
        }
        // 更新父节点的数量
        String deviceCategoryCode = spaceMapper.getDeviceCategoryCode(productId);
        if (StrUtil.isBlank(deviceCategoryCode)) {
            return;
        }
//        Map<String, String> childParent = redisUtil.getCacheMap(SPACE_CHILDREN_PARENT_KEY);
        String pIds = SPACE_CHILDREN_PARENT.get(spaceId);
        String key = SPACE_DEVICE_COUNT_KEY + deviceCategoryCode;
        for (String id : pIds.split(",")) {
//            Map<String, String> countMap = redisUtil.getCacheMap(key);
            Map<String, String> countMap = SPACE_DEVICE_COUNT.getOrDefault(key, new HashMap<>());
            long updateCount = Long.parseLong(countMap.getOrDefault(id, "0")) + count;
            updateCount = updateCount >= 0 ? updateCount : 0;
            countMap.put(id, Long.toString(updateCount));
//            redisUtil.setCacheMap(key, countMap);
            SPACE_DEVICE_COUNT.put(key, countMap);
        }
    }

    public void updateDeviceCountByProductId(String productId) {
        if (StrUtil.isBlank(productId)) {
            return;
        }
        String deviceCategoryCode = spaceMapper.getDeviceCategoryCode(productId);
        updateByCode(deviceCategoryCode);
    }

    private void updateByCode(String deviceCategoryCode) {
        if (StrUtil.isBlank(deviceCategoryCode)) {
            throw new SecurityException("产品编码不能为空！");
        }
        Map<String, String> countMap = new HashMap<>();
        List<SpaceDO> spaceDOS = spaceMapper.selectList();
        int processors = Runtime.getRuntime().availableProcessors();
        ThreadPoolExecutor executor = new ThreadPoolExecutor(processors * 2, processors * 2,
                0, TimeUnit.SECONDS, new ArrayBlockingQueue<>(spaceDOS.size()));
        CountDownLatch countDownLatch = new CountDownLatch(spaceDOS.size());
        for (SpaceDO spaceDO : spaceDOS) {
            executor.execute(() -> {
                try {
                    String id = spaceDO.getId();
                    // 获取父子关系
                    String pChildkey = SPACE_PARENT_CHILDREN_KEY + id;
//                String childrenIds = (String) redisUtil.get(pChildkey);
                    String childrenIds = SPACE_PARENT_CHILDREN.get(pChildkey);
                    // 获取不同品类的空间设备数量
                    Integer deviceCountBySpaceCategory = spaceMapper.getDeviceCountBySpaceCategory(childrenIds, deviceCategoryCode);
                    countMap.put(id, Integer.toString(deviceCountBySpaceCategory));
                } finally {
                    countDownLatch.countDown();
                }
            });
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        String key = SPACE_DEVICE_COUNT_KEY + deviceCategoryCode;
//        redisUtil.setCacheMap(key, countMap);
        SPACE_DEVICE_COUNT.put(key, countMap);
        executor.shutdown();
    }

    public void updateDeviceCount(String categoryCode, String newCategoryCode) {
        if (StrUtil.isBlank(categoryCode) && StrUtil.isNotBlank(newCategoryCode)) {
            updateByCode(newCategoryCode);
        }
        String key = SPACE_DEVICE_COUNT_KEY + categoryCode;
//        Map<String, Object> cacheMap = redisUtil.getCacheMap(key);
        Map<String, String> cacheMap = SPACE_DEVICE_COUNT.getOrDefault(key, new HashMap<>());
//        redisUtil.del(key);

        if (StrUtil.isNotBlank(newCategoryCode)) {
//            redisUtil.setCacheMap(SPACE_DEVICE_COUNT_KEY + newCategoryCode, cacheMap);
            SPACE_DEVICE_COUNT.put(SPACE_DEVICE_COUNT_KEY + newCategoryCode, cacheMap);
        }
    }


}
