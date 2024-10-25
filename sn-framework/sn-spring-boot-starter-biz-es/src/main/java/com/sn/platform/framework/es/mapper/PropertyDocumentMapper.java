package com.sn.platform.framework.es.mapper;

import cn.hutool.core.lang.func.Supplier1;
import cn.hutool.core.lang.func.Supplier2;
import cn.hutool.core.lang.func.Supplier3;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.es.doc.PropertyDocument;
import org.dromara.easyes.annotation.rely.FieldType;
import org.dromara.easyes.core.conditions.index.LambdaEsIndexWrapper;
import org.dromara.easyes.core.kernel.BaseEsMapper;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * <h1>属性消息 mapper</h1>
 * @author laona
 * @since 2024-05-15
 */
public interface PropertyDocumentMapper extends BaseEsMapper<PropertyDocument> {
    
    String PREFIX = "biz_properties_";
    String REDIS_PREFIX = "es_indies:properties:";
    String dateFormat = "yyyy-MM-dd HH:mm:ss||yyyy-MM-dd||epoch_millis";
    
    /**
     * 获取所有属性消息的索引名称
     * properties_{productId}_alias
     */
    Supplier1<String, String> getAndFormatIndexNameAlias = productId ->
            PREFIX.concat(productId).concat(StrUtil.UNDERLINE).concat("alias");
    
    /**
     * 格式化并返回索引名称
     * properties_{productId}_{yyyy_MM}
     */
    Supplier1<String, String> getAndFormatIndexNameSupplier = productId ->
            PREFIX.concat(productId).concat(StrUtil.UNDERLINE)
                    .concat(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy_MM")));
    
    /**
     * 格式化并返回索引名称
     * properties_{productId}_{yyyy_MM}
     */
    Supplier2<String, Long, LocalDateTime> getAndFormatIndexNameSupplier1 = (Long productId, LocalDateTime datetime) ->
            PREFIX.concat(String.valueOf(productId)).concat(StrUtil.UNDERLINE)
                    .concat(datetime.format(DateTimeFormatter.ofPattern("yyyy_MM")));
    
    /**
     * 格式化并返回索引名称
     * properties_{productId}_{yyyy_MM}
     */
    Supplier2<String, String, LocalDateTime> getAndFormatIndexNameSupplier2 =
            (String productId, LocalDateTime datetime) -> PREFIX
                    .concat(productId).concat(StrUtil.UNDERLINE)
                    .concat(datetime.format(DateTimeFormatter.ofPattern("yyyy_MM")));
    
    /**
     * 检查并创建索引
     * @param getNameSupplier 索引名称(完整的索引)
     * @param productIdSupplier 获取产品编号，此处为 productId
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
                                    Function<LambdaEsIndexWrapper<PropertyDocument>, Boolean> createIndex) {
        // 保证索引存在，并缓存索引信息，10分钟过期
        String indexName = getNameSupplier.get();
        if (!checkRedisExists.get(REDIS_PREFIX + indexName)) {
            // 检查 ES 中是否存在当前索引
            if (checkEsIndexExists.get(indexName)) {
                setAndExpiredForRedis.get(REDIS_PREFIX + indexName, Byte.MAX_VALUE, 600L);
            } else {
                LambdaEsIndexWrapper<PropertyDocument> indexWrapper = new LambdaEsIndexWrapper<>();
                indexWrapper.indexName(indexName);
                indexWrapper.createAlias(getAndFormatIndexNameAlias.get(productIdSupplier.get()));
                indexWrapper.mapping(PropertyDocument::getLogId, FieldType.KEYWORD)
                        .mapping(PropertyDocument::getDeviceId, FieldType.KEYWORD_TEXT)
                        .mapping(PropertyDocument::getProperty, FieldType.KEYWORD_TEXT)
                        .mapping(PropertyDocument::getNumberValue, FieldType.DOUBLE)
                        .mapping(PropertyDocument::getValue, FieldType.TEXT)
                        .mapping(PropertyDocument::getTimestamp, FieldType.DATE, dateFormat)
                        .mapping(PropertyDocument::getCreateTime, FieldType.DATE, dateFormat);
                indexWrapper.settings(3, 0);
                createIndex.apply(indexWrapper);
            }
        }
    }
}
