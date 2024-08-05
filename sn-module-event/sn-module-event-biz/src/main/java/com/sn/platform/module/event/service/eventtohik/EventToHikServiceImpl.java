package com.sn.platform.module.event.service.eventtohik;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.number.IdGenerator;
import com.sn.platform.module.event.controller.admin.eventtohik.vo.EventToHikCreateReqVO;
import com.sn.platform.module.event.controller.admin.eventtohik.vo.EventToHikExportReqVO;
import com.sn.platform.module.event.controller.admin.eventtohik.vo.EventToHikPageReqVO;
import com.sn.platform.module.event.controller.admin.eventtohik.vo.EventToHikUpdateReqVO;
import com.sn.platform.module.event.convert.eventtohik.EventToHikConvert;
import com.sn.platform.module.event.dal.dataobject.eventtohik.EventToHikDO;
import com.sn.platform.module.event.dal.mysql.eventtohik.EventToHikMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.event.enums.ErrorCodeConstants.TO_HIK_NOT_EXISTS;

/**
 * 事件类型-海康事件编码映射 Service 实现类
 *
 * @author ZHH
 */
@Service
@Validated
public class EventToHikServiceImpl implements EventToHikService {

    @Resource
    private EventToHikMapper toHikMapper;

    @Override
    public String createToHik(EventToHikCreateReqVO createReqVO) {
        // 插入
        EventToHikDO toHik = EventToHikConvert.INSTANCE.convert(createReqVO);
        toHik.setId(IdGenerator.getGeneratorId());
        toHik.setCreator("1");
        toHikMapper.insert(toHik);
        // 返回
        return toHik.getId();
    }

    @Override
    public void updateToHik(EventToHikUpdateReqVO updateReqVO) {
        // 校验存在
        validateToHikExists(updateReqVO.getId());
        // 更新
        EventToHikDO updateObj = EventToHikConvert.INSTANCE.convert(updateReqVO);
        toHikMapper.updateById(updateObj);
    }

    @Override
    public void deleteToHik(String id) {
        // 校验存在
        validateToHikExists(id);
        // 删除
        toHikMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private EventToHikDO validateToHikExists(String id) {
        EventToHikDO result = toHikMapper.selectById(id);
        if (result == null) {
            throw exception(TO_HIK_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchToHik(Set<String> ids) {
        // 校验存在
        validateToHikExists(ids);
        // 删除
        toHikMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<EventToHikDO> validateToHikExists(Set<String> ids) {
        List<EventToHikDO> resultList = toHikMapper
            .selectList(EventToHikDO::getId, ids);
        Set<String> idResult = resultList
            .stream()
            .map(EventToHikDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            TO_HIK_NOT_EXISTS.getCode(),
            TO_HIK_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public EventToHikDO getToHik(String id) {
        return toHikMapper.selectById(id);
    }

    @Override
    public List<EventToHikDO> getToHikList(Collection<String> ids) {
        return toHikMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<EventToHikDO> getToHikPage(EventToHikPageReqVO pageReqVO) {
        return toHikMapper.selectPage(pageReqVO);
    }

    @Override
    public List<EventToHikDO> getToHikList(EventToHikExportReqVO exportReqVO) {
        return toHikMapper.selectList(exportReqVO);
    }

    @Override
    public List<EventToHikDO> getAllToHikList() {
        return toHikMapper.selectList(new EventToHikExportReqVO());
    }

}
