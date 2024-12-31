package com.sn.platform.module.security.service.visitrecord;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.es.doc.PersonnelAccessRecordDocument;
import com.sn.platform.framework.es.mapper.PersonnelAccessRecordMapper;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.security.dal.dataobject.appointment.VisitorAppointmentDO;
import com.sn.platform.module.security.dal.dataobject.visitrecord.VisitorVisitRecordDO;
import com.sn.platform.module.security.dal.mysql.appointment.VisitorAppointmentMapper;
import com.sn.platform.module.security.dal.mysql.visitrecord.VisitorVisitRecordMapper;
import com.sn.platform.module.security.enums.appointment.VisitorAppointmentStateEnum;
import com.sn.platform.module.security.enums.personnelaccess.PersonnelTypeEnum;
import com.sn.platform.module.security.utils.IdGenerateUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.biz.EsPageInfo;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 访客记录同步Service 接口实现类
 * @date 2024/12/30
 */
@Slf4j
@Service
public class VisitorVisitRecordSyncServiceImpl implements VisitorVisitRecordSyncService {

    @Resource
    private DeviceApi deviceApi;

    @Resource
    private PersonnelAccessRecordMapper personnelAccessRecordMapper;

    @Resource
    private VisitorAppointmentMapper visitorAppointmentMapper;

    @Resource
    private VisitorVisitRecordMapper visitorVisitRecordMapper;

    @Resource
    private PlatformTransactionManager transactionManager;

    private final static Integer PAGE_SIZE = 10000;

    @Override
    public void synchronizeByTenant(Long tenantId) {
        //设置全局租户
        TenantContextHolder.setTenantId(tenantId);
        TenantContextHolder.setIgnore(false);
        //查询设备列表
        CommonResult<List<DeviceRespDTO>> deviceListResult = deviceApi.getMultiDeviceList("doorSystem");
        if (ObjectUtil.isNull(deviceListResult) || CollUtil.isEmpty(deviceListResult.getCheckedData())){
            log.info("[synchronizeByTenant]-同步访客记录job-当前租户无设备信息！不处理！租户id为:[{}]", tenantId);
            return;
        }
        List<DeviceRespDTO> deviceList = deviceListResult.getCheckedData();
        List<String> deviceIdList = deviceList.stream()
                .map(DeviceRespDTO::getId)
                .toList();
        //es查询：只查当月和上一个月
        //索引获取
        Set<String> indexNames = new HashSet<>();
        String thisMonthIndex = PersonnelAccessRecordMapper.getAndFormatIndexNameSupplier1.get(LocalDateTime.now());
        if (personnelAccessRecordMapper.existsIndex(thisMonthIndex)) {
            indexNames.add(thisMonthIndex);
        }
        String lastMonthIndex = PersonnelAccessRecordMapper.getAndFormatIndexNameSupplier1.get(LocalDateTimeUtils.lastMonth()[0]);
        if (personnelAccessRecordMapper.existsIndex(lastMonthIndex)) {
            indexNames.add(lastMonthIndex);
        }
        if (CollUtil.isNotEmpty(indexNames)) {
            //es一次查询的最大结果数限制为10000条，使用分页查询可以保证把库中符合条件的所有匹配文档全部查出来
            List<PersonnelAccessRecordDocument> recordList = new ArrayList<>();
            //构建查询条件
            //人员类型为外部访客
            LambdaEsQueryWrapper<PersonnelAccessRecordDocument> queryWrapper = new LambdaEsQueryWrapper<PersonnelAccessRecordDocument>()
                    .indexName(indexNames.toArray(new String[0]))
                    .in(PersonnelAccessRecordDocument::getDeviceId, deviceIdList)
                    .eq(PersonnelAccessRecordDocument::getPersonnelType, PersonnelTypeEnum.VISITOR.getCode());
            //执行查询(第一次)
            EsPageInfo<PersonnelAccessRecordDocument> firstDocument
                    = personnelAccessRecordMapper.pageQuery(queryWrapper, 1, PAGE_SIZE);
            List<PersonnelAccessRecordDocument> firstList = firstDocument.getList();
            if (CollUtil.isNotEmpty(firstList)) {
                recordList.addAll(firstList);
            }
            //总页数
            int pages = firstDocument.getPages();
            if (ObjectUtil.isNotNull(pages) && pages > 1) {
                //存在多页->多次查询
                for (int i = 2; i <= pages; i++) {
                    EsPageInfo<PersonnelAccessRecordDocument> tempDocument
                            = personnelAccessRecordMapper.pageQuery(queryWrapper, i, PAGE_SIZE);
                    List<PersonnelAccessRecordDocument> tempList = tempDocument.getList();
                    if (CollUtil.isNotEmpty(tempList)) {
                        recordList.addAll(tempList);
                    }
                }
            }
            //同步到访客表中
            synchronizeToVisitRecord(recordList);
        }
    }

    /**
     * 将人员通行记录中的访客记录同步到访客表中
     * @param recordList 人员通行记录中的访客记录
     */
    private void synchronizeToVisitRecord(List<PersonnelAccessRecordDocument> recordList) {
        //准备待更新集合
        List<PersonnelAccessRecordDocument> newRecordList = new ArrayList<>();
        recordList.forEach(
                record -> {
                    //先查询数据库中是否已存在
                    Long accessTimestamp = record.getAccessTime();
                    Instant instant = Instant.ofEpochMilli(accessTimestamp);
                    ZoneId zoneId = ZoneId.of("Asia/Shanghai");
                    LocalDateTime accessTime = LocalDateTime.ofInstant(instant, zoneId);
                    VisitorAppointmentDO oldRecord = visitorAppointmentMapper.selectOne(
                            VisitorAppointmentDO::getName, record.getPersonnelName(),
                            VisitorAppointmentDO::getPassivityTime, accessTime
                    );
                    if (ObjectUtil.isNull(oldRecord)) {
                        newRecordList.add(record);
                    }
                });
        //数据转换
        newRecordList.forEach(
                record -> {
                    //通行时间处理(时间戳->LocalDateTime)
                    Long accessTimestamp = record.getAccessTime();
                    Instant instant = Instant.ofEpochMilli(accessTimestamp);
                    ZoneId zoneId = ZoneId.of("Asia/Shanghai");
                    LocalDateTime accessTime = LocalDateTime.ofInstant(instant, zoneId);
                    //访客预约信息
                    VisitorAppointmentDO appointmentDO = VisitorAppointmentDO.builder()
                            .id(UUID.randomUUID().toString())
                            .code(IdGenerateUtil.generateVisitorCode())
                            .name(record.getPersonnelName())
                            .imageUrl(record.getPictureUrl())
                            .reasonType(0)
                            .address(record.getAccessLocation())
                            .passivityTime(accessTime)
                            .state(VisitorAppointmentStateEnum.SUCCEED.getCode()).build();
                    //访客记录
                    VisitorVisitRecordDO visitRecordDO = VisitorVisitRecordDO.builder()
                            .id(UUID.randomUUID().toString())
                            .appointmentId(appointmentDO.getId())
                            .passAddress(record.getAccessLocation())
                            .passTime(accessTime)
                            .type(0).build();
                    //事务处理
                    DefaultTransactionDefinition definition = new DefaultTransactionDefinition();
                    definition.setPropagationBehavior(TransactionDefinition.PROPAGATION_REQUIRED);
                    TransactionStatus transaction = transactionManager.getTransaction(definition);
                    try {
                        visitorAppointmentMapper.insert(appointmentDO);
                        visitorVisitRecordMapper.insert(visitRecordDO);
                        //提交事务
                        transactionManager.commit(transaction);
                    }catch (Exception e){
                        //回滚事务
                        transactionManager.rollback(transaction);
                        log.error("[synchronizeToVisitRecord]-同步访客预约信息及访客记录时产生异常！异常信息为:[{}]",e.getMessage());
                    }

                }
        );
    }

}
