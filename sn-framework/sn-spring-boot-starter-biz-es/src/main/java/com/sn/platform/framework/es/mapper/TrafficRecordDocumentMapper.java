package com.sn.platform.framework.es.mapper;

import cn.hutool.core.lang.func.Supplier1;
import cn.hutool.core.lang.func.Supplier3;
import com.sn.platform.framework.es.doc.TrafficRecordDocument;
import org.dromara.easyes.annotation.rely.FieldType;
import org.dromara.easyes.core.conditions.index.LambdaEsIndexWrapper;
import org.dromara.easyes.core.kernel.BaseEsMapper;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * @author ZHH
 * @description 人员通行记录 消息 mapper
 * @date 2024/7/22 13:36
 */
public interface TrafficRecordDocumentMapper extends BaseEsMapper<TrafficRecordDocument> {

    String PREFIX = "traffic_record_logs_";
    String REDIS_PREFIX = "es_indies:traffic_record:";
    String dateFormat = "yyyy-MM-dd HH:mm:ss||yyyy-MM-dd||epoch_millis";

    /**
     * 获取所有设备日志的索引名称
     * traffic_record_logs_alias
     */
    Supplier<String> getAndFormatIndexNameAlias = () ->
            PREFIX.concat("alias");

    /**
     * 格式化并返回索引名称
     * traffic_record_logs_{yyyy_MM}
     */
    Supplier1<String, LocalDateTime> getAndFormatIndexNameSupplier = nowDateTime ->
            PREFIX.concat(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy_MM")));


    /**
     * 检查并创建索引
     * @param getNameSupplier 索引名称(完整的索引)
     * @param checkRedisExists 检查 redis 中是否存在当前 key
     * @param checkEsIndexExists 检查 ES 中是否存在当前索引
     * @param setAndExpiredForRedis 设置 redis key 并设置超时
     * @param createIndex 创建 ES 索引
     */
    @SuppressWarnings("Duplicates")
    static void checkAndCreateIndex(Supplier<String> getNameSupplier,
                                    Supplier1<Boolean, String> checkRedisExists,
                                    Supplier1<Boolean, String> checkEsIndexExists,
                                    Supplier3<Boolean, String, Object, Long> setAndExpiredForRedis,
                                    Function<LambdaEsIndexWrapper<TrafficRecordDocument>, Boolean> createIndex) {
        // 保证索引存在，并缓存索引信息，10分钟过期
        //(traffic_record_log_{yyyy_MM})
        String indexName = getNameSupplier.get();
        if (!checkRedisExists.get(REDIS_PREFIX + indexName)) {
            // 检查 ES 中是否存在当前索引
            if (checkEsIndexExists.get(indexName)) {
                setAndExpiredForRedis.get(REDIS_PREFIX + indexName, Byte.MAX_VALUE, 600L);
            } else {
                LambdaEsIndexWrapper<TrafficRecordDocument> indexWrapper = new LambdaEsIndexWrapper<>();
                indexWrapper.indexName(indexName);
                indexWrapper.createAlias(getAndFormatIndexNameAlias.get());
                indexWrapper.settings(2, 0);
                indexWrapper.mapping(TrafficRecordDocument::getLogId, FieldType.KEYWORD)
                        .mapping(TrafficRecordDocument::getDoorName, FieldType.TEXT)
                        .mapping(TrafficRecordDocument::getEventName, FieldType.TEXT)
                        .mapping(TrafficRecordDocument::getCrossPlace, FieldType.TEXT)
//                        .mapping(TrafficRecordDocument::getId, FieldType.LONG)
                        .mapping(TrafficRecordDocument::getEventDate, FieldType.TEXT)
                        .mapping(TrafficRecordDocument::getEventTime, FieldType.DATE, dateFormat)
                        .mapping(TrafficRecordDocument::getInAndOutType, FieldType.INTEGER)
                        .mapping(TrafficRecordDocument::getPicUri, FieldType.TEXT)
                        .mapping(TrafficRecordDocument::getPersonName, FieldType.KEYWORD_TEXT)
                        .mapping(TrafficRecordDocument::getPersonDept, FieldType.KEYWORD_TEXT)
                        .mapping(TrafficRecordDocument::getReceiveTime, FieldType.DATE, dateFormat)
                        .mapping(TrafficRecordDocument::getUserType, FieldType.INTEGER)
                        .mapping(TrafficRecordDocument::getPersonDeptId, FieldType.TEXT)
                        .mapping(TrafficRecordDocument::getDeviceId, FieldType.KEYWORD_TEXT)
                        .mapping(TrafficRecordDocument::getTimestamp, FieldType.DATE, dateFormat)
                        .mapping(TrafficRecordDocument::getCreateTime, FieldType.DATE, dateFormat);
                createIndex.apply(indexWrapper);
            }
        }
    }
}
