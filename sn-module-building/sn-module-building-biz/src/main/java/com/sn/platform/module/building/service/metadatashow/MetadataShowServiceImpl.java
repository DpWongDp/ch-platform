package com.sn.platform.module.building.service.metadatashow;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.building.controller.admin.metadatashow.vo.MetadataShowPageReqVO;
import com.sn.platform.module.building.controller.admin.metadatashow.vo.MetadataShowSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.metadatashow.MetadataShowDO;
import com.sn.platform.module.building.dal.mysql.metadatashow.MetadataShowMapper;
import jakarta.annotation.Resource;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.METADATA_SHOW_CREATE_LIST_NOT_NULL;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.METADATA_SHOW_NOT_EXISTS;

/**
 * 信息发布节目 Service 实现类
 *
 * @author laona
 * @date 2024年12月16日
 */
@Service
@Validated
public class MetadataShowServiceImpl extends ServiceImpl<MetadataShowMapper, MetadataShowDO> implements MetadataShowService {

    @Resource
    private MetadataShowMapper metadataShowMapper;

    @Override
    public String createMetadataShow(MetadataShowSaveReqVO createReqVO) {
        // 插入
        MetadataShowDO metadataShow = BeanUtils.toBean(createReqVO, MetadataShowDO.class);
        metadataShowMapper.insert(metadataShow);
        // 返回
        return metadataShow.getId();
    }

    @Override
    public void updateMetadataShow(MetadataShowSaveReqVO updateReqVO) {
        // 校验存在
        validateMetadataShowExists(updateReqVO.getId());
        // 更新
        MetadataShowDO updateObj = BeanUtils.toBean(updateReqVO, MetadataShowDO.class);
        metadataShowMapper.updateById(updateObj);
    }

    @Override
    public void deleteMetadataShow(String id) {
        // 校验存在
        validateMetadataShowExists(id);
        // 删除
        metadataShowMapper.deleteById(id);
    }

    private MetadataShowDO validateMetadataShowExists(String id) {
        var entity = metadataShowMapper.selectById(id);
        if (entity == null) {
            throw exception(METADATA_SHOW_NOT_EXISTS);
        }
        return entity;
    }

    @Override
    public MetadataShowDO getMetadataShow(String id) {
        return metadataShowMapper.selectById(id);
    }

    @Override
    public PageResult<MetadataShowDO> getMetadataShowPage(MetadataShowPageReqVO pageReqVO) {
        return metadataShowMapper.selectPage(pageReqVO);
    }

    @Override
    public Boolean createBatchMetadataShow(List<MetadataShowSaveReqVO> createReqVOList) {
        if (CollectionUtils.isEmpty(createReqVOList)) {
            throw exception(METADATA_SHOW_CREATE_LIST_NOT_NULL);
        }
        // 存储中间值
        List<MetadataShowDO> toSaveList = createReqVOList.parallelStream()
                .map(entry -> {
                    MetadataShowDO bean = BeanUtils.toBean(entry, MetadataShowDO.class);
                    String terminalSns = bean.getTerminalSns();
                    JSONArray deviceNameJsonArray = new JSONArray();
                    JSONArray thirdIdJsonArray = JSONUtil.parseArray(terminalSns);
                    for (Object obj : thirdIdJsonArray) {
                        if (obj == null) {
                            continue;
                        }
                        String thirdId = String.valueOf(obj);
                        if (!StringUtils.hasText(thirdId)) {
                            continue;
                        }
                        // TODO : 获取设备信息（暂时模拟设备信息）
                        deviceNameJsonArray.add("[MOCK]" + thirdId);
                    }
                    if (!deviceNameJsonArray.isEmpty()) {
                        bean.setDeviceNames(deviceNameJsonArray.toString());
                    }
                    return bean;
                })
                .toList();
        metadataShowMapper.saveOrUpdateBatch(toSaveList);
        return true;
    }

    @Override
    public List<MetadataShowDO> getAllMetadataShowList(MetadataShowPageReqVO pageReqVO) {
        return metadataShowMapper.selectAllList(pageReqVO);
    }

}