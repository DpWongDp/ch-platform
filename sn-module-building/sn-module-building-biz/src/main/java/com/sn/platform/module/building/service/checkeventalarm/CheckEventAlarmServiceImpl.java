package com.sn.platform.module.building.service.checkeventalarm;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.security.core.LoginUser;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.module.building.controller.admin.checkeventalarm.vo.CheckEventAlarmPageReqVO;
import com.sn.platform.module.building.controller.admin.checkeventalarm.vo.CheckEventAlarmSaveReqVO;
import com.sn.platform.module.building.controller.admin.eventalarm.vo.EventAlarmSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.checkeventalarm.CheckEventAlarmDO;
import com.sn.platform.module.building.dal.mysql.checkeventalarm.CheckEventAlarmMapper;
import com.sn.platform.module.building.dal.mysql.checkorder.CheckOrderMapper;
import com.sn.platform.module.building.enums.DictTypeConstants;
import com.sn.platform.module.building.service.checkorder.CheckOrderServiceImpl;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import jakarta.annotation.Resource;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.CHECK_EVENT_ALARM_NOT_EXISTS;

/**
 * 盘点告警信息管理 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class CheckEventAlarmServiceImpl implements CheckEventAlarmService {

    @Resource
    private CheckEventAlarmMapper checkEventAlarmMapper;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private DictDataApi dictDataApi;
    @Autowired
    private CheckOrderMapper checkOrderMapper;
    @Autowired
    private CheckOrderServiceImpl checkOrderServiceImpl;

    @Override
    public Long createCheckEventAlarm(CheckEventAlarmSaveReqVO createReqVO) {
        // 插入
        CheckEventAlarmDO checkEventAlarm = BeanUtils.toBean(createReqVO, CheckEventAlarmDO.class);
        checkEventAlarmMapper.insert(checkEventAlarm);
        // 返回
        return checkEventAlarm.getId();
    }

    @Override
    public void updateCheckEventAlarm(CheckEventAlarmSaveReqVO updateReqVO) {
        // 校验存在
        validateCheckEventAlarmExists(updateReqVO.getId());
        // 更新
        CheckEventAlarmDO updateObj = BeanUtils.toBean(updateReqVO, CheckEventAlarmDO.class);
        checkEventAlarmMapper.updateById(updateObj);
    }

    @Override
    public void deleteCheckEventAlarm(Long id) {
        // 校验存在
        validateCheckEventAlarmExists(id);
        // 删除
        checkEventAlarmMapper.deleteById(id);
    }

    private void validateCheckEventAlarmExists(Long id) {
        if (checkEventAlarmMapper.selectById(id) == null) {
            throw exception(CHECK_EVENT_ALARM_NOT_EXISTS);
        }
    }

    @Override
    public CheckEventAlarmDO getCheckEventAlarm(Long id) {
        CheckEventAlarmDO checkEventAlarmDO = checkEventAlarmMapper.selectById(id);
        if (ObjectUtil.isNotEmpty(checkEventAlarmDO)&& StringUtils.isNotEmpty(checkEventAlarmDO.getHandleUser())){
            CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(Long.valueOf(checkEventAlarmDO.getHandleUser()));
            if (ObjectUtil.isNotEmpty(user.getData())){
                checkEventAlarmDO.setHandleUserName(user.getData().getNickname());
                checkEventAlarmDO.setHandlePhone(user.getData().getMobile());
            }

        }
        CommonResult<AdminUserRespDTO> checkUser = adminUserApi.getUser(Long.valueOf(checkEventAlarmDO.getCreator()));
        if (ObjectUtil.isNotEmpty(checkUser.getData())){
            checkEventAlarmDO.setCheckUserName(checkUser.getData().getNickname());
        }
        return checkEventAlarmDO;
    }

    @Override
    public PageResult<CheckEventAlarmDO> getCheckEventAlarmPage(CheckEventAlarmPageReqVO pageReqVO) {
        PageResult<CheckEventAlarmDO> checkEventAlarmDOPageResult = checkEventAlarmMapper.selectPage(pageReqVO);
        if (ObjectUtil.isNotEmpty(checkEventAlarmDOPageResult.getList())&&checkEventAlarmDOPageResult.getList().size()>0){
            checkEventAlarmDOPageResult.getList().stream().forEach(e->{
                CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(Long.valueOf(e.getCreator()));
                if (ObjectUtil.isNotEmpty(user.getData())){
                    e.setCheckUserName(user.getData().getNickname());
                }
            });
        }
        return checkEventAlarmDOPageResult;
    }

    @Override
    public void updateCheckEventAlarmStatus(EventAlarmSaveReqVO updateReqVO) {
        //获取当前登录人信息
        LoginUser loginUser= SecurityFrameworkUtils.getLoginUser();
        CheckEventAlarmDO eventAlarmDO=new CheckEventAlarmDO();
        eventAlarmDO.setHandleUser(loginUser.getId().toString());
        eventAlarmDO.setHandleRemarks(updateReqVO.getHandleRemarks());
        eventAlarmDO.setHandleUrl(updateReqVO.getHandleUrl());
        eventAlarmDO.setStatus(DictTypeConstants.ALARM_HANDLE_STATUS);
        LambdaQueryWrapper<CheckEventAlarmDO> lqw= Wrappers.lambdaQuery();
        lqw.eq(true,CheckEventAlarmDO::getId,updateReqVO.getId());
        checkEventAlarmMapper.update(eventAlarmDO,lqw);
    }

    @Override
    public List<CheckEventAlarmDO> getCheckEventAlarmList(CheckEventAlarmPageReqVO pageReqVO) {
        List<CheckEventAlarmDO> checkEventAlarmDOPageResult = checkEventAlarmMapper.selectListByReqVO(pageReqVO);
        if (ObjectUtil.isNotEmpty(checkEventAlarmDOPageResult)&&checkEventAlarmDOPageResult.size()>0){
            checkEventAlarmDOPageResult.stream().forEach(e->{
                CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(Long.valueOf(e.getCreator()));
                if (ObjectUtil.isNotEmpty(user.getData())){
                    e.setCheckUserName(user.getData().getNickname());
                }
                CommonResult<DictDataRespDTO> dictData = dictDataApi.getDictData("property_patrol_alarm_status", e.getStatus().toString());
                if (dictData.isSuccess()){
                    e.setStatusName(dictData.getData().getLabel());
                }
            });
        }
        return checkEventAlarmDOPageResult;
    }

}