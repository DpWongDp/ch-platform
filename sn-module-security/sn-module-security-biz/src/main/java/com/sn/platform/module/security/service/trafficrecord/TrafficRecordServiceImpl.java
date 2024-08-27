package com.sn.platform.module.security.service.trafficrecord;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.nacos.shaded.com.google.common.collect.ImmutableMap;
import com.sn.platform.framework.common.enums.DataTypeConstants;
import com.sn.platform.framework.common.enums.DateTypeEnum;
import com.sn.platform.framework.common.pojo.echarts.Series;
import com.sn.platform.framework.common.pojo.echarts.SimpleEcharts;
import com.sn.platform.framework.common.util.date.DateOrderUtils;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.common.util.echarts.EchartsUtils;
import com.sn.platform.framework.common.util.number.IdGenerator;
import com.sn.platform.framework.es.doc.TrafficRecordDocument;
import com.sn.platform.framework.es.mapper.TrafficRecordDocumentMapper;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.security.api.common.ESScrollPageResult;
import com.sn.platform.module.security.controller.admin.trafficrecord.vo.TrafficRecordCreateReqVO;
import com.sn.platform.module.security.controller.admin.trafficrecord.vo.TrafficRecordExportReqVO;
import com.sn.platform.module.security.controller.admin.trafficrecord.vo.TrafficRecordPageReqVO;
import com.sn.platform.module.security.controller.admin.trafficrecord.vo.TrafficRecordUpdateReqVO;
import com.sn.platform.module.security.convert.trafficrecord.TrafficRecordConvert;
import com.sn.platform.module.security.dal.dataobject.trafficrecord.TrafficRecordDO;
import com.sn.platform.module.security.dal.mysql.trafficrecord.TrafficRecordMapper;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.dept.dto.DeptRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import org.apache.commons.lang.StringUtils;
import org.dromara.easyes.core.biz.EsPageInfo;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.dromara.easyes.core.toolkit.FieldUtils;
import org.elasticsearch.action.search.ClearScrollRequest;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.action.search.SearchScrollRequest;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.core.TimeValue;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.QueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.Scroll;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.elasticsearch.search.sort.FieldSortBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.TRAFFIC_RECORD_NOT_EXISTS;

/**
 * 通行记录 Service 实现类
 *
 * @author ZhangHH
 */
@Service
@Validated
public class TrafficRecordServiceImpl implements TrafficRecordService {

    @Resource
    private TrafficRecordMapper trafficRecordMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Autowired
    private DeptApi deptApi;

    @Autowired
    private DeviceApi deviceApi;

    @Resource
    private RedisUtil redisUtil;

    @Resource
    private TrafficRecordDocumentMapper trafficRecordDocumentMapper;

    private DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private DateTimeFormatter dayFormatter = DateTimeFormatter.ofPattern("MM-dd");
    private DateTimeFormatter hourFormatter = DateTimeFormatter.ofPattern("HH:00");

    private static String HTTPS = "https://";

    private static String HTTP = "http://";

    private static final String START_TIME = "startTime";

    private static final String END_TIME = "endTime";

    @Override
    public String createTrafficRecord(TrafficRecordCreateReqVO createReqVO) {
        // 插入
        TrafficRecordDO trafficRecord = TrafficRecordConvert.INSTANCE.convert(createReqVO);
        boolean repeat = validateTrafficRecordRepeat(trafficRecord.getId());
        if (repeat) {
            return "";
        }
        if (StringUtils.isNotBlank(createReqVO.getDoorIndexCode())) {
            DeviceQueryRespDTO queryRespDTO = new DeviceQueryRespDTO();
            queryRespDTO.setThirdId(createReqVO.getDoorIndexCode());
            DeviceRespDTO deviceRespDTO = deviceApi.getByDeviceCode(queryRespDTO).getCheckedData();
            if (deviceRespDTO != null && deviceRespDTO.getId() != null) {
                trafficRecord.setDeviceId(String.valueOf(deviceRespDTO.getId()));
            }
        }
        boolean checkName = buildData(trafficRecord);
        if (checkName) {
            return "";
        }
        trafficRecord.setId(IdGenerator.getGeneratorId());
        trafficRecordMapper.insert(trafficRecord);
        // 返回
        return trafficRecord.getId();
    }

    private boolean buildData(TrafficRecordDO trafficRecord) {
        if (StringUtils.isNotBlank(trafficRecord.getDoorName())){
            trafficRecord.setCrossPlace(trafficRecord.getDoorName());
        }
        if (StringUtils.isNotBlank(trafficRecord.getPicUri())) {
            if (!trafficRecord.getPicUri().contains(HTTPS) && !trafficRecord.getPicUri().contains(HTTP)) {
                trafficRecord.setPicUri(HTTP.concat(trafficRecord.getPicUri()));
            }else {
                trafficRecord.setPicUri(trafficRecord.getPicUri().replace(HTTPS, HTTP));
            }
            if (trafficRecord.getPicUri().contains(":443")) {
                trafficRecord.setPicUri(trafficRecord.getPicUri().replace(":443", ""));
            }
        }
        if (StringUtils.isNotBlank(trafficRecord.getPersonName())) {
            AdminUserRespDTO admin= adminUserApi.getFromName(trafficRecord.getPersonName()).getCheckedData();
            if (admin != null && admin.getDeptId() != null) {
                trafficRecord.setPersonDeptId(String.valueOf(admin.getDeptId()));
                DeptRespDTO dept = deptApi.getDept(admin.getDeptId()).getCheckedData();
                trafficRecord.setPersonDept(String.valueOf(dept.getName()));
            }
        }else {
            return true;
        }
        if (trafficRecord.getInAndOutType() != null) {
            if (trafficRecord.getInAndOutType() != 1) {
                trafficRecord.setInAndOutType(0);
            }
        }
        trafficRecord.setEventName(trafficRecord.getId());
        return false;
    }

    @Override
    public void updateTrafficRecord(TrafficRecordUpdateReqVO updateReqVO) {
        // 校验存在
        validateTrafficRecordExists(updateReqVO.getId());
        // 更新
        TrafficRecordDocument updateObj = TrafficRecordConvert.INSTANCE.convertUpdateToDoc(updateReqVO);
        trafficRecordDocumentMapper.updateById(updateObj);
    }

    @Override
    public void deleteTrafficRecord(String id) {
        // 校验存在
        validateTrafficRecordExists(id);
        LambdaEsQueryWrapper<TrafficRecordDocument> wrapper = new LambdaEsQueryWrapper<>();
        Set<String> indexNames = new HashSet<>();
        String indexName = TrafficRecordDocumentMapper.getAndFormatIndexNameAlias.get();
        indexNames.add(indexName);
        indexNames = indexNames.stream().filter(trafficRecordDocumentMapper::existsIndex).collect(Collectors.toSet());
        if (!CollectionUtil.isEmpty(indexNames)) {
            wrapper.indexName(indexName);
            wrapper.eq(TrafficRecordDocument::getId, id);
            // 删除
            trafficRecordDocumentMapper.delete(wrapper);
        }
    }

    private void validateTrafficRecordExists(String id) {
        if (getTrafficRecord(id) == null) {
            throw exception(TRAFFIC_RECORD_NOT_EXISTS);
        }
    }

    @Override
    public TrafficRecordDO getTrafficRecord(String id) {
        //查询能源原始数据
        LambdaEsQueryWrapper<TrafficRecordDocument> wrapper = new LambdaEsQueryWrapper<>();
        Set<String> indexNames = new HashSet<>();
        String indexName = TrafficRecordDocumentMapper.getAndFormatIndexNameAlias.get();
        indexNames.add(indexName);
        indexNames = indexNames.stream().filter(trafficRecordDocumentMapper::existsIndex).collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(indexNames)) {
            return null;
        }
        wrapper.indexName(indexName);
        if (id != null) {
            wrapper.eq(TrafficRecordDocument::getId, id);
        }
        wrapper.limit(1);
        TrafficRecordDocument trafficRecordDocument = trafficRecordDocumentMapper.selectOne(wrapper);
        return TrafficRecordConvert.INSTANCE.convert(trafficRecordDocument);
//        return trafficRecordMapper.selectById(id);
    }

    @Override
    public List<TrafficRecordDO> getTrafficRecordList(Collection<String> ids) {
        //查询能源原始数据
        LambdaEsQueryWrapper<TrafficRecordDocument> wrapper = new LambdaEsQueryWrapper<>();
        Set<String> indexNames = new HashSet<>();
        String indexName = TrafficRecordDocumentMapper.getAndFormatIndexNameAlias.get();
        indexNames.add(indexName);
        indexNames = indexNames.stream().filter(trafficRecordDocumentMapper::existsIndex).collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(indexNames)) {
            return new ArrayList<>();
        }
        wrapper.indexName(indexName);
        if (ids.size() > 0) {
            wrapper.in(TrafficRecordDocument::getId, ids);
        }
        List<TrafficRecordDocument> trafficRecordDocuments = trafficRecordDocumentMapper.selectList(wrapper);
        return TrafficRecordConvert.INSTANCE.convertDocumentToDO(trafficRecordDocuments);
//        return trafficRecordMapper.selectBatchIds(ids);
    }

    @Override
    public ESScrollPageResult<TrafficRecordDO> getTrafficRecordPage(TrafficRecordPageReqVO pageReqVO) {
        ESScrollPageResult<TrafficRecordDO> result = new ESScrollPageResult<>();
        ESScrollPageResult<TrafficRecordDocument> trafficRecordPageList = trafficRecordPageList(pageReqVO, null, null);
        List<TrafficRecordDO> re = TrafficRecordConvert.INSTANCE.convertDocumentToDO(trafficRecordPageList.getList());
        result.setList(re);
        BeanUtil.copyProperties(trafficRecordPageList, result);
        return result;
//        return trafficRecordMapper.selectPage(pageReqVO);
    }

    @Override
    public List<TrafficRecordDO> getTrafficRecordList(TrafficRecordExportReqVO exportReqVO) {
        TrafficRecordPageReqVO query = new TrafficRecordPageReqVO();
        BeanUtil.copyProperties(exportReqVO, query);
        List<TrafficRecordDocument> trafficRecordList = trafficRecordList(query, null, null);
        return TrafficRecordConvert.INSTANCE.convertDocumentToDO(trafficRecordList);
//        return trafficRecordMapper.selectList(exportReqVO);
    }

    @Override
    public List<Map<String, Object>> getPersonTrafficByDay() {
        List<Map<String, Object>> list = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        String endTime = dateTimeFormatter.format(now);
        String startTime = dateTimeFormatter.format(now.minusDays(1).with(LocalTime.MAX));
        List<Map<String, Object>> personTrafficByDay = new ArrayList<>();
        personTrafficByDay = getPersonTrafficCountTime(startTime, endTime, "HH");
//        List<Map<String, Object>> personTrafficByDay = trafficRecordMapper.getPersonTrafficByDay(startTime, endTime);
        for (int i = 0; i < 24; i++) {
            Map<String, Object> map = new HashMap<>();
            int date = now.minusHours(i).getHour();
            map.put("date",hourFormatter.format(now.minusHours(i)));
            map.put("entering",0);
            map.put("leaving",0);
            for (Map<String, Object> objectMap : personTrafficByDay) {
                if(String.valueOf(date).equals(objectMap.get("xDate").toString())){
                    map.put("entering",objectMap.get("entering"));
                    map.put("leaving",objectMap.get("leaving"));
                }
            }
            list.add(map);
        }
        Collections.reverse(list);
        return list;
    }

    @Override
    public List<Map<String, Object>> getPersonTrafficByWeek() {
        List<Map<String, Object>> list = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        String endTime = dateTimeFormatter.format(now);
        String startTime = dateTimeFormatter.format(now.minusWeeks(1).with(LocalTime.MAX));
        List<Map<String, Object>> personTrafficByDay = new ArrayList<>();
        personTrafficByDay = getPersonTrafficCountTime(startTime, endTime, "dd");
//        List<Map<String, Object>> personTrafficByDay = trafficRecordMapper.getPersonTrafficByWeek(startTime, endTime);
        for (int i = 0; i < 7; i++) {
            Map<String, Object> map = new HashMap<>();
            int date = now.minusDays(i).getDayOfMonth();
            map.put("date",dayFormatter.format(now.minusDays(i)));
            map.put("entering",0);
            map.put("leaving",0);
            for (Map<String, Object> objectMap : personTrafficByDay) {
                if(String.valueOf(date).equals(objectMap.get("xDate").toString())){
                    map.put("entering",objectMap.get("entering"));
                    map.put("leaving",objectMap.get("leaving"));
                }
            }
            list.add(map);
        }
        Collections.reverse(list);
        return list;
    }

    @Override
    public SimpleEcharts countByPassTypePastTwelveMonth() {
        try {
            SimpleEcharts countByPastThirtyDay = new SimpleEcharts();
            List<Series> seriesList = new ArrayList<>();
            // 近一年(近12个月)
            List<Map<String, String>> dateListByType = DateOrderUtils.getDateListByType(DateTypeEnum.YEAR.getValue(), 0, null, null);
            //每种参数类型统计一次,并添加到List<Echarts>对象中
            Map<Integer,String> type = new HashMap<>();
            type.put(0,"离厂");
            type.put(1,"进厂");
            type.forEach((k, v) -> {
                        //取出每次的日期与对应的值
                        List<Map<String, Object>> mapList = new ArrayList<>();
                        for (Map<String, String> timeMap : dateListByType) {
                            List<TrafficRecordDocument> trafficRecordDocuments = trafficRecordList(new TrafficRecordPageReqVO().setInAndOutType(k), timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_START_TIME),
                                    timeMap.get(com.sn.platform.framework.common.enums.DataTypeConstants.KEY_END_TIME));
                            Map<String, Object> temp = new HashMap<>();
                            try {
                                temp.put("data", new SimpleDateFormat("yyyy-MM").format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(timeMap.get(DataTypeConstants.KEY_START_TIME))));
                            } catch (ParseException e) {
                                throw new RuntimeException("通行记录近一年查询时间转换报错！！");
                            }
                            temp.put("total", trafficRecordDocuments.size());
                            mapList.add(temp);
                        }
//                        List<Map<String, Object>> mapList = trafficRecordMapper.countByPassTypePastTwelveMonth(k.toString());
                        EchartsUtils.getResult(mapList, v, countByPastThirtyDay, seriesList);
                    }
            );
            //由于有多个label,设置多组纵坐标
            countByPastThirtyDay.setyAxis(seriesList);
            return countByPastThirtyDay;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Map<String, Object>> countTrafficStatisticsByTime(Map<String, Object> params) {
        List<Map<String, Object>> result = new ArrayList<>();
        if(params == null){
            params = new HashMap<>();
            //统计今日
            LocalDateTime now = LocalDateTime.now();
            String endTime = dateTimeFormatter.format(now.with(LocalTime.MAX));
            String startTime = dateTimeFormatter.format(now.with(LocalTime.MIN));
            params.put(START_TIME, startTime);
            params.put(END_TIME, endTime);
        }
        List<TrafficRecordDocument> trafficRecordDocuments = trafficRecordList(new TrafficRecordPageReqVO(), params.get(START_TIME).toString(), params.get(END_TIME).toString());
        if (trafficRecordDocuments.size() > 0) {
            Map<Integer, List<TrafficRecordDocument>> traffic = trafficRecordDocuments.stream().collect(Collectors.groupingBy(TrafficRecordDocument::getInAndOutType, Collectors.toList()));
            traffic.forEach((k, v)->{
                Map<String, Object> temp = new HashMap<>();
                temp.put("name", k);
                temp.put("value", v.size());
                result.add(temp);
            });
        }
        return result;
//        return trafficRecordMapper.countTrafficStatisticsByTime(params);
    }
    /**
    * 根据时间范围返回数据
    * @param pageReqVO 请求参数
	* @param beginTime 开始时间
	* @param endTime 结束时间
    * @return {@link List<TrafficRecordDocument>}
    * @author ZHH
    */
    public List<TrafficRecordDocument> trafficRecordList(TrafficRecordPageReqVO pageReqVO, String beginTime, String endTime) {
        // 查询
        List<TrafficRecordDocument> trafficRecordDOS = new ArrayList<>();
        //查询能源原始数据
        LambdaEsQueryWrapper<TrafficRecordDocument> wrapper = new LambdaEsQueryWrapper<>();
        Set<String> indexNames = new HashSet<>();
        String indexName = TrafficRecordDocumentMapper.getAndFormatIndexNameAlias.get();
        indexNames.add(indexName);
        indexNames = indexNames.stream().filter(trafficRecordDocumentMapper::existsIndex).collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(indexNames)) {
            return trafficRecordDOS;
        }
        wrapper.indexName(indexName);
        if (StringUtils.isNotBlank(beginTime) && StringUtils.isNotBlank(endTime)) {
            wrapper.between(TrafficRecordDocument::getEventTime, beginTime, endTime);
        }
        if (pageReqVO.getInAndOutType() != null) {
            wrapper.eq(TrafficRecordDocument::getInAndOutType, pageReqVO.getInAndOutType());
        }
        if (org.apache.commons.lang.StringUtils.isNotBlank(pageReqVO.getPersonDept())) {
            wrapper.like(TrafficRecordDocument::getPersonDept, pageReqVO.getPersonDept());
        }
        if (org.apache.commons.lang.StringUtils.isNotBlank(pageReqVO.getPersonName())) {
            wrapper.like(TrafficRecordDocument::getPersonName, pageReqVO.getPersonName());
        }
        wrapper.orderByDesc(TrafficRecordDocument::getTimestamp);
        trafficRecordDOS = trafficRecordDocumentMapper.selectList(wrapper);
        return trafficRecordDOS;
    }

    @Override
    public List<Map<String, Object>> getPersonTrafficByMonth() {
        List<Map<String, Object>> list = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        String endTime = dateTimeFormatter.format(now);
        String startTime = dateTimeFormatter.format(now.minusMonths(1).with(LocalTime.MAX));
        List<Map<String, Object>> personTrafficByDay = new ArrayList<>();
        personTrafficByDay = getPersonTrafficCountTime(startTime, endTime, "dd");
//        List<Map<String, Object>> personTrafficByDay = trafficRecordMapper.getPersonTrafficByWeek(startTime, endTime);
        for (int i = 0; i < 30; i++) {
            Map<String, Object> map = new HashMap<>();
            int date = now.minusDays(i).getDayOfMonth();
            dayFormatter.format(now.minusDays(i));
            map.put("date",dayFormatter.format(now.minusDays(i)));
            map.put("entering",0);
            map.put("leaving",0);
            for (Map<String, Object> objectMap : personTrafficByDay) {
                if(String.valueOf(date).equals(objectMap.get("xDate").toString())){
                    map.put("entering",objectMap.get("entering"));
                    map.put("leaving",objectMap.get("leaving"));
                }
            }
            list.add(map);
        }
        Collections.reverse(list);
        return list;
    }

    private List<Map<String, Object>> getPersonTrafficCountTime(String startTime, String endTime, String format) {
        List<Map<String, Object>> personTrafficByDay = new ArrayList<>();
        List<TrafficRecordDocument> trafficRecordDocuments = trafficRecordList(new TrafficRecordPageReqVO(), startTime, endTime);
        Map<String, List<TrafficRecordDocument>> traffic = trafficRecordDocuments.stream().collect(Collectors.groupingBy(tr -> tr.getEventTime().format(DateTimeFormatter.ofPattern(format))));
        //筛选日期分组
        traffic.forEach((time, dateList) -> {
            Map<String, Object> temp = new HashMap<>();
            temp.put("xDate", Integer.valueOf(time));
            //筛选进出类型分组
            Map<Integer, List<TrafficRecordDocument>> typeGroup = dateList.stream().collect(Collectors.groupingBy(TrafficRecordDocument::getInAndOutType));
            typeGroup.forEach((ty, typeList) -> {
                if (ty.equals(0)) {
                    temp.put("leaving", typeList.size());
                }
                if (ty.equals(1)) {
                    temp.put("entering", typeList.size());
                }
            });
            personTrafficByDay.add(temp);
        });
        return personTrafficByDay;
    }

    @Override
    public void createTrafficRecordBatch(List<TrafficRecordCreateReqVO> createReqVO) {
        List<TrafficRecordDO> insert = new ArrayList<>();
        // 插入
        for (TrafficRecordCreateReqVO trafficRecordCreateReqVO : createReqVO) {
            TrafficRecordDO trafficRecord = TrafficRecordConvert.INSTANCE.convert(trafficRecordCreateReqVO);
            // 校验存在
            boolean repeat = validateTrafficRecordRepeat(trafficRecord.getId());
            if (repeat) {
                continue;
            }
            if (StringUtils.isNotBlank(trafficRecordCreateReqVO.getDoorIndexCode())) {
                DeviceQueryRespDTO queryRespDTO = new DeviceQueryRespDTO();
                queryRespDTO.setThirdId(trafficRecordCreateReqVO.getDoorIndexCode());
                DeviceRespDTO deviceRespDTO = deviceApi.getByDeviceCode(queryRespDTO).getCheckedData();
                if (deviceRespDTO != null && deviceRespDTO.getId() != null) {
                    trafficRecord.setDeviceId(String.valueOf(deviceRespDTO.getId()));
                }
            }
            boolean checkName = buildData(trafficRecord);
            if (checkName) {
                continue;
            }
            trafficRecord.setId(IdGenerator.getGeneratorId());
            insert.add(trafficRecord);
        }
        if (insert.size() > 0) {
            for (TrafficRecordDO trafficRecordDO : insert) {
                //入库es
                saveMessageToES(trafficRecordDO);
            }
        }
//        trafficRecordMapper.insertBatch(insert);
    }

    /**
     * 保存当前上报数据到 ES 中
     * traffic_record_logs_* 所有物模型信息
     * 索引: traffic_record_log_{yyyy_MM}
     */
    private void saveMessageToES(TrafficRecordDO trafficRecordDO) {
        // 保证索引存在，并缓存索引信息，10分钟过期
        String indexName = TrafficRecordDocumentMapper.getAndFormatIndexNameSupplier.get(trafficRecordDO.getEventTime());
        // 检查并创建索引
        TrafficRecordDocumentMapper.checkAndCreateIndex(
                () -> indexName,
                redisUtil::hasKey,
                trafficRecordDocumentMapper::existsIndex,
                redisUtil::set,
                trafficRecordDocumentMapper::createIndex
        );
        TrafficRecordDocument trafficRecordDocument = new TrafficRecordDocument();
        String id = IdUtil.simpleUUID();
        BeanUtil.copyProperties(trafficRecordDO, trafficRecordDocument);
        trafficRecordDocument.setLogId(id);
        trafficRecordDocument.setCreateTime(LocalDateTimeUtils.now());
        trafficRecordDocument.setTimestamp(LocalDateTimeUtils.getTimestamp(LocalDateTimeUtils.now()));
        if (trafficRecordDO.getEventTime() != null) {
            trafficRecordDocument.setTimestamp(LocalDateTimeUtils.getTimestamp(trafficRecordDO.getEventTime()));
            trafficRecordDocument.setCreateTime(trafficRecordDO.getEventTime());
        }
//        // fix 测试数据默认添加
//        trafficRecordDocument.setPersonDept(RandomStringUtils.randomAlphanumeric(5));
//        Random random = new Random();
//        trafficRecordDocument.setInAndOutType(random.nextInt(2));
//        trafficRecordDocument.setUserType(random.nextInt(3) + 1);
//        // fix
        // 保存到 ES(traffic_record_log_{yyyy_MM})
        trafficRecordDocumentMapper.insert(trafficRecordDocument, indexName);
    }

    @Override
    public void updateTrafficRecordBatch(List<TrafficRecordUpdateReqVO> updateReqVO) {
        List<TrafficRecordDO> update = new ArrayList<>();
        // 插入
        for (TrafficRecordUpdateReqVO updateReqVO1 : updateReqVO) {
            // 校验存在
            validateTrafficRecordExists(updateReqVO1.getId());
            TrafficRecordDO trafficRecord = TrafficRecordConvert.INSTANCE.convert(updateReqVO1);
            update.add(trafficRecord);
        }
        // 更新
        trafficRecordMapper.updateBatch(update);
    }

    @Override
    public TrafficRecordDO getTheLatestData() {
        //查询能源原始数据
        LambdaEsQueryWrapper<TrafficRecordDocument> wrapper = new LambdaEsQueryWrapper<>();
        Set<String> indexNames = new HashSet<>();
        String indexName = TrafficRecordDocumentMapper.getAndFormatIndexNameAlias.get();
        indexNames.add(indexName);
        indexNames = indexNames.stream().filter(trafficRecordDocumentMapper::existsIndex).collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(indexNames)) {
            return null;
        }
        wrapper.indexName(indexName);
        wrapper.orderByDesc(TrafficRecordDocument::getEventTime);
        wrapper.limit(1);
        return TrafficRecordConvert.INSTANCE.convert(trafficRecordDocumentMapper.selectOne(wrapper));
//        return trafficRecordMapper.getTheLatestData();
    }

    @Override
    public void deleteTrafficRecordBatch(String ids) {
        if (StringUtils.isNotEmpty(ids)) {
            for (String id : ids.split(",")) {
                // 校验存在
                validateTrafficRecordExists(id);
                // 删除
                trafficRecordMapper.deleteById(id);
            }
        }
    }

    private boolean validateTrafficRecordRepeat(String id) {
        LambdaEsQueryWrapper<TrafficRecordDocument> wrapper = new LambdaEsQueryWrapper<>();
        Set<String> indexNames = new HashSet<>();
        String indexName = TrafficRecordDocumentMapper.getAndFormatIndexNameAlias.get();
        indexNames.add(indexName);
        indexNames = indexNames.stream().filter(trafficRecordDocumentMapper::existsIndex).collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(indexNames)) {
            return false;
        }
        wrapper.indexName(indexName);
        wrapper.eq(TrafficRecordDocument::getEventName, id);
        List<TrafficRecordDocument> trafficRecordDOS = trafficRecordDocumentMapper.selectList(wrapper);
        if (trafficRecordDOS.size() > 0) {
            return true;
        }
        return false;
    }


    /**
     * 根据时间范围返回数据
     * @param pageReqVO 请求参数
     * @param beginTime 开始时间
     * @param endTime 结束时间
     * @return {@link List<   TrafficRecordDocument  >}
     * @author ZHH
     */
    @Override
    public ESScrollPageResult<TrafficRecordDocument> trafficRecordPageList(TrafficRecordPageReqVO pageReqVO, String beginTime, String endTime) {
        // 查询
        ESScrollPageResult<TrafficRecordDocument> trafficRecordDOS = new ESScrollPageResult<>();
        BoolQueryBuilder boolQueryBuilder = QueryBuilders.boolQuery();
        //查询能源原始数据
        LambdaEsQueryWrapper<TrafficRecordDocument> wrapper = new LambdaEsQueryWrapper<>();
        Set<String> indexNames = new HashSet<>();
        String indexName = TrafficRecordDocumentMapper.getAndFormatIndexNameAlias.get();
        indexNames.add(indexName);
        indexNames = indexNames.stream().filter(trafficRecordDocumentMapper::existsIndex).collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(indexNames)) {
            return trafficRecordDOS;
        }
        wrapper.indexName(indexName);
        if (org.apache.commons.lang.StringUtils.isNotBlank(beginTime) && org.apache.commons.lang.StringUtils.isNotBlank(endTime)) {
            wrapper.between(TrafficRecordDocument::getEventTime, beginTime, endTime);
            boolQueryBuilder.must(
                    QueryBuilders.rangeQuery(StrUtil.toUnderlineCase(FieldUtils.val(TrafficRecordDocument::getEventTime)))
                            .from(beginTime)
                            .to(endTime)
                    );
        }
        if (pageReqVO.getInAndOutType() != null) {
            wrapper.eq(TrafficRecordDocument::getInAndOutType, pageReqVO.getInAndOutType());
            boolQueryBuilder.must(
                    QueryBuilders.termQuery(
                            StrUtil.toUnderlineCase(FieldUtils.val(TrafficRecordDocument::getInAndOutType)),
                            Integer.parseInt(pageReqVO.getInAndOutType().toString()))
            );
        }
        if (org.apache.commons.lang.StringUtils.isNotBlank(pageReqVO.getPersonDept())) {
            wrapper.like(TrafficRecordDocument::getPersonDept, pageReqVO.getPersonDept());
            boolQueryBuilder.must(
                    QueryBuilders.fuzzyQuery(
                            StrUtil.toUnderlineCase(FieldUtils.val(TrafficRecordDocument::getPersonDept)),
                            pageReqVO.getPersonDept())
            );
        }
        if (org.apache.commons.lang.StringUtils.isNotBlank(pageReqVO.getPersonName())) {
            wrapper.like(TrafficRecordDocument::getPersonName, pageReqVO.getPersonName());
            boolQueryBuilder.must(
                    QueryBuilders.fuzzyQuery(
                            StrUtil.toUnderlineCase(FieldUtils.val(TrafficRecordDocument::getPersonName)),
                            pageReqVO.getPersonName())
            );
        }
        if (pageReqVO.getEventTime() != null && pageReqVO.getEventTime().length > 0) {
            String begin = pageReqVO.getEventTime()[0].format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String end = pageReqVO.getEventTime()[1].format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            wrapper.between(TrafficRecordDocument::getEventTime, begin, end);
            boolQueryBuilder.must(
                    QueryBuilders.rangeQuery(StrUtil.toUnderlineCase(FieldUtils.val(TrafficRecordDocument::getEventTime)))
                            .from(beginTime)
                            .to(endTime)
            );
        }
        wrapper.size(pageReqVO.getPageSize());
//        wrapper.orderByAsc(TrafficRecordDocument::getLogId);
//        Map scroll = getScroll(indexName, pageReqVO.getScrollId(), boolQueryBuilder, pageReqVO.getPageSize());
//        ESScrollPageResult result = new ESScrollPageResult();
//        result.setList(convertListMapToObjects((List<Map<String, Object>>) scroll.get("list")));
//        result.setPageSize(pageReqVO.getPageSize());
//        result.setTotal(Integer.valueOf(scroll.get("total").toString()));
//        result.setScrollId(scroll.get("scrollId").toString());
//        result.setPages(pageReqVO.getPageNo());
        wrapper.orderByDesc(TrafficRecordDocument::getTimestamp);
        EsPageInfo<TrafficRecordDocument> trafficRecordDocumentEsPageInfo = trafficRecordDocumentMapper.pageQuery(wrapper, pageReqVO.getPageNo(), pageReqVO.getPageSize());
        trafficRecordDOS.setList(trafficRecordDocumentEsPageInfo.getList());
        trafficRecordDOS.setPageSize(pageReqVO.getPageSize());
        if (trafficRecordDocumentEsPageInfo.getTotal() > 10000) {
            trafficRecordDOS.setTotal(10000);
            trafficRecordDOS.setPages(10000/pageReqVO.getPageSize());
        }else {
            trafficRecordDOS.setTotal(trafficRecordDocumentEsPageInfo.getTotal());
            trafficRecordDOS.setPages(trafficRecordDocumentEsPageInfo.getPages());
        }
        return trafficRecordDOS;
    }

    public static List<TrafficRecordDocument> convertListMapToObjects(List<Map<String, Object>> listMaps) {
        return listMaps.stream()
                .map(map -> {
                    // 假设map中包含key1和key2，并且它们的值类型正确
                    String s = JSON.toJSONString(map);
                    return JSON.parseObject(s, TrafficRecordDocument.class);
                })
                .collect(Collectors.toList());
    }

    @Autowired
    private RestHighLevelClient restHighLevelClient;

    public Map<String, Object> getScroll(String index, String scrollId, QueryBuilder query, Integer pageSize) {
        //检索条件
        SearchResponse searchResponse = null;
        //scrollId为空表示第一次滚动
        if (StringUtils.isBlank(scrollId)) {
            //第一次滚动保持时间
            final long fristKeepMinutes = 2;
            searchResponse = firstScroll(index, query, null, pageSize, fristKeepMinutes);
        } else {
            final long scrollKeepMinutes = 1;
            searchResponse = manyTimesScroll(scrollId, scrollKeepMinutes);
        }
        return ElasticsearchResponseResultBuilder(searchResponse);
    }

    /**
     * 第一次滚动
     *
     * @param index        索引（可以使用通配符）
     * @param queryBuilder 查询条件
     * @param size         滚动页大小
     * @param keepAlive    滚动保持时间，单位：分钟
     **/
    private SearchResponse firstScroll(String index, QueryBuilder queryBuilder, FieldSortBuilder order, int size, long keepAlive) {

        SearchRequest searchRequest = new SearchRequest(index);

        SearchSourceBuilder searchSourceBuilder = new SearchSourceBuilder();
        searchSourceBuilder.size(size);
        if (queryBuilder != null) searchSourceBuilder.query(queryBuilder);
        if (order != null) searchSourceBuilder.sort(order);
        searchRequest.source(searchSourceBuilder);

        Scroll scroll = new Scroll(TimeValue.timeValueMinutes(keepAlive));
        searchRequest.scroll(scroll);
        SearchResponse response = null;
        try {
            response = restHighLevelClient.search(searchRequest, RequestOptions.DEFAULT);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return response;
    }

    /**
     * 第二次+ 滚动
     *
     * @param scrollId  滚动id。es根据此id继续滚动
     * @param keepAlive 更新滚动时间，单位：分钟
     */
    private SearchResponse manyTimesScroll(String scrollId, long keepAlive) {
        SearchScrollRequest scrollRequest = new SearchScrollRequest(scrollId);
        scrollRequest.scroll(TimeValue.timeValueMinutes(keepAlive));
        SearchResponse response = null;
        try {
            //根据上次的滚动参数继续滚动查询，不需要重新设置
            response = restHighLevelClient.scroll(scrollRequest, RequestOptions.DEFAULT);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return response;
    }

    /**
     * 结果封装
     */
    private Map<String, Object> ElasticsearchResponseResultBuilder(SearchResponse response) {
        if (response == null) {
            return null;
        }
        SearchHit[] hits = response.getHits().getHits();
        List<Map<String, Object>> resultList = new ArrayList<>(hits.length);
        for (SearchHit hit : hits) {
            resultList.add(hit.getSourceAsMap());
        }
        return ImmutableMap.of(
                "total", response.getHits().getTotalHits().value,
                "list", resultList,
                "scrollId", response.getScrollId()
        );
    }

    public void clear(String scrollId) {
        //清理scroll,释放资源
        ClearScrollRequest clearScrollRequest = new ClearScrollRequest();
        clearScrollRequest.addScrollId(scrollId);
        try {
            restHighLevelClient.clearScroll(clearScrollRequest, RequestOptions.DEFAULT);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
