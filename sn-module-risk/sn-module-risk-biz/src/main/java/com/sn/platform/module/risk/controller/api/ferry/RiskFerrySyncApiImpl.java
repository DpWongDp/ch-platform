package com.sn.platform.module.risk.controller.api.ferry;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.utils.OrmCacheUtils;
import com.sn.platform.module.ferry.enums.datasync.ActionEnum;
import com.sn.platform.module.ferry.enums.ferry.NetworkModeConstants;
import com.sn.platform.module.risk.api.ferry.RiskFerrySyncApi;
import com.sn.platform.module.risk.api.ferry.dto.RiskFerrySyncDTO;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.Nullable;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.module.risk.enums.ErrorCodeConstants.*;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.NONSUPPORT_OPERATE_RECORD;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.UNKNOWN_ORM_ENTITY_CLASS;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.UNKNOWN_ORM_MAPPER_CLASS;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.UNKNOWN_ORM_TABLE_NAME;
import static com.sn.platform.module.system.enums.ErrorCodeConstants.UNKNOWN_ORM_CACHE;

/**
 * @author laona
 * @since 2024/1/31
 */
@RestController
@Validated
@Slf4j
public class RiskFerrySyncApiImpl implements RiskFerrySyncApi {
    
    @Value("${network.mode}")
    private String networkMode;
    @Resource
    private RedisTemplate<String, Byte> redisTemplate;
    
    @Nullable
    private static <T extends BaseMapperX<Object>> CommonResult<Boolean> handleDataForWAN(
            RiskFerrySyncDTO riskFerrySyncDTO,
            String action,
            Class<?> entityClazz,
            T baseMapper,
            CommonResult<Boolean> result
    ) {
        // 判断数据是否存在
        // 根据类型 insert/update/delete 进行数据操作
        if (ActionEnum.insert.toString().equals(action)) {
            if (log.isDebugEnabled()) {
                log.info("插入操作: [{}]", riskFerrySyncDTO.getContent());
            }
            Object entity = JSONUtil.toBean(riskFerrySyncDTO.getContent(), entityClazz);
            // 外网。先进行插入，失败后进行更新，再次失败则抛出异常
            try {
                baseMapper.insert(entity);
            } catch (Exception e) {
                log.error("[handleDataForWAN#insert] 失败，进行更新动作: [{}], [{}]",
                        JSONUtil.toJsonStr(entity), e.getLocalizedMessage());
                if (ObjectUtil.isNull(entity)) {
                    entity = JSONUtil.toBean(riskFerrySyncDTO.getContent(), entityClazz);
                    try {
                        baseMapper.updateById(entity);
                        if (log.isDebugEnabled()) {
                            log.info("数据存在，已经进行数据更新: [{}]", JSONUtil.toJsonStr(entity));
                        }
                    } catch (Exception ex) {
                        log.error("[handleDataForWAN#insert] 后 updateById 失败: [{}], [{}]",
                                JSONUtil.toJsonStr(entity), ex.getLocalizedMessage(), ex);
                        return CommonResult.error(NONSUPPORT_OPERATE_RECORD);
                    }
                }
            }
        } else if (ActionEnum.update.toString().equals(action)) {
            try {
                // 直接更新。不用管
                Object entity = JSONUtil.toBean(riskFerrySyncDTO.getContent(), entityClazz);
                baseMapper.saveOrUpdateBatch(Collections.singleton(entity));
            } catch (Exception e) {
                log.error("发生异常：[{}]", e.getLocalizedMessage());
                return CommonResult.error(NONSUPPORT_OPERATE_RECORD);
            }
        } else if (ActionEnum.delete.toString().equals(action)) {
            // 外网，直接删除。
            baseMapper.deleteById(riskFerrySyncDTO.getBusinessId());
        }
        return result;
    }
    
    private static <T extends BaseMapperX<Object>> CommonResult<Boolean> handleDataForLAN(
            RiskFerrySyncDTO riskFerrySyncDTO,
            Class<?> entityClazz,
            String action,
            T baseMapper,
            CommonResult<Boolean> result,
            Object record
    ) {
        Object entity = JSONUtil.toBean(riskFerrySyncDTO.getContent(), entityClazz);
        // 插入数据
        if (ActionEnum.eqInsert(action)) {
            if (log.isDebugEnabled()) {
                log.info("插入操作: [{}]", riskFerrySyncDTO.getContent());
            }
            // 内网, 直接进行新增插入，失败则抛出异常
            try {
                // Object clazzInstance = entityClazz.newInstance();
                Method setIdMethod = entity.getClass().getMethod("setId", Long.class);
                setIdMethod.setAccessible(true);
                setIdMethod.invoke(entity, new Object[]{null});
                baseMapper.insert(entity);
            } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
                log.error("[handleDataForLAN] 数据操作失败: [{}], [{}]", JSONUtil.toJsonStr(entity), e.getLocalizedMessage(), e);
                return CommonResult.error(NONSUPPORT_OPERATE_RECORD);
            }
            // 返回结果
            return result;
        } else if (ActionEnum.update.toString().equals(action)) {
            // 更新数据
            if (ObjectUtil.isNull(record)) {
                // 内网查不到的数据，有可能已经删除，也有可能外->内同步过程失败了。直接丢弃当前数据
                return CommonResult.error(UNKNOWN_ORM_ENTITY_CLASS);
            }
            try {
                baseMapper.updateById(entity);
                return result;
            } catch (Exception e) {
                log.error("[handleDataForLAN] 更新数据操作失败: [{}] [{}]",
                        JSONUtil.toJsonStr(entity), e.getLocalizedMessage(), e);
                return CommonResult.error(UNKNOWN_ORM_ENTITY_CLASS);
            }
        } else if (ActionEnum.delete.toString().equals(action)) {
            // 直接删除。没啥好说的。
            // FIXME：对于内网而言，外网的数据是不可能有删除的。
            // baseMapper.deleteById(riskFerrySyncDTO.getBusinessId());
            return CommonResult.error(UNKNOWN_OPERATION);
        } else {
            // 未知 action
            return CommonResult.error(UNKNOWN_OPERATION);
        }
    }
    
    @Override
    public CommonResult<Boolean> pushData(RiskFerrySyncDTO riskFerrySyncDTO) {
        log.info("接收到从摆渡模块传来的消息: [{}]", JSONUtil.toJsonStr(riskFerrySyncDTO));
        CommonResult<Boolean> result = CommonResult.success(true);
        
        String businessType = riskFerrySyncDTO.getBusinessType();
        if (StrUtil.isBlank(businessType)) {
            log.error("[RiskFerrySyncApiImpl#pushData] businessType is blank");
            return CommonResult.error(UNKNOWN_ORM_TABLE_NAME);
        }
        // 判断数据是否存在
        OrmCacheUtils.OrmCache ormCache = OrmCacheUtils.getByTableName(businessType);
        if (ObjectUtil.isNull(ormCache)) {
            log.error("[RiskFerrySyncApiImpl#pushData] ormCache: [{}] is null", businessType);
            return CommonResult.error(UNKNOWN_ORM_CACHE);
        }
        BaseMapperX<Object> baseMapper = ormCache.getMapperClazz();
        if (ObjectUtil.isNull(baseMapper)) {
            log.error("[RiskFerrySyncApiImpl#pushData] baseMapper: [{}] is null", businessType);
            return CommonResult.error(UNKNOWN_ORM_MAPPER_CLASS);
        }
        Class<?> entityClazz = ormCache.getEntityClazz();
        if (ObjectUtil.isNull(entityClazz)) {
            log.error("[RiskFerrySyncApiImpl#pushData] entityClazz: [{}] is null", businessType);
            return CommonResult.error(UNKNOWN_ORM_ENTITY_CLASS);
        }
        // 根据类型 insert/update/delete 进行数据操作
        String action = riskFerrySyncDTO.getAction();
        // 存在逻辑删除。插入操作不可能查询到数据
        // RiskInfoDO -> Class<RiskInfoDO>
        Object record = baseMapper.selectById(riskFerrySyncDTO.getBusinessId());
        
        // 判断网络模式(内外网)
        if (NetworkModeConstants.isNetworkOfLAN(networkMode)) {
            log.info("局域网业务数据处理");
            return handleDataForLAN(riskFerrySyncDTO, entityClazz, action, baseMapper, result, record);
        } else if (NetworkModeConstants.isNetworkOfWAN(networkMode)) {
            // wide area network
            log.info("广域网/外网业务数据处理");
            return handleDataForWAN(riskFerrySyncDTO, action, entityClazz, baseMapper, result);
        } else {
            // 未知网络类型
            log.error("未知网络类型: [{}]", networkMode);
            return CommonResult.error(UNKNOWN_NETWORK_MODE);
        }
    }
    
    @Override
    public CommonResult<Set<Long>> batchPushData(List<RiskFerrySyncDTO> syncDTOList) {
        if (CollectionUtil.isEmpty(syncDTOList)) {
            return CommonResult.error(ServiceExceptionUtil.exception("syncDataDTO 不能为空"));
        }
        // 更新到对应数据，当前已经有唯一确定的 ID(Long)，
        Set<Long> resultSet = syncDTOList.stream()
                .map(syncDTO -> {
                    OrmCacheUtils.OrmCache ormCache = OrmCacheUtils.getByTableName(syncDTO.getBusinessType());
                    if (ObjectUtil.isNull(ormCache)) {
                        if (log.isDebugEnabled()) {
                            log.info("[batchPushData] 通过 BusinessType:[{}] 获取 ORM 缓存失败为空", syncDTO.getBusinessType());
                        }
                        return null;
                    }
                    Object entity = JSONUtil.toBean(syncDTO.getContent(), ormCache.getEntityClazz());
                    if (ObjectUtil.isNull(entity)) {
                        if (log.isDebugEnabled()) {
                            log.info("[batchPushData] 通过 BusinessType:[{}], Content:[{}] 获取实体类为空",
                                    syncDTO.getBusinessType(), ormCache.getEntityClazz());
                        }
                        return null;
                    }
                    BaseMapperX<Object> baseMapper = ormCache.getMapperClazz();
                    if (ObjectUtil.isNull(baseMapper)) {
                        if (log.isDebugEnabled()) {
                            log.info("[batchPushData] 通过 BusinessType :[{}] 获取 MapperClazz 对象失败", syncDTO.getBusinessType());
                        }
                        return null;
                    }
                    Object oldRecord = baseMapper.selectById(syncDTO.getBusinessId());
                    if (ActionEnum.eqInsert(syncDTO.getAction())) {
                        // 插入操作
                        if (ObjectUtil.isNull(oldRecord)) {
                            baseMapper.insert(entity);
                        } else {
                            baseMapper.updateById(entity);
                        }
                    } else if (ActionEnum.eqUpdate(syncDTO.getAction())) {
                        // 更新操作
                        if (ObjectUtil.isNull(oldRecord)) {
                            baseMapper.insert(entity);
                        } else {
                            baseMapper.updateById(entity);
                        }
                    } else if (ActionEnum.eqDelete(syncDTO.getAction())) {
                        // 删除操作
                        baseMapper.deleteById(syncDTO.getBusinessId());
                    } else {
                        // 未知操作
                        log.warn("[batchPushData] 未知操作类型: [{}], 数据: [{}]", syncDTO.getAction(), entity);
                    }
                    
                    // 插入已经处理过的业务数据，防抖。对应看 com.sn.platform.module.ferry.api.DataSyncApiImpl.pushDataByNetWork
                    String snakeLimitRedisKey = getSnakeLimitRedisKey(syncDTO.getBusinessType(), syncDTO.getBusinessId(), syncDTO.getAction());
                    redisTemplate.opsForValue().setIfAbsent(snakeLimitRedisKey, Byte.MIN_VALUE, Duration.ofSeconds(5));
                    
                    return syncDTO.getId();
                })
                .filter(ObjectUtil::isNotNull)
                .collect(Collectors.toSet());
        return CollectionUtil.isNotEmpty(resultSet)
                ? CommonResult.success(resultSet)
                : CommonResult.error(ServiceExceptionUtil.exception("安全风险处理失败"));
    }
    
    
    /**
     * 防抖动获取最后一个的 redis 缓存 key
     *
     * @param businessType 业务类型(表名)
     * @param businessId   业务数据 ID
     * @param action       insert/update/delete
     * @return redis 缓存 key
     */
    private String getSnakeLimitRedisKey(String businessType, String businessId, String action) {
        String businessModule = businessType.substring(0, businessType.indexOf(StrUtil.UNDERLINE));
        // [insert/update/delete]:[业务模块名称,例:risk]:[risk_casual_photo]:[数据业务ID]
        return action + StrUtil.COLON + businessModule + StrUtil.COLON + businessType + StrUtil.COLON + businessId;
    }
}
