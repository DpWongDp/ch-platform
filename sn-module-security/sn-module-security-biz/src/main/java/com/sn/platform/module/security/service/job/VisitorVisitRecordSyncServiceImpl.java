package com.sn.platform.module.security.service.job;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.text.NamingCase;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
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
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.elasticsearch.action.search.ClearScrollRequest;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.action.search.SearchScrollRequest;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.core.TimeValue;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;

import java.io.IOException;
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

    @Resource
    private RestHighLevelClient client;

    //滚动查询：一次查询的size
    private final static Integer SCROLL_SIZE = 1000;

    @Override
    public void synchronizeByTenant(Long tenantId) {
        //设置全局租户
        TenantContextHolder.setTenantId(tenantId);
        TenantContextHolder.setIgnore(false);
        //查询设备列表
        CommonResult<List<DeviceRespDTO>> deviceListResult = deviceApi.getMultiDeviceList("doorSystem");
        if (ObjectUtil.isNull(deviceListResult) || CollUtil.isEmpty(deviceListResult.getCheckedData())) {
            log.info("[synchronizeByTenant]-同步访客记录job-当前租户无设备信息！不处理！租户id为:[{}]", tenantId);
            return;
        }
        //es查询：只查近15天(可能跨月)
        //索引获取
        Set<String> indexNames = new HashSet<>();
        //本月索引
        String thisMonthIndex = PersonnelAccessRecordMapper.getAndFormatIndexNameSupplier1.get(LocalDateTime.now());
        if (personnelAccessRecordMapper.existsIndex(thisMonthIndex)) {
            indexNames.add(thisMonthIndex);
        }
        //上月索引
        String lastMonthIndex = PersonnelAccessRecordMapper.getAndFormatIndexNameSupplier1.get(LocalDateTimeUtils.lastMonth()[0]);
        if (personnelAccessRecordMapper.existsIndex(lastMonthIndex)) {
            indexNames.add(lastMonthIndex);
        }
        //获取近15天的起止时间
        LocalDateTime endTime = LocalDateTime.now();
        LocalDateTime startTime = endTime.minusDays(15);
        if (CollUtil.isNotEmpty(indexNames)) {
            List<PersonnelAccessRecordDocument> recordList = new ArrayList<>();
            String scrollId = null;
            try {
                //构建查询条件
                //人员类型为外部访客
                //执行第一次滚动查询
                LambdaEsQueryWrapper<PersonnelAccessRecordDocument> queryWrapper = new LambdaEsQueryWrapper<PersonnelAccessRecordDocument>()
                        .indexName(indexNames.toArray(new String[0]))
                        .eq(PersonnelAccessRecordDocument::getTenantId, tenantId)
                        .between(PersonnelAccessRecordDocument::getTimestamp,
                                LocalDateTimeUtils.getTimestamp(startTime),
                                LocalDateTimeUtils.getTimestamp(endTime))
                        .eq(PersonnelAccessRecordDocument::getPersonnelType, PersonnelTypeEnum.VISITOR.getCode());
                //滚动查询
                SearchSourceBuilder searchSourceBuilder = personnelAccessRecordMapper.getSearchSourceBuilder(queryWrapper);
                searchSourceBuilder.size(SCROLL_SIZE);
                SearchRequest searchRequest = new SearchRequest();
                searchRequest.scroll(TimeValue.timeValueSeconds(1L));
                searchRequest.source(searchSourceBuilder);
                SearchResponse searchResponse = personnelAccessRecordMapper.search(searchRequest, RequestOptions.DEFAULT);
                //结果处理
                //获取scrollId
                scrollId = searchResponse.getScrollId();
                SearchHit[] hits = searchResponse.getHits().getHits();
                log.info("[synchronizeByTenant]-滚动查询首次获取数据，总数据条数:[{}],当次获取数据条数:[{}]",
                        Objects.requireNonNull(searchResponse.getHits().getTotalHits()).value,
                        hits.length
                );
                //循环进行后续查询
                while (StrUtil.isNotBlank(scrollId) && ArrayUtil.isNotEmpty(hits)) {
                    //数据转换
                    generateDocument(recordList, hits);
                    SearchScrollRequest tempScrollRequest = new SearchScrollRequest(scrollId);
                    tempScrollRequest.scroll(TimeValue.timeValueMinutes(1L));
                    //循环滚动查询
                    searchResponse = personnelAccessRecordMapper.scroll(tempScrollRequest, RequestOptions.DEFAULT);
                    // 更新 scrollId
                    scrollId = searchResponse.getScrollId();
                    // 获取下一批数据
                    hits = searchResponse.getHits().getHits();
                    log.info("[synchronizeByTenant]-滚动查询循环获取数据，当次获取数据条数:[{}]",hits.length);
                }
            } catch (IOException e) {
                log.error("[synchronizeByTenant]-es滚动查询异常，异常信息:[{}]", e.getMessage());
                return;
            }finally {
                // 清理滚动上下文
                if (StrUtil.isNotBlank(scrollId)) {
                    try {
                        ClearScrollRequest clearScrollRequest = new ClearScrollRequest();
                        clearScrollRequest.addScrollId(scrollId);
                        client.clearScroll(clearScrollRequest, RequestOptions.DEFAULT);
                        log.info("[synchronizeByTenant]-滚动上下文已清理，scrollId:[{}]", scrollId);
                    } catch (IOException e) {
                        log.error("[synchronizeByTenant]-清理滚动上下文失败，scrollId:[{}], 异常信息:[{}]", scrollId, e.getMessage());
                    }
                }
            }
            //同步到访客表中
            synchronizeToVisitRecord(recordList);
        }
    }

    private void generateDocument(List<PersonnelAccessRecordDocument> recordList, SearchHit[] hits) {
        Arrays.stream(hits).forEach(hit -> {
            Map<String, Object> camelMap = new HashMap<>();
            hit.getSourceAsMap().forEach((key, value) -> {
                //转成小驼峰命名
                camelMap.put(NamingCase.toCamelCase(key), value);
            });
            //对象转换
            PersonnelAccessRecordDocument document = BeanUtil.toBean(camelMap, PersonnelAccessRecordDocument.class);
            recordList.add(document);
        });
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
                    // 获取这一天的开始时间和结束时间
                    LocalDateTime[] day = LocalDateTimeUtils.day(accessTime);
                    // 访客记录一天只存在一条
                    List<VisitorAppointmentDO> oldRecordList = visitorAppointmentMapper.selectList(Wrappers.<VisitorAppointmentDO>lambdaQuery()
                            .eq(VisitorAppointmentDO::getName, record.getPersonnelName())
                            .between(VisitorAppointmentDO::getPassivityTime, LocalDateTimeUtil.formatNormal(day[0]),
                                    LocalDateTimeUtil.formatNormal(day[1])));
                    if (CollUtil.isEmpty(oldRecordList)) {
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
