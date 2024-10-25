package com.sn.platform.framework.es.mapper;

import cn.hutool.core.lang.func.Supplier1;
import cn.hutool.core.lang.func.Supplier3;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.es.doc.CarRecordDocument;
import org.dromara.easyes.annotation.rely.FieldType;
import org.dromara.easyes.core.conditions.index.LambdaEsIndexWrapper;
import org.dromara.easyes.core.kernel.BaseEsMapper;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * @author ZHH
 * @description 车辆通行记录 消息 mapper
 * @date 2024/7/22 13:36
 */
public interface CarRecordDocumentMapper extends BaseEsMapper<CarRecordDocument> {

    String PREFIX = "biz_car_record_logs_";
    String REDIS_PREFIX = "es_indies:car_record:";
    String dateFormat = "yyyy-MM-dd HH:mm:ss||yyyy-MM-dd||epoch_millis";

    /**
     * 获取所有设备日志的索引名称
     * car_record_logs_alias
     */
    Supplier<String> getAndFormatIndexNameAlias = () ->
            PREFIX.concat(StrUtil.UNDERLINE).concat("alias");

    /**
     * 格式化并返回索引名称
     * car_record_logs_{yyyy_MM}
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
                                    Function<LambdaEsIndexWrapper<CarRecordDocument>, Boolean> createIndex) {
        // 保证索引存在，并缓存索引信息，10分钟过期
        //(car_record_log_{yyyy_MM})
        String indexName = getNameSupplier.get();
        if (!checkRedisExists.get(REDIS_PREFIX + indexName)) {
            // 检查 ES 中是否存在当前索引
            if (checkEsIndexExists.get(indexName)) {
                setAndExpiredForRedis.get(REDIS_PREFIX + indexName, Byte.MAX_VALUE, 600L);
            } else {
                LambdaEsIndexWrapper<CarRecordDocument> indexWrapper = new LambdaEsIndexWrapper<>();
                indexWrapper.indexName(indexName);
                indexWrapper.createAlias(getAndFormatIndexNameAlias.get());
                indexWrapper.settings(3, 0);
                indexWrapper.mapping(CarRecordDocument::getLogId, FieldType.KEYWORD)
                        .mapping(CarRecordDocument::getCarCategory, FieldType.TEXT)
//                        .mapping(CarRecordDocument::getId, FieldType.LONG)
                        .mapping(CarRecordDocument::getCarCategoryName, FieldType.TEXT)
                        .mapping(CarRecordDocument::getAswSyscode, FieldType.TEXT)
                        .mapping(CarRecordDocument::getCrossRecordSyscode, FieldType.TEXT)
                        .mapping(CarRecordDocument::getCardNo, FieldType.TEXT)
                        .mapping(CarRecordDocument::getPlateNo, FieldType.TEXT)
                        .mapping(CarRecordDocument::getCrossTime, FieldType.DATE, dateFormat)
                        .mapping(CarRecordDocument::getEntranceName, FieldType.KEYWORD_TEXT)
                        .mapping(CarRecordDocument::getRoadwaySyscode, FieldType.TEXT)
                        .mapping(CarRecordDocument::getFacePicUri, FieldType.TEXT)
                        .mapping(CarRecordDocument::getParkName, FieldType.KEYWORD_TEXT)
                        .mapping(CarRecordDocument::getParkSyscode, FieldType.TEXT)
                        .mapping(CarRecordDocument::getEntranceSyscode, FieldType.TEXT)
                        .mapping(CarRecordDocument::getRoadwayName, FieldType.KEYWORD_TEXT)
                        .mapping(CarRecordDocument::getVehicleColor, FieldType.TEXT)
                        .mapping(CarRecordDocument::getVehicleOut, FieldType.INTEGER)
                        .mapping(CarRecordDocument::getReleaseReason, FieldType.INTEGER)
                        .mapping(CarRecordDocument::getReleaseWay, FieldType.INTEGER)
                        .mapping(CarRecordDocument::getReleaseResult, FieldType.INTEGER)
                        .mapping(CarRecordDocument::getReleaseMode, FieldType.INTEGER)
                        .mapping(CarRecordDocument::getVehicleType, FieldType.INTEGER)
                        .mapping(CarRecordDocument::getVehiclePicUri, FieldType.TEXT)
                        .mapping(CarRecordDocument::getPlateColor, FieldType.INTEGER)
                        .mapping(CarRecordDocument::getPlateType, FieldType.INTEGER)
                        .mapping(CarRecordDocument::getPlateNoPicUri, FieldType.TEXT)
                        .mapping(CarRecordDocument::getDeviceId, FieldType.KEYWORD_TEXT)
                        .mapping(CarRecordDocument::getTimestamp, FieldType.DATE, dateFormat)
                        .mapping(CarRecordDocument::getCreateTime, FieldType.DATE, dateFormat);
                createIndex.apply(indexWrapper);
            }
        }
    }
}
