package com.sn.platform.module.maintenance.service.rotaduty;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONArray;
import com.alibaba.cloud.commons.lang.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.rotaduty.vo.*;
import com.sn.platform.module.maintenance.convert.rotaduty.RotaDutyConvert;
import com.sn.platform.module.maintenance.dal.dataobject.rotaduty.RotaDutyDO;
import com.sn.platform.module.maintenance.dal.mysql.rotaduty.RotaDutyMapper;
import com.sn.platform.module.maintenance.dal.mysql.rotatype.RotaTypeMapper;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.dept.PostApi;
import com.sn.platform.module.system.api.dept.dto.DeptRespDTO;
import com.sn.platform.module.system.api.dept.dto.PostRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.maintenance.enums.ErrorCodeConstants.ROTA_DUTY_EXISTS;
import static com.sn.platform.module.maintenance.enums.ErrorCodeConstants.ROTA_DUTY_NOT_EXISTS;

/**
 * 值班管理 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class RotaDutyServiceImpl implements RotaDutyService {

    @Resource
    private RotaDutyMapper rotaDutyMapper;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private RotaTypeMapper rotaTypeMapper;
    @Resource
    private DeptApi deptApi;
    @Resource
    private PostApi postApi;

    @Override
    public Long createRotaDuty(RotaDutyCreateReqVO createReqVO) {
        //检验数据是否存在
        LambdaQueryWrapper<RotaDutyDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, RotaDutyDO::getDutyUser, createReqVO.getDutyUser());
        lqw.eq(true, RotaDutyDO::getDutyTime, createReqVO.getDutyTime());
        lqw.eq(true, RotaDutyDO::getTypeId, createReqVO.getTypeId());
        Long total = rotaDutyMapper.selectCount(lqw);
        // 插入
        RotaDutyDO rotaDuty = RotaDutyConvert.INSTANCE.convert(createReqVO);
        if (total < 1) {
            rotaDutyMapper.insert(rotaDuty);
        } else {
            throw exception(ROTA_DUTY_EXISTS);
        }
        // 返回
        return rotaDuty.getId();
    }

    @Override
    public void updateRotaDuty(RotaDutyUpdateReqVO updateReqVO) {
        // 校验存在
        validateRotaDutyExists(updateReqVO.getId());
        // 更新
        RotaDutyDO updateObj = RotaDutyConvert.INSTANCE.convert(updateReqVO);
        rotaDutyMapper.updateById(updateObj);
    }

    @Override
    public void deleteRotaDuty(Long id) {
        // 校验存在
        validateRotaDutyExists(id);
        // 删除
        rotaDutyMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private RotaDutyDO validateRotaDutyExists(Long id) {
        RotaDutyDO result = rotaDutyMapper.selectById(id);
        if (result == null) {
            throw exception(ROTA_DUTY_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchRotaDuty(Set<Long> ids) {
        // 校验存在
        validateRotaDutyExists(ids);
        // 删除
        rotaDutyMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<RotaDutyDO> validateRotaDutyExists(Set<Long> ids) {
        List<RotaDutyDO> resultList = rotaDutyMapper
                .selectList(RotaDutyDO::getId, ids);
        Set<Long> idResult = resultList
                .stream()
                .map(RotaDutyDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    ROTA_DUTY_NOT_EXISTS.getCode(),
                    ROTA_DUTY_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public RotaDutyDO getRotaDuty(Long id) {
        return rotaDutyMapper.selectById(id);
    }

    @Override
    public List<RotaDutyDO> getRotaDutyList(Collection<Long> ids) {
        return rotaDutyMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<RotaDutyDO> getRotaDutyPage(RotaDutyPageReqVO pageReqVO) {
        return rotaDutyMapper.selectPage(pageReqVO);
    }

    @Override
    public PageResult<RotaDutyRespVO> getRotaDutyPageByRespVO(RotaDutyPageReqVO pageReqVO) {
        PageResult<RotaDutyDO> pageResult = rotaDutyMapper.selectPage(pageReqVO);
        PageResult<RotaDutyRespVO> respVOPageResult = RotaDutyConvert.INSTANCE.convertPage(pageResult);
        if (respVOPageResult.getList().size() > 0) {
            respVOPageResult.getList().stream().forEach(r -> {
                CommonResult<AdminUserRespDTO> result = adminUserApi.getUser(r.getDutyUser());
                if (ObjectUtil.isNotEmpty(result.getData())) {
                    r.setDutyUserNumber(result.getData().getMobile());
                    r.setDutyUserName(result.getData().getNickname());
                    System.out.println(result.getData());
                    if (result.getData().getDeptId() != null) {
                        CommonResult<DeptRespDTO> dCommonResult = deptApi.getDept(result.getData().getDeptId());
                        if (ObjectUtil.isNotEmpty(dCommonResult.getData())) {
                            r.setDutyUserDepartment(dCommonResult.getData().getName());
                        }
                    }
                    r.setRotaTypeDO(rotaTypeMapper.selectById(r.getTypeId()));
                }
            });
        }
        return respVOPageResult;
    }

    @Override
    public List<RotaDutyDO> getRotaDutyList(RotaDutyExportReqVO exportReqVO) {
        return rotaDutyMapper.selectList(exportReqVO);
    }

    @Override
    public List<RotaDutyDO> getAllRotaDutyList() {
        return rotaDutyMapper.selectList(new RotaDutyExportReqVO());
    }

    @Override
    public JSONArray getRotaDutyByMonth(String yearMonth) {
        DateTime dateTime = DateUtil.parse(yearMonth, "yyyy-MM");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd");
        LocalDateTime localDateTime = dateTime.toLocalDateTime();
        LocalDateTime firstDayOfMonth = LocalDateTime.of(LocalDate.from(localDateTime.with(TemporalAdjusters.firstDayOfMonth())), LocalTime.MIN);
        LocalDateTime lastDayOfMonth = LocalDateTime.of(LocalDate.from(localDateTime.with(TemporalAdjusters.lastDayOfMonth())), LocalTime.MAX);
        //当前日期减去起保日期的天数
        Duration between = LocalDateTimeUtil.between(firstDayOfMonth, lastDayOfMonth);
        //相差的时间间隔天数为：
        long betweenDays = between.toDays();
        List<Map> mapList = new ArrayList<>();
        for (int i = 0; i < betweenDays + 1; i++) {
            Map map = new HashMap();
            LambdaQueryWrapper<RotaDutyDO> lqw = Wrappers.lambdaQuery();
            lqw.ge(true, RotaDutyDO::getDutyTime, LocalDateTime.of(firstDayOfMonth.plusDays(i).toLocalDate(), LocalTime.MIN));
            lqw.lt(true, RotaDutyDO::getDutyTime, LocalDateTime.of(firstDayOfMonth.plusDays(i).toLocalDate(), LocalTime.MAX));
            map.put("date", firstDayOfMonth.plusDays(i).format(formatter));
            map.put("total", rotaDutyMapper.selectCount(lqw));
            mapList.add(map);
        }
        JSONArray reJson = new JSONArray();
        reJson.add(mapList);
        return reJson;
    }

    @Override
    public List getAllRotaDutyByday(String date) {
        DateTime dateTime = DateUtil.parse(date, "yyyy-MM-dd HH:mm:ss");
        LocalDateTime localDateTime = dateTime.toLocalDateTime();
        LocalDateTime firstTimeOfDay = LocalDateTime.of(localDateTime.toLocalDate(), LocalTime.MIN);
        LocalDateTime lastTimeOfDay = LocalDateTime.of(localDateTime.toLocalDate(), LocalTime.MAX);
        LambdaQueryWrapper<RotaDutyDO> lqw = Wrappers.lambdaQuery();
        lqw.ge(true, RotaDutyDO::getDutyTime, firstTimeOfDay);
        lqw.lt(true, RotaDutyDO::getDutyTime, lastTimeOfDay);
        List<RotaDutyDO> list = rotaDutyMapper.selectList(lqw);
        List<RotaDutyBydayRespVO> respVOList = new ArrayList<>();
        if (list.size() > 0) {
            list = convertList(list);
            list.stream().collect(Collectors.groupingBy(RotaDutyDO::getTypeId, Collectors.toList()))
                    .forEach((accountId, shopProductVoList) -> {
                        RotaDutyBydayRespVO rotaDutyBydayRespVO = new RotaDutyBydayRespVO();
                        rotaDutyBydayRespVO.setRotaTypeDO(rotaTypeMapper.selectById(accountId));
                        rotaDutyBydayRespVO.setList(shopProductVoList);
                        respVOList.add(rotaDutyBydayRespVO);
                    });
        }
        return respVOList;
    }

    @Override
    public List<RotaDutyRespVO> getSituationRotaDutyByday(String date) {
        DateTime dateTime = DateUtil.parse(date, "yyyy-MM-dd HH:mm:ss");
        LocalDateTime localDateTime = dateTime.toLocalDateTime();
        LocalDateTime firstTimeOfDay = LocalDateTime.of(localDateTime.toLocalDate(), LocalTime.MIN);
        LocalDateTime lastTimeOfDay = LocalDateTime.of(localDateTime.toLocalDate(), LocalTime.MAX);
        LambdaQueryWrapper<RotaDutyDO> lqw = Wrappers.lambdaQuery();
        lqw.ge(true, RotaDutyDO::getDutyTime, firstTimeOfDay);
        lqw.lt(true, RotaDutyDO::getDutyTime, lastTimeOfDay);
        List<RotaDutyDO> list = rotaDutyMapper.selectList(lqw);
        return convertDutyList(list);
    }

    /**
     * 统一获取人员信息方法
     *
     * @param list
     * @return
     */
    public List<RotaDutyDO> convertList(List<RotaDutyDO> list) {
        if (ObjectUtil.isNotEmpty(list)) {
            if (list.size() > 0) {
                list.stream().forEach(r -> {
                    CommonResult<AdminUserRespDTO> result = adminUserApi.getUser(r.getDutyUser());
                    StringBuffer stringBuffer = new StringBuffer();
                    if (ObjectUtil.isNotEmpty(result.getData())) {
                        r.setDutyUserNumber(result.getData().getMobile());
                        r.setDutyUserName(result.getData().getNickname());
                        CommonResult<DeptRespDTO> dCommonResult = deptApi.getDept(result.getData().getDeptId());
                        if (ObjectUtil.isNotEmpty(dCommonResult.getData())) {
                            r.setDutyUserDepartment(dCommonResult.getData().getName());
                        }
                    }
                });
            }
        }
        return list;
    }

    /**
     * 生产设备获取值班人员列表转换方法
     *
     * @param list
     * @return
     */
    public List<RotaDutyRespVO> convertDutyList(List<RotaDutyDO> list) {
        //转换
        List<RotaDutyRespVO> dutyRespVOList = new ArrayList<>();
        if (list != null && list.size() > 0) {
            dutyRespVOList = RotaDutyConvert.INSTANCE.convertList(list);
            if (ObjectUtil.isNotEmpty(dutyRespVOList) && dutyRespVOList.size() > 0) {
                dutyRespVOList.stream().forEach(r -> {
                    CommonResult<AdminUserRespDTO> result = adminUserApi.getUser(r.getDutyUser());
                    if (StringUtils.isNotEmpty(r.getTypeId())) {
                        r.setRotaTypeDO(rotaTypeMapper.selectById(r.getTypeId()));
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    if (ObjectUtil.isNotEmpty(result.getData())) {
                        r.setDutyUserNumber(result.getData().getMobile());
                        r.setDutyUserName(result.getData().getNickname());
                        Set<Long> postIds = result.getData().getPostIds();
                        if (postIds != null && postIds.size() > 0) {
                            List<PostRespDTO> respDTOList = postApi.getPostList(postIds).getData();
                            for (PostRespDTO postRespDTO : respDTOList) {
                                if (ObjectUtil.isNotEmpty(postRespDTO)) {
                                    if (stringBuffer.length() > 0) { // 检查StringBuffer是否为空
                                        stringBuffer.append(","); // 如果不为空，添加逗号
                                    }
                                    if (StringUtils.isNotEmpty(postRespDTO.getName())) {
                                        stringBuffer.append(postRespDTO.getName());
                                    }
                                }
                                r.setDutyUserPost(stringBuffer.toString());
                            }
                        }
                    }
                });
            }
        }
        return dutyRespVOList;
    }
}
