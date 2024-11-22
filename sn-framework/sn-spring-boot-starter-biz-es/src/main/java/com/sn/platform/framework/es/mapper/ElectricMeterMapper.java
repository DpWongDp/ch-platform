package com.sn.platform.framework.es.mapper;

import cn.hutool.core.lang.func.Supplier1;
import cn.hutool.core.lang.func.Supplier2;
import cn.hutool.core.lang.func.Supplier3;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.es.doc.ElectricMeterDocument;
import org.dromara.easyes.annotation.rely.FieldType;
import org.dromara.easyes.core.conditions.index.LambdaEsIndexWrapper;
import org.dromara.easyes.core.kernel.BaseEsMapper;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * <h1>电表 mapper</h1>
 *
 * @author laona
 * @since 2024-05-17
 */
public interface ElectricMeterMapper extends BaseEsMapper<ElectricMeterDocument> {
    
    String PREFIX = "biz_electric_logs_";
    String REDIS_PREFIX = "es_indies:electric:";
    
    String dateFormat = "yyyy-MM-dd HH:mm:ss||yyyy-MM-dd||epoch_millis";
    
    /**
     * 获取所有电表日志的索引名称
     * electric_logs_{productId}_alias
     */
    Supplier1<String, String> getAndFormatIndexNameAlias = productId ->
            PREFIX.concat(productId).concat(StrUtil.UNDERLINE).concat("alias");
    
    /**
     * 格式化并返回索引名称
     * electric_logs_{productId}_{yyyy_MM}
     */
    Supplier1<String, String> getAndFormatIndexNameSupplier = productId ->
            PREFIX.concat(productId).concat(StrUtil.UNDERLINE).concat(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy_MM")));
    
    /**
     * 格式化并返回索引名称
     * electric_logs_{productId}_{yyyy_MM}
     */
    Supplier2<String, Long, LocalDateTime> getAndFormatIndexNameSupplier1 = (Long productId, LocalDateTime datetime) ->
            PREFIX.concat(String.valueOf(productId)).concat(StrUtil.UNDERLINE).concat(datetime.format(DateTimeFormatter.ofPattern("yyyy_MM")));
    
    /**
     * 格式化并返回索引名称
     * electric_logs_{productId}_{yyyy_MM}
     */
    Supplier2<String, String, LocalDateTime> getAndFormatIndexNameSupplier2 =
            (String productId, LocalDateTime datetime) -> PREFIX
                    .concat(productId).concat(StrUtil.UNDERLINE)
                    .concat(datetime.format(DateTimeFormatter.ofPattern("yyyy_MM")));
    
    /**
     * 检查并创建索引
     * @param getNameSupplier 索引名称(完整的索引)
     * @param productIdSupplier 获取索引别名，此处为 productId
     * @param checkRedisExists 检查 redis 中是否存在当前 key
     * @param checkEsIndexExists 检查 ES 中是否存在当前索引
     * @param setAndExpiredForRedis 设置 redis key 并设置超时
     * @param createIndex 创建 ES 索引
     */
    @SuppressWarnings("Duplicates")
    static void checkAndCreateIndex(Supplier<String> getNameSupplier,
                                    Supplier<String> productIdSupplier,
                                    Supplier1<Boolean, String> checkRedisExists,
                                    Supplier1<Boolean, String> checkEsIndexExists,
                                    Supplier3<Boolean, String, Object, Long> setAndExpiredForRedis,
                                    Function<LambdaEsIndexWrapper<ElectricMeterDocument>, Boolean> createIndex) {
        // 保证索引存在，并缓存索引信息，10分钟过期
        String indexName = getNameSupplier.get();
        if (!checkRedisExists.get(REDIS_PREFIX + indexName)) {
            // 检查 ES 中是否存在当前索引
            if (checkEsIndexExists.get(indexName)) {
                setAndExpiredForRedis.get(REDIS_PREFIX + indexName, Byte.MAX_VALUE, 600L);
            } else {
                // 创建 ES 索引
                LambdaEsIndexWrapper<ElectricMeterDocument> indexWrapper = new LambdaEsIndexWrapper<>();
                indexWrapper.indexName(indexName);
                indexWrapper.createAlias(getAndFormatIndexNameAlias.get(productIdSupplier.get()));
                indexWrapper.mapping(ElectricMeterDocument::getLogId, FieldType.KEYWORD)
                        .mapping(ElectricMeterDocument::getDeviceId, FieldType.KEYWORD_TEXT)
                        .mapping(ElectricMeterDocument::getDeviceCode, FieldType.KEYWORD_TEXT)
                        .mapping(ElectricMeterDocument::getTotal, FieldType.DOUBLE)
                        .mapping(ElectricMeterDocument::getLastTotal, FieldType.DOUBLE)
                        .mapping(ElectricMeterDocument::getType, FieldType.KEYWORD_TEXT)
                        .mapping(ElectricMeterDocument::getCollectionTime, FieldType.DATE, dateFormat)
                        .mapping(ElectricMeterDocument::getLastCollectionTime, FieldType.DATE, dateFormat)
                        .mapping(ElectricMeterDocument::getUnitPrice, FieldType.DOUBLE)
                        .mapping(ElectricMeterDocument::getValue, FieldType.DOUBLE)
                        .mapping(ElectricMeterDocument::getCost, FieldType.DOUBLE)
                        .mapping(ElectricMeterDocument::getSharpTotal, FieldType.DOUBLE)
                        .mapping(ElectricMeterDocument::getPeakTotal, FieldType.DOUBLE)
                        .mapping(ElectricMeterDocument::getFlatTotal, FieldType.DOUBLE)
                        .mapping(ElectricMeterDocument::getValleyTotal, FieldType.DOUBLE)
                        .mapping(ElectricMeterDocument::getExtended, FieldType.TEXT)
                        .mapping(ElectricMeterDocument::getTimestamp, FieldType.DATE, dateFormat)
                        .mapping(ElectricMeterDocument::getCreateTime, FieldType.DATE, dateFormat);
                indexWrapper.settings(3, 0);
                createIndex.apply(indexWrapper);
            }
        }
    }
}
