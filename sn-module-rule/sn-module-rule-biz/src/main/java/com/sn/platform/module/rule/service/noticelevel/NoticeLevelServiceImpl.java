package com.sn.platform.module.rule.service.noticelevel;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.rule.controller.admin.noticelevel.vo.NoticeLevelPageReqVO;
import com.sn.platform.module.rule.controller.admin.noticelevel.vo.NoticeLevelSaveReqVO;
import com.sn.platform.module.rule.dal.dataobject.noticelevel.NoticeLevelDO;
import com.sn.platform.module.rule.dal.mysql.noticelevel.NoticeLevelMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.rule.enums.ErrorCodeConstants.NOTICE_LEVEL_NOT_EXISTS;

/**
 * 告警级别 Service 实现类
 *
 * @author laona
 */
@Service
@Validated
public class NoticeLevelServiceImpl implements NoticeLevelService {

    @Resource
    private NoticeLevelMapper noticeLevelMapper;

    @Override
    public String createNoticeLevel(NoticeLevelSaveReqVO createReqVO) {
        // 插入
        NoticeLevelDO noticeLevel = BeanUtils.toBean(createReqVO, NoticeLevelDO.class);
        noticeLevelMapper.insert(noticeLevel);
        // 返回
        return noticeLevel.getId();
    }

    @Override
    public void updateNoticeLevel(NoticeLevelSaveReqVO updateReqVO) {
        // 校验存在
        validateNoticeLevelExists(updateReqVO.getId());
        // 更新
        NoticeLevelDO updateObj = BeanUtils.toBean(updateReqVO, NoticeLevelDO.class);
        noticeLevelMapper.updateById(updateObj);
    }

    @Override
    public void deleteNoticeLevel(String id) {
        // 校验存在
        validateNoticeLevelExists(id);
        // 删除
        noticeLevelMapper.deleteById(id);
    }

    private void validateNoticeLevelExists(String id) {
        if (noticeLevelMapper.selectById(id) == null) {
            throw exception(NOTICE_LEVEL_NOT_EXISTS);
        }
    }

    @Override
    public NoticeLevelDO getNoticeLevel(String id) {
        return noticeLevelMapper.selectById(id);
    }

    @Override
    public PageResult<NoticeLevelDO> getNoticeLevelPage(NoticeLevelPageReqVO pageReqVO) {
        return noticeLevelMapper.selectPage(pageReqVO);
    }
    
    @Override
    public List<NoticeLevelDO> getNoticeLevelList(NoticeLevelPageReqVO listReqVO) {
        return noticeLevelMapper.selectList(listReqVO);
    }
    
}