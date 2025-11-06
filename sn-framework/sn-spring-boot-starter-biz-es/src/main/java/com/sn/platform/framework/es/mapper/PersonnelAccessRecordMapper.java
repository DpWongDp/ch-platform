package com.sn.platform.framework.es.mapper;

import cn.hutool.core.lang.func.Supplier1;
import cn.hutool.core.lang.func.Supplier3;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.es.doc.PersonnelAccessRecordDocument;
import org.dromara.easyes.annotation.rely.FieldType;
import org.dromara.easyes.core.conditions.index.LambdaEsIndexWrapper;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.dromara.easyes.core.kernel.BaseEsMapper;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 人员通行记录 es mapper
 * @date 2024/11/7
 */
public interface PersonnelAccessRecordMapper extends BaseEsMapper<PersonnelAccessRecordDocument> {

    String PREFIX = "biz_personnel_access_logs";

    String REDIS_PREFIX = "es_indies:personnel_access:";

    String dateFormat = "yyyy-MM-dd HH:mm:ss||yyyy-MM-dd||epoch_millis";

    /**
     * 获取所有人员通行记录日志的索引名称
     * biz_personnel_access_logs_alias
     */
    Supplier<String> getAndFormatIndexNameAlias = () ->
            PREFIX.concat(StrUtil.UNDERLINE).concat("alias");

    /**
     * 格式化并返回索引名称
     * biz_personnel_access_logs_{yyyy_MM}
     */
    Supplier<String> getAndFormatIndexNameSupplier = () ->
            PREFIX.concat(StrUtil.UNDERLINE).concat(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy_MM")));

    /**
     * 格式化并返回索引名称
     * biz_personnel_access_logs_{yyyy_MM}
     */
    Supplier1<String, LocalDateTime> getAndFormatIndexNameSupplier1 = (LocalDateTime datetime) ->
            PREFIX.concat(StrUtil.UNDERLINE).concat(datetime.format(DateTimeFormatter.ofPattern("yyyy_MM")));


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
                                    Function<LambdaEsIndexWrapper<PersonnelAccessRecordDocument>, Boolean> createIndex) {
        // 保证索引存在，并缓存索引信息，10分钟过期
        String indexName = getNameSupplier.get();
        if (!checkRedisExists.get(REDIS_PREFIX + indexName)) {
            // 检查 ES 中是否存在当前索引
            if (checkEsIndexExists.get(indexName)) {
                setAndExpiredForRedis.get(REDIS_PREFIX + indexName, Byte.MAX_VALUE, 600L);
            } else {
                LambdaEsIndexWrapper<PersonnelAccessRecordDocument> indexWrapper = new LambdaEsIndexWrapper<>();
                indexWrapper.indexName(indexName);
                indexWrapper.createAlias(getAndFormatIndexNameAlias.get());
                indexWrapper.settings(3, 0);
                indexWrapper.mapping(PersonnelAccessRecordDocument::getLogId, FieldType.KEYWORD)
                        .mapping(PersonnelAccessRecordDocument::getBusinessId, FieldType.KEYWORD_TEXT)
                        .mapping(PersonnelAccessRecordDocument::getPersonnelName,FieldType.KEYWORD_TEXT)
                        .mapping(PersonnelAccessRecordDocument::getPersonnelType,FieldType.KEYWORD_TEXT)
                        .mapping(PersonnelAccessRecordDocument::getOrganizationName,FieldType.KEYWORD_TEXT)
                        .mapping(PersonnelAccessRecordDocument::getProductId,FieldType.KEYWORD_TEXT)
                        .mapping(PersonnelAccessRecordDocument::getDeviceId,FieldType.KEYWORD_TEXT)
                        .mapping(PersonnelAccessRecordDocument::getThirdId,FieldType.KEYWORD_TEXT)
                        .mapping(PersonnelAccessRecordDocument::getDeviceName,FieldType.KEYWORD_TEXT)
                        .mapping(PersonnelAccessRecordDocument::getProductType,FieldType.KEYWORD_TEXT)
                        .mapping(PersonnelAccessRecordDocument::getAccessTime,FieldType.DATE, dateFormat)
                        .mapping(PersonnelAccessRecordDocument::getAccessLocation,FieldType.KEYWORD_TEXT)
                        .mapping(PersonnelAccessRecordDocument::getPictureUrl,FieldType.TEXT)
                        .mapping(PersonnelAccessRecordDocument::getAccessType,FieldType.KEYWORD_TEXT)
                        .mapping(PersonnelAccessRecordDocument::getTimestamp,FieldType.DATE,dateFormat)
                        .mapping(PersonnelAccessRecordDocument::getCreateTime,FieldType.DATE,dateFormat)
                        .mapping(PersonnelAccessRecordDocument::getTenantId,FieldType.KEYWORD_TEXT);
                createIndex.apply(indexWrapper);
            }
        }
    }

    /**
     * 根据人员姓名和部门组合去重统计人数
     */
    default Long selectDistinctPersonCount(LambdaEsQueryWrapper<PersonnelAccessRecordDocument> wrapper) {
        wrapper.select(PersonnelAccessRecordDocument::getPersonnelName,
                PersonnelAccessRecordDocument::getOrganizationName);

        List<PersonnelAccessRecordDocument> records = selectList(wrapper);

        return records.stream()
                .filter(record -> record.getPersonnelName() != null)
                .map(record -> record.getPersonnelName() + "|" +
                        (record.getOrganizationName() != null ? record.getOrganizationName() : "") + "|" +
                        (record.getPersonnelType() != null? record.getPersonnelType(): ""))
                .distinct()
                .count();
    }
}
