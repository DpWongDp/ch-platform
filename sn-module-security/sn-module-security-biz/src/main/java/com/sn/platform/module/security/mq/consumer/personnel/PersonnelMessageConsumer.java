package com.sn.platform.module.security.mq.consumer.personnel;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.es.doc.PersonnelAccessRecordDocument;
import com.sn.platform.framework.es.mapper.PersonnelAccessRecordMapper;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.device.dto.PersonnelAccessMessageDTO;
import com.sn.platform.module.security.enums.personnelaccess.PersonnelTypeEnum;
import com.sn.platform.module.security.mq.consumer.personnel.bo.PersonnelAccessDataRecordBO;
import com.sn.platform.module.security.service.job.VisitorVisitRecordSyncService;
import com.sn.platform.module.system.api.tenant.TenantApi;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 人员通行记录消费者
 * @date 2024/11/7
 */
@Slf4j
@Component
public class PersonnelMessageConsumer implements Consumer<PersonnelAccessMessageDTO> {

    @Resource
    private DeviceApi deviceApi;
    @Resource
    private TenantApi tenantApi;

    @Resource
    private Executor taskExecutor;

    @Resource
    private RedisUtil redisUtil;

    @Resource
    private PersonnelAccessRecordMapper personnelAccessRecordMapper;

    @Resource
    private VisitorVisitRecordSyncService visitorVisitRecordSyncService;

    private final Map<String, Set<Long>> DATE_TENANT_ID = new HashMap<>();

    @Override
    public void accept(PersonnelAccessMessageDTO message) {
        if (ObjectUtil.isNull(message) || ObjectUtil.isNull(message.getContent())){
            log.error("[人员通行记录消费者]-消息丢失！");
        }
        log.info("[人员通行记录消费者]-收到人员通行记录消息->开始处理,消息体为:[{}]", JSONUtil.toJsonStr(message));
        //处理落库
        saveToEs(message);
        log.info("[人员通行记录消费者]-收到人员通行记录消息->处理结束,消息体为:[{}]",JSONUtil.toJsonStr(message));
    }

    /**
     * 人员通行数据落库es
     * @param message 人员通行记录消息体
     */
    private void saveToEs(PersonnelAccessMessageDTO message){
        LocalDateTime now = LocalDateTime.now(ZoneId.of("Asia/Shanghai"));
        //1、获取人员通行记录标准上报对象
        PersonnelAccessDataRecordBO record = JSONUtil.toBean(message.getContent(), PersonnelAccessDataRecordBO.class);
        if(StrUtil.isEmpty(record.getId())){
            log.warn("[人员通行记录落库es]-上报数据无Id信息，舍弃：[{}]", JSONUtil.toJsonStr(record));
            return;
        }
        //2、判断设备是否存在
        DeviceQueryRespDTO respDTO = new DeviceQueryRespDTO();
        respDTO.setDeviceCode(record.getThirdId());
        //忽略租户，查所有设备
        CommonResult<DeviceRespDTO> deviceCommonResult = deviceApi.getByThirdId(respDTO);
        DeviceRespDTO deviceRespDTO = Optional.ofNullable(deviceCommonResult)
                .filter(CommonResult::isSuccess)
                .map(CommonResult::getData)
                .orElse(null);
        if (ObjectUtil.isNull(deviceRespDTO)) {
            log.warn("[人员通行记录落库es]-当前设备(deviceCode:{})不存在，舍弃！", record.getThirdId());
            return;
        }
        //3、判断设备安装位置
        if (ObjectUtil.isNull(record.getAccessLocation())){
            Optional.ofNullable(deviceRespDTO.getSpaceName()).ifPresent(record::setAccessLocation);
        }
        //租户设置
        record.setTenantId(deviceRespDTO.getTenantId());
        //判断当前记录是否已存在
        String aliasIndex = PersonnelAccessRecordMapper.getAndFormatIndexNameAlias.get();
        if (personnelAccessRecordMapper.existsIndex(aliasIndex)){
            //es中已有数据，判断当前这条数据是否与库里数据重复
            LambdaEsQueryWrapper<PersonnelAccessRecordDocument> queryWrapper = new LambdaEsQueryWrapper<>();
            queryWrapper.indexName(aliasIndex);
            queryWrapper.eq(PersonnelAccessRecordDocument::getBusinessId,record.getId());
            queryWrapper.eq(PersonnelAccessRecordDocument::getThirdId,record.getThirdId());
            PersonnelAccessRecordDocument oldRecord = personnelAccessRecordMapper.selectOne(queryWrapper);
            if (ObjectUtil.isNotNull(oldRecord)){
                //es库里有该记录，不入库
                log.warn("[人员通行记录落库es]-当前记录已存在，不落库！记录详情:[{}]",record);
                return;
            }
        }

        //4、组装document对象
        PersonnelAccessRecordDocument document = BeanUtil.copyProperties(record, PersonnelAccessRecordDocument.class);
        document.setLogId(IdUtil.fastSimpleUUID());
        document.setBusinessId(record.getId());
        document.setTimestamp(message.getTimestamp());
        document.setProductId(deviceRespDTO.getProductId());
        document.setDeviceId(String.valueOf(deviceRespDTO.getId()));
        document.setCreateTime(now);
        if (ObjectUtil.isNull(document.getDeviceName())){
            document.setDeviceName(deviceRespDTO.getDeviceName());
        }
        //5、确保index存在
        String indexName = PersonnelAccessRecordMapper.getAndFormatIndexNameSupplier1.get(now);
        PersonnelAccessRecordMapper.checkAndCreateIndex(
                () -> indexName,
                redisUtil::hasKey,
                personnelAccessRecordMapper::existsIndex,
                redisUtil::set,
                personnelAccessRecordMapper::createIndex
        );
        //6、插入
        Integer insert = personnelAccessRecordMapper.insert(document, indexName);
        log.info("[人员通行记录落库es]-成功插入[{}]:[{}]条数据",indexName,insert);
        taskExecutor.execute(() -> {
            if (Objects.equals(document.getPersonnelType(), PersonnelTypeEnum.VISITOR.getCode())) {
                log.info("[访客通行记录落库db]，访客名称{}，进入时间{}", document.getPersonnelName(), LocalDateTimeUtils.getLocalDateTime(document.getAccessTime(), ZoneId.of("Asia/Shanghai")));
                syncToDatabase(document);
            }
        });
    }

    private void syncToDatabase(PersonnelAccessRecordDocument document) {
        Long tenantId = Long.valueOf(document.getTenantId());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String dateKey = simpleDateFormat.format(new Date());
        if (!DATE_TENANT_ID.get(dateKey).contains(tenantId))
        {
            CommonResult<Boolean> validTenant = tenantApi.validTenant(tenantId);
            if (Objects.isNull(validTenant.getCheckedData()) || !Objects.equals(validTenant.getCheckedData(), true)) {
                log.info("当前通行记录的租户不合法，不处理！租户id为:[{}]", document.getTenantId());
                return;
            }
            Set<Long> tenantIds = DATE_TENANT_ID.getOrDefault(dateKey, new HashSet<>());
            DATE_TENANT_ID.clear();
            tenantIds.add(tenantId);
            DATE_TENANT_ID.put(dateKey, tenantIds);
        }
        //设置全局租户
        TenantContextHolder.setTenantId(tenantId);
        TenantContextHolder.setIgnore(false);
        //查询设备列表
        CommonResult<List<DeviceRespDTO>> deviceListResult = deviceApi.getMultiDeviceList("doorSystem");
        if (ObjectUtil.isNull(deviceListResult) || CollUtil.isEmpty(deviceListResult.getCheckedData())) {
            log.info("[synchronizeByTenant]-同步访客记录job-当前租户无设备信息！不处理！租户id为:[{}]", tenantId);
            return;
        }
        visitorVisitRecordSyncService.synchronizeToVisitRecord(List.of(document));
    }
}
