package com.sn.platform.module.security.service.personnelaccess.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.common.util.json.JsonUtils;
import com.sn.platform.framework.es.doc.PersonnelAccessRecordDocument;
import com.sn.platform.framework.es.mapper.PersonnelAccessRecordMapper;
import com.sn.platform.module.security.api.personnelaccess.dto.req.ComeGoIntervalReqDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoIntervalRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoStatisticsRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.PersonnelAccessPageRespDTO;
import com.sn.platform.module.security.enums.personnelaccess.PersonnelAccessTypeEnum;
import com.sn.platform.module.security.enums.personnelaccess.PersonnelTypeEnum;
import com.sn.platform.module.security.service.personnelaccess.PersonnelAccessReportApiService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.biz.EsPageInfo;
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
import java.util.stream.Collectors;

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
    public List<ComeGoIntervalRespDTO> countComeGoByHour(ComeGoIntervalReqDTO reqDTO) {
        //入参数据校验(起止时间和间隔类型)
        if (ObjectUtil.isNull(reqDTO)
                || ObjectUtil.isNull(reqDTO.getStartTime())
                || ObjectUtil.isNull(reqDTO.getEndTime())
                || ObjectUtil.isNull(reqDTO.getInterval())) {
            return null;
        }
        //使用日期直方图统计
        List<ComeGoIntervalRespDTO> result = new ArrayList<>();
        String indexName = PersonnelAccessRecordMapper.getAndFormatIndexNameAlias.get();
        if (personnelAccessRecordMapper.existsIndex(indexName)){
            //过滤条件
            LambdaEsQueryWrapper<PersonnelAccessRecordDocument> queryWrapper = new LambdaEsQueryWrapper<PersonnelAccessRecordDocument>()
                    .indexName(indexName)
                    .between(PersonnelAccessRecordDocument::getAccessTime,
                            LocalDateTimeUtils.getTimestamp(reqDTO.getStartTime()),
                            LocalDateTimeUtils.getTimestamp(reqDTO.getEndTime()));

            //进出类型
            if (ObjectUtil.isNotNull(reqDTO.getAccessType())){
                queryWrapper.eq(PersonnelAccessRecordDocument::getAccessType, reqDTO.getAccessType());
            }
            //人员类型
            if (ObjectUtil.isNotNull(reqDTO.getPersonnelType())){
                queryWrapper.eq(PersonnelAccessRecordDocument::getPersonnelType, reqDTO.getPersonnelType());
            }
            //设备id集合
            if (CollUtil.isNotEmpty(reqDTO.getDeviceIdList())){
                queryWrapper.in(PersonnelAccessRecordDocument::getDeviceId, reqDTO.getDeviceIdList());
            }
            //间隔
            Integer interval = reqDTO.getInterval();
            DateHistogramInterval dateHistogramInterval = null;
            if (0 == interval){
                //时
                dateHistogramInterval = DateHistogramInterval.HOUR;
            }else if (1 == interval){
                dateHistogramInterval = DateHistogramInterval.DAY;
            }else if (2 == interval){
                dateHistogramInterval = DateHistogramInterval.WEEK;
            }else if (3 == interval){
                dateHistogramInterval = DateHistogramInterval.MONTH;
            }else if (4 == interval){
                dateHistogramInterval = DateHistogramInterval.QUARTER;
            }else if (5 == interval){
                dateHistogramInterval = DateHistogramInterval.YEAR;
            }else {
                //需要指定，不指定或者指定的不匹配则按日为间隔
                dateHistogramInterval = DateHistogramInterval.DAY;
            }
            //构建聚合条件
            SearchSourceBuilder searchSourceBuilder = personnelAccessRecordMapper.getSearchSourceBuilder(queryWrapper);
            searchSourceBuilder.aggregation(
                    AggregationBuilders.dateHistogram("dateHistogram")
                            .field(StrUtil.toUnderlineCase(FieldUtils.val(PersonnelAccessRecordDocument::getAccessTime)))
                            .calendarInterval(dateHistogramInterval)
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
                                ComeGoIntervalRespDTO groupResp = ComeGoIntervalRespDTO.builder()
                                        .label(bucket.getKeyAsString())
                                        .value(bucket.getDocCount()).build();
                                result.add(groupResp);
                            }
                    );
                }
            }catch (Exception e){
                log.error("[countComeGoInterval]-人员通行数量日期直方图获取失败，异常信息为：[{}],请求对象[{}]",
                        e.getMessage(),
                        JsonUtils.toJsonString(reqDTO));
                throw exception("人员通行数量日期直方图获取失败!");
            }
        }
        return result;
    }

    @Override
    public PageResult<PersonnelAccessPageRespDTO> getPersonnelPageDESC(int pageNo, int pageSize) {
        //响应数据准备
        PageResult<PersonnelAccessPageRespDTO> pageResult = new PageResult<>();
        pageResult.setList(List.of());
        pageResult.setTotal(0L);
        //获取索引
        String indexName = PersonnelAccessRecordMapper.getAndFormatIndexNameAlias.get();
        //校验存在性
        if (personnelAccessRecordMapper.existsIndex(indexName)){
            //设置过滤条件(按时间降序)
            LambdaEsQueryWrapper<PersonnelAccessRecordDocument> queryWrapper =
                    new LambdaEsQueryWrapper<PersonnelAccessRecordDocument>()
                            .indexName(indexName)
                            .orderByDesc(PersonnelAccessRecordDocument::getAccessTime);
            //执行分页查询
            EsPageInfo<PersonnelAccessRecordDocument> personnelAccessEsPageInfo =
                    personnelAccessRecordMapper.pageQuery(queryWrapper, pageNo, pageSize);
            //响应数据处理
            if (ObjectUtil.isNotNull(personnelAccessEsPageInfo) && CollUtil.isNotEmpty(personnelAccessEsPageInfo.getList())){
                List<PersonnelAccessRecordDocument> list = personnelAccessEsPageInfo.getList();
                long total = personnelAccessEsPageInfo.getTotal();
                //结果对象包装
                List<PersonnelAccessPageRespDTO> result = list.stream()
                        .map(document -> {
                            PersonnelAccessPageRespDTO respVO = BeanUtil.toBean(document, PersonnelAccessPageRespDTO.class);
                            respVO.setId(document.getLogId());
                            return respVO;
                        })
                        .collect(Collectors.toList());
                pageResult.setList(result);
                pageResult.setTotal(total);
            }
        }
        return pageResult;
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
