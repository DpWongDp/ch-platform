package com.sn.platform.module.security.service.job;

import cn.hutool.core.collection.CollUtil;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.es.doc.PersonnelAccessRecordDocument;
import com.sn.platform.framework.es.mapper.PersonnelAccessRecordMapper;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceTenantRespDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.conditions.update.LambdaEsUpdateWrapper;
import org.dromara.easyes.core.kernel.EsWrappers;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 同步租户id job Service接口实现类
 * @date 2025/1/2
 */
@Slf4j
@Service
public class SynchronizeTenantIdServiceImpl implements SynchronizeTenantIdService {

    @Resource
    private DeviceApi deviceApi;

    @Resource
    private PersonnelAccessRecordMapper personnelAccessRecordMapper;

    @Override
    public void synchronizeTenantIdJob() {
        //忽略租户获取所有门禁设备
        List<DeviceTenantRespDTO> deviceList = deviceApi.getDeviceIgnoreTenant("doorSystem").getCheckedData();
        if (CollUtil.isEmpty(deviceList)) {
            //设备不存在
            log.info("[synchronizeTenantIdJob]-同步租户信息-门禁设备不存在！");
        }
        //根据设备的租户进行更新，只更新24年12月和25年1月(生产环境只有这两个月的数据需要修改)
        updateTenantId(deviceList,LocalDateTime.now());
        LocalDateTime[] lastMonth = LocalDateTimeUtils.lastMonth();
        updateTenantId(deviceList, lastMonth[0]);
    }

    /**
     * 分索引更新租户信息
     * @param deviceList 设备信息
     * @param time 时间-用于生成索引
     */
    private void updateTenantId(List<DeviceTenantRespDTO> deviceList, LocalDateTime time){
        //每个设备单独更新，目的是为了降低每次更新的数据量
        //构建索引
        String indexName = PersonnelAccessRecordMapper.getAndFormatIndexNameSupplier1.get(time);
        //校验索引存在性
        Boolean exist = personnelAccessRecordMapper.existsIndex(indexName);
        if (exist){
            deviceList.forEach(device -> {
                LambdaEsUpdateWrapper<PersonnelAccessRecordDocument> wrapper =
                        EsWrappers.lambdaUpdate(PersonnelAccessRecordDocument.class);
                wrapper.indexName(indexName);
                wrapper.eq(PersonnelAccessRecordDocument::getDeviceId, device.getId());
                wrapper.set(PersonnelAccessRecordDocument::getTenantId,device.getTenantId());
                log.info("[updateTenantId]-开始更新-索引:[{}],设备id：[{}],时间:[{}]",
                        indexName,
                        device.getId(),
                        LocalDateTime.now()
                );
                Integer count = personnelAccessRecordMapper.update(null, wrapper);
                log.info("[updateTenantId]-更新结束-索引:[{}],设备id:[{}],更新条数:[{}],耗费时间(毫秒):[{}]",
                        indexName,
                        device.getId(),
                        count,
                        Duration.between(time, LocalDateTime.now()).toMillis()
                );
            });
        }
    }
}
