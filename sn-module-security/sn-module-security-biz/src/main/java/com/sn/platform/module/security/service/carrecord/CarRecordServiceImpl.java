package com.sn.platform.module.security.service.carrecord;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.common.util.number.IdGenerator;
import com.sn.platform.framework.es.doc.CarRecordDocument;
import com.sn.platform.framework.es.mapper.CarRecordDocumentMapper;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordCreateReqVO;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordExportReqVO;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordPageReqVO;
import com.sn.platform.module.security.controller.admin.carrecord.vo.CarRecordUpdateReqVO;
import com.sn.platform.module.security.convert.carrecord.CarRecordConvert;
import com.sn.platform.module.security.dal.dataobject.carrecord.CarRecordDO;
import org.apache.commons.collections4.SetUtils;
import org.apache.commons.lang.StringUtils;
import org.dromara.easyes.core.biz.EsPageInfo;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.CAR_RECORD_NOT_EXISTS;

/**
 * 车辆通行记录 Service 实现类
 *
 * @author ZHH
 */
@Service
@Validated
public class CarRecordServiceImpl implements CarRecordService {

    @Resource
    private RedisUtil redisUtil;

    @Resource
    private CarRecordDocumentMapper carRecordDocumentMapper;


    private static String HTTPS = "https://";

    private static String HTTP = "http://";
    @Override
    public Long createCarRecord(CarRecordCreateReqVO createReqVO) {
        // 插入
        CarRecordDocument carRecord = CarRecordConvert.INSTANCE.convert(createReqVO);
        int insert = carRecordDocumentMapper.insert(carRecord);
        // 返回
        return Long.valueOf(carRecord.getLogId());
    }

    @Override
    public void updateCarRecord(CarRecordUpdateReqVO updateReqVO) {
        // 校验存在
        CarRecordDO update = validateCarRecordExists(updateReqVO.getId());
        // 更新
        CarRecordDocument updateObj = CarRecordConvert.INSTANCE.convert(updateReqVO);
        updateObj.setLogId(update.getLogId());
        carRecordDocumentMapper.updateById(updateObj);
    }

    @Override
    public void deleteCarRecord(Long id) {
        // 校验存在
        validateCarRecordExists(id);
        LambdaEsQueryWrapper<CarRecordDocument> wrapper = new LambdaEsQueryWrapper<>();
        Set<String> indexNames = new HashSet<>();
        String indexName = CarRecordDocumentMapper.getAndFormatIndexNameAlias.get();
        indexNames.add(indexName);
        indexNames = indexNames.stream().filter(carRecordDocumentMapper::existsIndex).collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(indexNames)) {
            wrapper.indexName(indexName);
            wrapper.eq(CarRecordDocument::getId, id);
            // 删除
            carRecordDocumentMapper.delete(wrapper);
        }
    }

    @SuppressWarnings("ALL")
    private CarRecordDO validateCarRecordExists(Long id) {
        //查询能源原始数据
        LambdaEsQueryWrapper<CarRecordDocument> wrapper = new LambdaEsQueryWrapper<>();
        Set<String> indexNames = new HashSet<>();
        String indexName = CarRecordDocumentMapper.getAndFormatIndexNameAlias.get();
        indexNames.add(indexName);
        indexNames = indexNames.stream().filter(carRecordDocumentMapper::existsIndex).collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(indexNames)) {
            throw exception(CAR_RECORD_NOT_EXISTS);
        }
        wrapper.indexName(indexName);
        if (id != null) {
            wrapper.eq(CarRecordDocument::getId, id);
        }
        wrapper.limit(1);
        CarRecordDocument carRecordDocument = carRecordDocumentMapper.selectOne(wrapper);
        CarRecordDO result = CarRecordConvert.INSTANCE.convert(carRecordDocument);
        if (result == null) {
            throw exception(CAR_RECORD_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchCarRecord(Set<Long> ids) {
        // 校验存在
        validateCarRecordExists(ids);
        LambdaEsQueryWrapper<CarRecordDocument> wrapper = new LambdaEsQueryWrapper<>();
        if (ids.size() > 0 ) {
            Set<String> indexNames = new HashSet<>();
            String indexName = CarRecordDocumentMapper.getAndFormatIndexNameAlias.get();
            indexNames.add(indexName);
            indexNames = indexNames.stream().filter(carRecordDocumentMapper::existsIndex).collect(Collectors.toSet());
            if (!CollectionUtil.isEmpty(indexNames)) {
                wrapper.indexName(indexName);
                wrapper.in(CarRecordDocument::getId, ids);
                // 删除
                carRecordDocumentMapper.delete(wrapper);
            }
        }
    }

    @SuppressWarnings("ALL")
    private List<CarRecordDO> validateCarRecordExists(Set<Long> ids) {
        LambdaEsQueryWrapper<CarRecordDocument> wrapper = new LambdaEsQueryWrapper<>();
        Set<String> indexNames = new HashSet<>();
        String indexName = CarRecordDocumentMapper.getAndFormatIndexNameAlias.get();
        indexNames.add(indexName);
        indexNames = indexNames.stream().filter(carRecordDocumentMapper::existsIndex).collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(indexNames)) {
            throw exception(CAR_RECORD_NOT_EXISTS);
        }
        wrapper.indexName(indexName);
        wrapper.in(CarRecordDocument::getId, ids);
        List<CarRecordDocument> resultList = carRecordDocumentMapper
            .selectList(wrapper);
        Set<Long> idResult = resultList
            .stream()
            .map(CarRecordDocument::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            CAR_RECORD_NOT_EXISTS.getCode(),
            CAR_RECORD_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return CarRecordConvert.INSTANCE.convertDocumentToDO(resultList);
    }

    @Override
    public CarRecordDO getCarRecord(Long id) {
        //查询能源原始数据
        LambdaEsQueryWrapper<CarRecordDocument> wrapper = new LambdaEsQueryWrapper<>();
        Set<String> indexNames = new HashSet<>();
        String indexName = CarRecordDocumentMapper.getAndFormatIndexNameAlias.get();
        indexNames.add(indexName);
        indexNames = indexNames.stream().filter(carRecordDocumentMapper::existsIndex).collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(indexNames)) {
            return null;
        }
        wrapper.indexName(indexName);
        if (id != null) {
            wrapper.eq(CarRecordDocument::getId, id);
        }
        wrapper.limit(1);
        CarRecordDocument carRecordDocument = carRecordDocumentMapper.selectOne(wrapper);
        return CarRecordConvert.INSTANCE.convert(carRecordDocument);
    }

    @Override
    public List<CarRecordDO> getCarRecordList(Collection<Long> ids) {
        //查询能源原始数据
        LambdaEsQueryWrapper<CarRecordDocument> wrapper = new LambdaEsQueryWrapper<>();
        Set<String> indexNames = new HashSet<>();
        String indexName = CarRecordDocumentMapper.getAndFormatIndexNameAlias.get();
        indexNames.add(indexName);
        indexNames = indexNames.stream().filter(carRecordDocumentMapper::existsIndex).collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(indexNames)) {
            return null;
        }
        wrapper.indexName(indexName);
        if (ids.size() > 0) {
            wrapper.in(CarRecordDocument::getId, ids);
        }
        List<CarRecordDocument> carRecordDocument = carRecordDocumentMapper.selectList(wrapper);
        return CarRecordConvert.INSTANCE.convertDocumentToDO(carRecordDocument);
    }

    @Override
    public PageResult<CarRecordDO> getCarRecordPage(CarRecordPageReqVO pageReqVO) {
        PageResult<CarRecordDO> result = new PageResult<>();
        EsPageInfo<CarRecordDocument> carRecordDocumentEsPageInfo = carTrafficRecordPageList(pageReqVO, null, null);
        List<CarRecordDO> re = CarRecordConvert.INSTANCE.convertDocumentToDO(carRecordDocumentEsPageInfo.getList());
        result.setList(re);
        result.setTotal(carRecordDocumentEsPageInfo.getTotal());
        return result;
    }

    @Override
    public List<CarRecordDO> getCarRecordList(CarRecordExportReqVO exportReqVO) {
        CarRecordPageReqVO query = new CarRecordPageReqVO();
        BeanUtil.copyProperties(exportReqVO, query);
        List<CarRecordDocument> carRecordDocuments = carTrafficRecordList(query, null, null);
        return CarRecordConvert.INSTANCE.convertDocumentToDO(carRecordDocuments);
//        return carRecordDocumentMapper.selectList(exportReqVO);
    }

    @Override
    public List<CarRecordDO> getAllCarRecordList() {
        List<CarRecordDocument> carRecordDocuments = carTrafficRecordList(new CarRecordPageReqVO(), null, null);
        return CarRecordConvert.INSTANCE.convertDocumentToDO(carRecordDocuments);
//        return carRecordDocumentMapper.selectList(new CarRecordExportReqVO());
    }

    @Override
    public void createCarRecordBatch(List<CarRecordCreateReqVO> insert) {
        List<CarRecordDO> data = new ArrayList<>();
        if (insert.size() > 0) {
            for (CarRecordCreateReqVO carRecordDO : insert) {
                CarRecordDO temp =  CarRecordConvert.INSTANCE.convertCreate(carRecordDO);
                // 校验存在
                boolean repeat = validateCarRecordRepeat(carRecordDO.getCrossRecordSyscode());
                if (repeat) {
                    continue;
                }
                buildData(temp);
                temp.setId(Long.valueOf(IdGenerator.getGeneratorId()));
                data.add(temp);
            }
        }
        if (data.size() > 0) {
            for (CarRecordDO carRecordDO : data) {
                //入库es
                saveMessageToES(carRecordDO);
            }
        }
    }
    /**
     * 保存当前上报数据到 ES 中
     * car_record_logs_* 所有物模型信息
     * 索引: car_record_log_{yyyy_MM}
     */
    private void saveMessageToES(CarRecordDO carRecordDO) {
        // 保证索引存在，并缓存索引信息，10分钟过期
        String indexName = CarRecordDocumentMapper.getAndFormatIndexNameSupplier.get(carRecordDO.getCrossTime());
        // 检查并创建索引
        CarRecordDocumentMapper.checkAndCreateIndex(
                () -> indexName,
                redisUtil::hasKey,
                carRecordDocumentMapper::existsIndex,
                redisUtil::set,
                carRecordDocumentMapper::createIndex
        );
        CarRecordDocument carRecordDocument = new CarRecordDocument();
        String id = IdUtil.simpleUUID();
        BeanUtil.copyProperties(carRecordDO, carRecordDocument);
        carRecordDocument.setLogId(id);
        carRecordDocument.setCreateTime(carRecordDO.getCrossTime());
        carRecordDocument.setTimestamp(LocalDateTimeUtils.getTimestamp(carRecordDO.getCrossTime()));
        // 保存到 ES(car_record_log_{yyyy_MM})
        carRecordDocumentMapper.insert(carRecordDocument, indexName);
    }

    private boolean validateCarRecordRepeat(String crossRecordCode) {
        //查询能源原始数据
        LambdaEsQueryWrapper<CarRecordDocument> wrapper = new LambdaEsQueryWrapper<>();
        Set<String> indexNames = new HashSet<>();
        String indexName = CarRecordDocumentMapper.getAndFormatIndexNameAlias.get();
        indexNames.add(indexName);
        indexNames = indexNames.stream().filter(carRecordDocumentMapper::existsIndex).collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(indexNames)) {
            return false;
        }
        wrapper.indexName(indexName);
        if (org.apache.commons.lang.StringUtils.isNotBlank(crossRecordCode) ) {
            wrapper.eq(CarRecordDocument::getCrossRecordSyscode, crossRecordCode);
        }
        List<CarRecordDocument> trafficRecordDOS = carRecordDocumentMapper.selectList(wrapper);
        if (trafficRecordDOS.size() > 0) {
            return true;
        }
        return false;
    }

    private void buildData(CarRecordDO carRecordDO) {
        if (StringUtils.isNotBlank(carRecordDO.getVehiclePicUri())) {
            if (!carRecordDO.getVehiclePicUri().contains(HTTPS) && !carRecordDO.getVehiclePicUri().contains(HTTP)) {
                carRecordDO.setVehiclePicUri(HTTP.concat(carRecordDO.getVehiclePicUri()));
            }else {
                carRecordDO.setVehiclePicUri(carRecordDO.getVehiclePicUri().replace(HTTPS, HTTP));
            }
            if (carRecordDO.getVehiclePicUri().contains(":443")) {
                carRecordDO.setVehiclePicUri(carRecordDO.getVehiclePicUri().replace(":443", ""));
            }
        }
        if (StringUtils.isNotBlank(carRecordDO.getFacePicUri())) {
            if (!carRecordDO.getFacePicUri().contains(HTTPS) && !carRecordDO.getFacePicUri().contains(HTTP)) {
                carRecordDO.setFacePicUri(HTTP.concat(carRecordDO.getFacePicUri()));
            }else {
                carRecordDO.setFacePicUri(carRecordDO.getFacePicUri().replace(HTTPS, HTTP));
            }
            if (carRecordDO.getFacePicUri().contains(":443")) {
                carRecordDO.setFacePicUri(carRecordDO.getFacePicUri().replace(":443", ""));
            }
        }
        if (StringUtils.isNotBlank(carRecordDO.getPlateNoPicUri())) {
            if (!carRecordDO.getPlateNoPicUri().contains(HTTPS) && !carRecordDO.getPlateNoPicUri().contains(HTTP)) {
                carRecordDO.setPlateNoPicUri(HTTP.concat(carRecordDO.getPlateNoPicUri()));
            }else {
                carRecordDO.setPlateNoPicUri(carRecordDO.getPlateNoPicUri().replace(HTTPS, HTTP));
            }
            if (carRecordDO.getPlateNoPicUri().contains(":443")) {
                carRecordDO.setPlateNoPicUri(carRecordDO.getPlateNoPicUri().replace(":443", ""));
            }
        }
    }

    /**
     * 根据时间范围返回数据
     * @param pageReqVO 请求参数
     * @param beginTime 开始时间
     * @param endTime 结束时间
     * @return {@link List<  CarRecordDocument >}
     * @author ZHH
     */
    @Override
    public List<CarRecordDocument> carTrafficRecordList(CarRecordPageReqVO pageReqVO, String beginTime, String endTime) {
        // 查询
        List<CarRecordDocument> trafficRecordDOS = new ArrayList<>();
        //查询能源原始数据
        LambdaEsQueryWrapper<CarRecordDocument> wrapper = new LambdaEsQueryWrapper<>();
        Set<String> indexNames = new HashSet<>();
        String indexName = CarRecordDocumentMapper.getAndFormatIndexNameAlias.get();
        indexNames.add(indexName);
        indexNames = indexNames.stream().filter(carRecordDocumentMapper::existsIndex).collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(indexNames)) {
            return trafficRecordDOS;
        }
        wrapper.indexName(indexName);
        if (org.apache.commons.lang.StringUtils.isNotBlank(beginTime) && org.apache.commons.lang.StringUtils.isNotBlank(endTime)) {
            wrapper.between(CarRecordDocument::getCrossTime, beginTime, endTime);
        }
        if (pageReqVO.getVehicleOut() != null) {
            wrapper.eq(CarRecordDocument::getVehicleOut, pageReqVO.getVehicleOut());
        }
        if (org.apache.commons.lang.StringUtils.isNotBlank(pageReqVO.getEntranceName())) {
            wrapper.like(CarRecordDocument::getEntranceName, pageReqVO.getEntranceName());
        }
        if (org.apache.commons.lang.StringUtils.isNotBlank(pageReqVO.getParkName())) {
            wrapper.like(CarRecordDocument::getParkName, pageReqVO.getParkName());
        }
        if (org.apache.commons.lang.StringUtils.isNotBlank(pageReqVO.getRoadwayName())) {
            wrapper.like(CarRecordDocument::getRoadwayName, pageReqVO.getRoadwayName());
        }
        if (pageReqVO.getCrossTime() != null && pageReqVO.getCrossTime().length > 0) {
            wrapper.between(CarRecordDocument::getCrossTime, pageReqVO.getCrossTime()[0], pageReqVO.getCrossTime()[1]);
        }
        wrapper.orderByAsc(CarRecordDocument::getTimestamp);
        trafficRecordDOS = carRecordDocumentMapper.selectList(wrapper);
        return trafficRecordDOS;
    }

    /**
     * 根据时间范围返回数据
     * @param pageReqVO 请求参数
     * @param beginTime 开始时间
     * @param endTime 结束时间
     * @return {@link List<  CarRecordDocument >}
     * @author ZHH
     */
    @Override
    public EsPageInfo<CarRecordDocument> carTrafficRecordPageList(CarRecordPageReqVO pageReqVO, String beginTime, String endTime) {
        // 查询
        EsPageInfo<CarRecordDocument> trafficRecordDOS = new EsPageInfo<>();
        //查询能源原始数据
        LambdaEsQueryWrapper<CarRecordDocument> wrapper = new LambdaEsQueryWrapper<>();
        Set<String> indexNames = new HashSet<>();
        String indexName = CarRecordDocumentMapper.getAndFormatIndexNameAlias.get();
        indexNames.add(indexName);
        indexNames = indexNames.stream().filter(carRecordDocumentMapper::existsIndex).collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(indexNames)) {
            return trafficRecordDOS;
        }
        wrapper.indexName(indexName);
        if (org.apache.commons.lang.StringUtils.isNotBlank(beginTime) && org.apache.commons.lang.StringUtils.isNotBlank(endTime)) {
            wrapper.between(CarRecordDocument::getCrossTime, beginTime, endTime);
        }
        if (pageReqVO.getVehicleOut() != null) {
            wrapper.eq(CarRecordDocument::getVehicleOut, pageReqVO.getVehicleOut());
        }
        if (org.apache.commons.lang.StringUtils.isNotBlank(pageReqVO.getEntranceName())) {
            wrapper.like(CarRecordDocument::getEntranceName, pageReqVO.getEntranceName());
        }
        if (org.apache.commons.lang.StringUtils.isNotBlank(pageReqVO.getParkName())) {
            wrapper.like(CarRecordDocument::getParkName, pageReqVO.getParkName());
        }
        if (org.apache.commons.lang.StringUtils.isNotBlank(pageReqVO.getRoadwayName())) {
            wrapper.like(CarRecordDocument::getRoadwayName, pageReqVO.getRoadwayName());
        }
        if (pageReqVO.getCrossTime() != null && pageReqVO.getCrossTime().length > 0) {
            String begin = pageReqVO.getCrossTime()[0].format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String end = pageReqVO.getCrossTime()[1].format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            wrapper.between(CarRecordDocument::getCrossTime, begin, end);
        }
        wrapper.orderByAsc(CarRecordDocument::getTimestamp);
        trafficRecordDOS = carRecordDocumentMapper.pageQuery(wrapper, pageReqVO.getPageNo(), pageReqVO.getPageSize());
        return trafficRecordDOS;
    }

    @Override
    public CarRecordDO getTheLatestData() {
        //查询能源原始数据
        LambdaEsQueryWrapper<CarRecordDocument> wrapper = new LambdaEsQueryWrapper<>();
        Set<String> indexNames = new HashSet<>();
        String indexName = CarRecordDocumentMapper.getAndFormatIndexNameAlias.get();
        indexNames.add(indexName);
        indexNames = indexNames.stream().filter(carRecordDocumentMapper::existsIndex).collect(Collectors.toSet());
        if (CollectionUtil.isEmpty(indexNames)) {
            return null;
        }
        wrapper.indexName(indexName);
        wrapper.orderByDesc(CarRecordDocument::getCrossTime);
        wrapper.limit(1);
        return CarRecordConvert.INSTANCE.convert(carRecordDocumentMapper.selectOne(wrapper));
//        return trafficRecordMapper.getTheLatestData();
    }
}
