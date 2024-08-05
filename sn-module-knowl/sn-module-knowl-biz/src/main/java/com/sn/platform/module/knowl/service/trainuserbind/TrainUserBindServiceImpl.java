package com.sn.platform.module.knowl.service.trainuserbind;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.traininfo.vo.TrainInfoRespVO;
import com.sn.platform.module.knowl.controller.admin.trainuserbind.dto.TrainUserBindCreateReqDTO;
import com.sn.platform.module.knowl.controller.admin.trainuserbind.vo.*;
import com.sn.platform.module.knowl.convert.examineinfo.ExamineInfoConvert;
import com.sn.platform.module.knowl.convert.traininfo.TrainInfoConvert;
import com.sn.platform.module.knowl.convert.trainuserbind.TrainUserBindConvert;
import com.sn.platform.module.knowl.dal.dataobject.traincourseware.TrainCoursewareDO;
import com.sn.platform.module.knowl.dal.dataobject.traininfo.TrainInfoDO;
import com.sn.platform.module.knowl.dal.dataobject.trainuserbind.TrainUserBindDO;
import com.sn.platform.module.knowl.dal.mysql.traincourseware.TrainCoursewareMapper;
import com.sn.platform.module.knowl.dal.mysql.traininfo.TrainInfoMapper;
import com.sn.platform.module.knowl.dal.mysql.trainuserbind.TrainUserBindMapper;
import com.sn.platform.module.knowl.enums.DictTypeConstants;
import com.sn.platform.module.knowl.enums.traincourseware.CoursewareType;
import com.sn.platform.module.knowl.event.traininfo.TrainInfoEvent;
import com.sn.platform.module.knowl.service.examineinfo.ExamineInfoService;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.dept.dto.DeptRespDTO;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataReqDTO;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.SetUtils;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.knowl.enums.ErrorCodeConstants.TRAIN_INFO_NOT_EXISTS;
import static com.sn.platform.module.knowl.enums.ErrorCodeConstants.TRAIN_USER_BIND_NOT_EXISTS;

/**
 * 培训用户绑定 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
@Slf4j
public class TrainUserBindServiceImpl implements TrainUserBindService {

    @Resource
    private TrainUserBindMapper trainUserBindMapper;
    @Resource
    private TrainInfoMapper trainInfoMapper;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private ExamineInfoService examineInfoService;
    @Resource
    private DictDataApi dictDataApi;
    @Resource
    private DeptApi deptApi;
    @Resource
    private ApplicationEventPublisher eventPublisher;
    @Resource
    private TrainCoursewareMapper trainCoursewareMapper;
    @Resource
    private SpringTemplateEngine springTemplateEngine;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchBindExamineUser(TrainUserBindCreateReqDTO reqDTO) {
        TrainInfoDO trainInfoDO = trainInfoMapper.selectById(reqDTO.getTrainInfoId());
        if(ObjectUtil.isEmpty(trainInfoDO)){
            throw exception(TRAIN_INFO_NOT_EXISTS);
        }

        List<TrainUserBindDO> bindDOS =new ArrayList<>();
        if(null != reqDTO.getUserIds()){
            for(Long userId: reqDTO.getUserIds()){
                //获取用户信息
                CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(userId);
                user.checkError();

                TrainUserBindDO userBindDO = TrainUserBindDO.builder()
                        .trainInfoId(reqDTO.getTrainInfoId())
                        .userId(userId)
                        .userName(user.getData().getNickname())
                        .trainContent(trainInfoDO.getContent())
                        .build();
                bindDOS.add(userBindDO);
            }
        }
        //删除原有绑定关系
        trainUserBindMapper.delete(new LambdaQueryWrapper<TrainUserBindDO>()
                .eq(TrainUserBindDO::getTrainInfoId, reqDTO.getTrainInfoId()));

        if(ArrayUtil.isNotEmpty(bindDOS)){
            trainUserBindMapper.insertBatch(bindDOS);

            //推送到事件中心
            bindDOS.forEach(this::publishToEvent);
        }
    }

    @Override
    public Long createTrainUserBind(TrainUserBindCreateReqVO createReqVO) {
        TrainUserBindDO userBindDO = trainUserBindMapper.selectOne(Wrappers.<TrainUserBindDO>lambdaQuery()
                .eq(TrainUserBindDO::getUserId, createReqVO.getUserId())
                .eq(TrainUserBindDO::getTrainInfoId, createReqVO.getTrainInfoId()));
        if(null != userBindDO){
            return userBindDO.getId();
        }
        // 插入
        userBindDO = TrainUserBindConvert.INSTANCE.convert(createReqVO);
        trainUserBindMapper.insert(userBindDO);
        // 返回
        return userBindDO.getId();
    }

    @Override
    public void updateTrainUserBind(TrainUserBindUpdateReqVO updateReqVO) {
        // 校验存在
        validateTrainUserBindExists(updateReqVO.getId());
        // 更新
        TrainUserBindDO updateObj = TrainUserBindConvert.INSTANCE.convert(updateReqVO);
        trainUserBindMapper.updateById(updateObj);
    }

    @Override
    public void deleteTrainUserBind(Long id) {
        // 校验存在
        validateTrainUserBindExists(id);
        // 删除
        trainUserBindMapper.deleteById(id);
    }

    private void validateTrainUserBindExists(Long id) {
        if (trainUserBindMapper.selectById(id) == null) {
            throw exception(TRAIN_USER_BIND_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchTrainUserBind(Set<Long> ids) {
        // 校验存在
        validateTrainUserBindExists(ids);
        // 删除
        trainUserBindMapper.deleteBatchIds(ids);
    }

    private void validateTrainUserBindExists(Set<Long> ids) {
        Set<Long> idResult = trainUserBindMapper
            .selectList(TrainUserBindDO::getId, ids)
            .stream()
            .map(TrainUserBindDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            TRAIN_USER_BIND_NOT_EXISTS.getCode(),
            TRAIN_USER_BIND_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public TrainUserBindRespVO getTrainUserBind(Long id) {
        TrainUserBindRespVO convert = trainUserBindMapper.getTrainById(id);
        convert.setUserNumber(trainUserBindMapper.selectCount("train_info_id", convert.getTrainInfoId()));
        if(ObjectUtil.isNotEmpty(convert.getExamineInfoId())){
            convert.setExamineInfo(ExamineInfoConvert.INSTANCE.convert(examineInfoService.getExamineInfo(convert.getExamineInfoId())));
        }
        return convert;
    }

    @Override
    public List<TrainUserBindRespVO> getTrainUserByTrainInfoId(Long id) {
        List<TrainUserBindDO> list = trainUserBindMapper.selectList(new LambdaQueryWrapper<TrainUserBindDO>()
                .eq(TrainUserBindDO::getTrainInfoId, id));
        List<TrainUserBindRespVO> result = TrainUserBindConvert.INSTANCE.convertList(list);
        for(TrainUserBindRespVO vo: result){
            try{
                AdminUserRespDTO user = adminUserApi.getUser(vo.getUserId()).getCheckedData();
                DeptRespDTO dept = deptApi.getDept(user.getDeptId()).getCheckedData();
                vo.setUserDeptName(dept.getName());
                vo.setUserMobile(user.getMobile());
            }catch (Exception e){
                log.warn("安全知识库-远程调用获取用户信息和用户部门信息失败,用户Id:{}", vo.getUserId());
            }
        }
        return result;
    }

    @Override
    public TrainInfoRespVO getTrainLoginUser(Long trainInfoId, Long userId) {
        TrainInfoDO trainInfo = trainInfoMapper.selectById(trainInfoId);
        //替换培训内容
        TrainUserBindDO userBindDO = trainUserBindMapper.selectOne(new LambdaQueryWrapper<TrainUserBindDO>()
                .eq(TrainUserBindDO::getTrainInfoId, trainInfoId).eq(TrainUserBindDO::getUserId, userId));
        trainInfo.setContent(userBindDO.getTrainContent());

        TrainInfoRespVO convert = TrainInfoConvert.INSTANCE.convert(trainInfo);
        if(ObjectUtil.isNotEmpty(trainInfo.getExamineInfoId())){
            convert.setExamineInfo(ExamineInfoConvert.INSTANCE.convert(examineInfoService.getExamineInfo(trainInfo.getExamineInfoId())));
        }
        convert.setTrainUserBindId(userBindDO.getId());
        convert.setUserNumber(trainUserBindMapper.selectCount("train_info_id", trainInfo.getId()));
        return convert;
    }

    @Override
    public List<TrainUserBindDO> getTrainUserBindList(Collection<Long> ids) {
        return trainUserBindMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<TrainUserBindRespVO> getTrainUserBindPage(TrainUserBindPageReqVO pageReqVO) {
        Page<TrainUserBindRespVO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
        IPage<TrainUserBindRespVO> iPage = trainUserBindMapper.selectPage(page, pageReqVO);
        for(TrainUserBindRespVO i: iPage.getRecords()){
            if(ObjectUtil.isNotEmpty(i.getTrainInfoId())){
                i.setUserNumber(trainUserBindMapper.selectCount("train_info_id", i.getTrainInfoId()));
            }
        }
        return new PageResult<>(iPage.getRecords(), iPage.getTotal());
    }

    @Override
    public List<TrainUserBindDO> getTrainUserBindList(TrainUserBindExportReqVO exportReqVO) {
        return trainUserBindMapper.selectList(exportReqVO);
    }

    @Override
    public void exportTrainCourseware(TrainUserBindExportReqVO exportReqVO, HttpServletResponse response) {
        TrainUserBindDO userBindDO = trainUserBindMapper.selectById(exportReqVO.getTrainUserBindId());
        if(null == userBindDO || StrUtil.isEmpty(userBindDO.getSignUrl())){
            throw exception("导出失败，培训信息不存在获取未进行签名");
        }
        TrainCoursewareDO coursewareDO = trainCoursewareMapper.selectById(exportReqVO.getTrainCoursewareId());
        if(null == coursewareDO || !CoursewareType.checkCoursewareCode(coursewareDO.getCode())){
            throw exception("导出失败，课件不存在或是不能导出的课件类型");
        }
        CoursewareType coursewareType = CoursewareType.getTypeByCode(coursewareDO.getCode());
        Context webContext = new Context();
        webContext.setVariable("signUrl", userBindDO.getSignUrl());

        String process = springTemplateEngine.process(coursewareType.getTemplateName(), webContext);
        try(ServletOutputStream output = response.getOutputStream()){
            byte[] bytes = process.getBytes(StandardCharsets.UTF_8);
            response.setCharacterEncoding("utf-8");
            response.setContentType("application/msword");
            response.setHeader("Access-Control-Expose-Headers", "Content-Disposition");
            response.setHeader("Content-Disposition",
                    "attachment; filename=".concat(
                            new String(URLEncoder.encode(coursewareType.getName(), StandardCharsets.UTF_8.displayName())
                                    .getBytes(StandardCharsets.UTF_8), StandardCharsets.UTF_8)).concat(".doc")
            );
            output.write(bytes);
            output.flush();
        }catch (Exception e){
            log.error("导出文件失败：[{}]", e.getLocalizedMessage(), e);
            throw exception("导出文件失败,联系系统管理员");
        }
    }

    @Override
    public TrainCourseCountVO getCourseCount(Long userId) {
        TrainCourseCountVO vo = new TrainCourseCountVO();
        //所有是我的培训以及已发布的数量
        Long courseTotal = trainUserBindMapper.getCourseCount(userId,null,null);
        //本月课程数量
        String dateTime = DateUtil.beginOfMonth(new Date()).toString("yyyy-MM-dd HH:mm:ss");
        String dateTime1 = DateUtil.endOfMonth(new Date()).toString("yyyy-MM-dd HH:mm:ss");
        BigDecimal theMonthTotal = new BigDecimal(trainUserBindMapper.getCourseCount(userId, dateTime, dateTime1));
        //上月课程数量
        String dateTime2 = DateUtil.beginOfMonth(DateUtil.offsetMonth(new Date(), -1)).toString("yyyy-MM-dd HH:mm:ss");
        String dateTime3 = DateUtil.endOfMonth(DateUtil.offsetMonth(new Date(), -1)).toString("yyyy-MM-dd HH:mm:ss");
        BigDecimal lastMonthTotal = new BigDecimal(trainUserBindMapper.getCourseCount(userId, dateTime2, dateTime3));
        //本年课程数量
        String dateTime4 = DateUtil.beginOfYear(new Date()).toString("yyyy-MM-dd HH:mm:ss");
        String dateTime5 = DateUtil.endOfYear(new Date()).toString("yyyy-MM-dd HH:mm:ss");
        BigDecimal theYearTotal = new BigDecimal(trainUserBindMapper.getCourseCount(userId, dateTime4, dateTime5));
        //去年课程数量
        String dateTime6 = DateUtil.beginOfYear(DateUtil.offsetMonth(new Date(), -12)).toString("yyyy-MM-dd HH:mm:ss");
        String dateTime7 = DateUtil.endOfYear(DateUtil.offsetMonth(new Date(), -12)).toString("yyyy-MM-dd HH:mm:ss");
        BigDecimal lastYearTotal = new BigDecimal(trainUserBindMapper.getCourseCount(userId, dateTime6, dateTime7));

        vo.setCourseTotal(courseTotal);
        vo.setMonthTotal(theMonthTotal.longValue());
        vo.setMonthQoq(lastMonthTotal.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                  :  ((theMonthTotal.subtract(lastMonthTotal)).divide(lastMonthTotal, 4, RoundingMode.HALF_UP))
                .multiply(BigDecimal.valueOf(100)));
        vo.setYearYoy(lastYearTotal.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : ((theYearTotal.subtract(lastYearTotal)).divide(lastYearTotal, 4, RoundingMode.HALF_UP))
                .multiply(BigDecimal.valueOf(100)));
        return vo;
    }

    @Override
    public TrainTypeCountVO getTrainTypeCount(Long userId, Integer countType) {
        TrainTypeCountVO vo = new TrainTypeCountVO();
        List<TrainTypeInfoVO> typeInfoList = new ArrayList<>();
        //获取培训类型字典信息
        CommonResult<List<DictDataRespDTO>> dictList = dictDataApi.getDictList(new DictDataReqDTO()
                .setDictType(DictTypeConstants.TRAIN_INFO_TYPE));
        dictList.checkError();

        List<Map<String, Long>> list;
        if(countType.equals(1)){
            //本年
            String dateTime = DateUtil.beginOfYear(new Date()).toString("yyyy-MM-dd HH:mm:ss");
            String dateTime1 = DateUtil.endOfYear(new Date()).toString("yyyy-MM-dd HH:mm:ss");
            list = trainUserBindMapper.getTrainTypeCount(userId, dateTime, dateTime1);
        }else {
            //累计
            list = trainUserBindMapper.getTrainTypeCount(userId, null, null);
        }

        long total = 0L;
        //拼装数据
        for(DictDataRespDTO dict: dictList.getData()){
            TrainTypeInfoVO infoVO = new TrainTypeInfoVO();
            infoVO.setTrainKey(dict.getDictType());
            infoVO.setTrainName(dict.getLabel());
            List<Long> collect = list.stream().filter(m -> dict.getValue().equals(String.valueOf(m.get("type"))))
                    .map(val -> val.get("count")).collect(Collectors.toList());
            infoVO.setValue(collect.size() > 0 ? collect.get(0) : 0L);
            total = total + infoVO.getValue();
            typeInfoList.add(infoVO);
        }
        vo.setTotal(total);
        vo.setList(typeInfoList);
        return vo;
    }

    @Override
    public TrainFinishedCountVO getTrainFinishedCount(Long userId, Integer countType) {
        TrainFinishedCountVO vo;
        if(countType.equals(1)){
            //本年
            String dateTime = DateUtil.beginOfYear(new Date()).toString("yyyy-MM-dd HH:mm:ss");
            String dateTime1 = DateUtil.endOfYear(new Date()).toString("yyyy-MM-dd HH:mm:ss");
            vo = trainUserBindMapper.getTrainFinishedCount(userId, dateTime, dateTime1);
        }else {
            //累计
            vo = trainUserBindMapper.getTrainFinishedCount(userId, null, null);
        }
        //计算百分比
        BigDecimal total = new BigDecimal(vo.getTotal());
        BigDecimal finishedNumber = new BigDecimal(vo.getFinishedNumber());
        BigDecimal unfinishedNumber = new BigDecimal(vo.getUnfinishedNumber());
        vo.setFinishedPercent(total.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : finishedNumber.divide(total, 4, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100)));
        vo.setUnfinishedPercent(total.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : unfinishedNumber.divide(total, 4, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100)));
        return vo;
    }

    @Override
    public Boolean pushToFerry(Long id, Long userId) {
        return true;
    }

    /**
     * 事件推送方法
     * 对于培训而言。只需要在创建和提交的时候通知到事件中心即可
     * @param data 数据(VO/DO/DTO)
     */
    private void publishToEvent(Object data) {
        // 推送事件
        TrainInfoEvent event = TrainInfoEvent.of(data);
        BeanUtil.copyProperties(data, event);
        event.setState(1);
        eventPublisher.publishEvent(event);
    }

    @Override
    public void batchTrainFinished() {
        List<TrainUserBindDO> list = trainUserBindMapper.selectList(new LambdaQueryWrapper<TrainUserBindDO>()
                .eq(TrainUserBindDO::getFinished, 0).isNotNull(TrainUserBindDO::getTrainContent));
        for(TrainUserBindDO li: list){
            boolean flag = true;
            Map<String, Object> trainContent = li.getTrainContent();
            JSONArray coureswareList = JSONUtil.parseArray(trainContent.get("coureswareList"));
            for(Object cw: coureswareList){
                JSONObject json = JSONUtil.parseObj(cw);
                if(ObjectUtil.isEmpty(json.get("finished"))){
                    flag = false;
                    break;
                }
            }
            if(flag){
                trainUserBindMapper.updateById(new TrainUserBindDO().setId(li.getId())
                        .setFinished(1));
            }
        }
    }
}
