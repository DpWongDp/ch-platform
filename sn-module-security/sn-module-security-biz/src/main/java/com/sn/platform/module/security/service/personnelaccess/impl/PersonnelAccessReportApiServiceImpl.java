package com.sn.platform.module.security.service.personnelaccess.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.common.util.json.JsonUtils;
import com.sn.platform.framework.es.doc.PersonnelAccessRecordDocument;
import com.sn.platform.framework.es.mapper.PersonnelAccessRecordMapper;
import com.sn.platform.module.security.api.personnelaccess.dto.req.ComeGoByDayReqDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoByDayRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoStatisticsRespDTO;
import com.sn.platform.module.security.enums.personnelaccess.PersonnelAccessTypeEnum;
import com.sn.platform.module.security.enums.personnelaccess.PersonnelTypeEnum;
import com.sn.platform.module.security.service.personnelaccess.PersonnelAccessReportApiService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.dromara.easyes.core.toolkit.FieldUtils;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.bucket.histogram.DateHistogramInterval;
import org.elasticsearch.search.aggregations.bucket.histogram.LongBounds;
import org.elasticsearch.search.aggregations.bucket.histogram.ParsedDateHistogram;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.springframework.stereotype.Service;

import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 人员通行报表api Service实现类
 * @date 2025/1/3
 */
@Slf4j
@Service
public class PersonnelAccessReportApiServiceImpl implements PersonnelAccessReportApiService {

    @Resource
    private PersonnelAccessRecordMapper personnelAccessRecordMapper;

    @Override
    public ComeGoStatisticsRespDTO getComeGoStatisticsByDeviceIdList(List<String> deviceIdList) {
        //数据准备
        ComeGoStatisticsRespDTO result = ComeGoStatisticsRespDTO.of();
        if(CollUtil.isEmpty(deviceIdList)){
            return result;
        }
        //分类别查询并统计
        //访客出园人数
        Long visitorGo = getRecordCount(
                deviceIdList,
                PersonnelAccessTypeEnum.EXIT.getCode(),
                PersonnelTypeEnum.VISITOR.getCode()
        );
        result.setVisitorGo(visitorGo);
        //内部人员出园人数
        Long insiderGo = getRecordCount(
                deviceIdList,
                PersonnelAccessTypeEnum.EXIT.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode()
        );
        result.setInsiderGo(insiderGo);
        //访客入园人数
        Long visitorCome = getRecordCount(
                deviceIdList,
                PersonnelAccessTypeEnum.ENTER.getCode(),
                PersonnelTypeEnum.VISITOR.getCode()
        );
        result.setVisitorCome(visitorCome);
        //内部人员入园人数
        Long insiderCome = getRecordCount(
                deviceIdList,
                PersonnelAccessTypeEnum.ENTER.getCode(),
                PersonnelTypeEnum.PARK_PERSONNEL.getCode()
        );
        //总出入人数(前四者相加)
        result.setTotal(visitorGo + insiderGo + visitorCome + insiderCome);
        return result;
    }

    @Override
    public List<ComeGoByDayRespDTO> countComeGoByDay(ComeGoByDayReqDTO reqDTO) {
        //使用日期直方图统计
        List<ComeGoByDayRespDTO> result = new ArrayList<>();
        String indexName = PersonnelAccessRecordMapper.getAndFormatIndexNameAlias.get();
        if (personnelAccessRecordMapper.existsIndex(indexName)){
            //过滤条件
            LambdaEsQueryWrapper<PersonnelAccessRecordDocument> queryWrapper = new LambdaEsQueryWrapper<PersonnelAccessRecordDocument>()
                    .indexName(indexName)
                    .eq(PersonnelAccessRecordDocument::getAccessType, reqDTO.getAccessType())
                    .eq(PersonnelAccessRecordDocument::getPersonnelType, reqDTO.getPersonnelType())
                    .between(PersonnelAccessRecordDocument::getAccessTime,
                            LocalDateTimeUtils.getTimestamp(reqDTO.getStartTime()),
                            LocalDateTimeUtils.getTimestamp(reqDTO.getEndTime()));
            //构建聚合条件
            SearchSourceBuilder searchSourceBuilder = personnelAccessRecordMapper.getSearchSourceBuilder(queryWrapper);
            searchSourceBuilder.aggregation(
                    AggregationBuilders.dateHistogram("dateHistogram")
                            .field(StrUtil.toUnderlineCase(FieldUtils.val(PersonnelAccessRecordDocument::getAccessTime)))
                            .calendarInterval(DateHistogramInterval.DAY)
                            .minDocCount(0)
                            .timeZone(ZoneId.of("Asia/Shanghai"))
                            .extendedBounds(
                                    new LongBounds(
                                            LocalDateTimeUtils.getTimestamp(reqDTO.getStartTime()),
                                            LocalDateTimeUtils.getTimestamp(reqDTO.getEndTime())
                                    )
                            )
            );
            queryWrapper.setSearchSourceBuilder(searchSourceBuilder);
            try{
                //执行查询
                SearchResponse response = personnelAccessRecordMapper.search(queryWrapper);
                ParsedDateHistogram dateHistogram = (ParsedDateHistogram) response.getAggregations().asMap().get("dateHistogram");
                if (ObjectUtil.isNotEmpty(dateHistogram)){
                    dateHistogram.getBuckets().forEach(
                            bucket -> {
                                ComeGoByDayRespDTO groupResp = ComeGoByDayRespDTO.builder()
                                        .label(bucket.getKeyAsString())
                                        .value(bucket.getDocCount()).build();
                                result.add(groupResp);
                            }
                    );
                }
            }catch (Exception e){
                log.error("[countComeGoByDay]-人员通行数量日期直方图(日)获取失败，异常信息为：[{}],请求对象[{}]",
                        e.getMessage(),
                        JsonUtils.toJsonString(reqDTO));
                throw exception("人员通行按日统计获取失败");
            }
        }
        return result;
    }

    /**
     * 按过滤条件统计人员通信记录数
     * @param deviceIdList 设备id集合
     * @param accessType 通行类型(0:出;1:进)
     * @param personnelType 人员类型(0:园区普通人员;1:外部访客)
     * @return 匹配数量
     */
    private Long getRecordCount(List<String> deviceIdList, Integer accessType, Integer personnelType){
        String indexName = PersonnelAccessRecordMapper.getAndFormatIndexNameAlias.get();
        //校验索引存在性
        if(personnelAccessRecordMapper.existsIndex(indexName)){
            //过滤条件
            LambdaEsQueryWrapper<PersonnelAccessRecordDocument> queryWrapper =
                    new LambdaEsQueryWrapper<PersonnelAccessRecordDocument>()
                            .indexName(indexName);
            //设备处理
            if (CollUtil.isNotEmpty(deviceIdList)) {
                queryWrapper.in(PersonnelAccessRecordDocument::getDeviceId, deviceIdList);
            }
            //通行类型处理
            if (ObjectUtil.isNotNull(accessType)) {
                queryWrapper.eq(PersonnelAccessRecordDocument::getAccessType, accessType);
            }
            //人员类型处理
            if (ObjectUtil.isNotNull(personnelType)) {
                queryWrapper.eq(PersonnelAccessRecordDocument::getPersonnelType, personnelType);
            }
            //查询
            return personnelAccessRecordMapper.selectCount(queryWrapper);
        }
        return 0L;
    }
}
