package com.sn.platform.module.building.service.metadatashow;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.building.controller.admin.metadatashow.vo.MetadataShowPageReqVO;
import com.sn.platform.module.building.controller.admin.metadatashow.vo.MetadataShowSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.metadatashow.MetadataShowDO;
import com.sn.platform.module.building.dal.mysql.metadatashow.MetadataShowMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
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
@Slf4j
@Service
@Validated
public class MetadataShowServiceImpl extends ServiceImpl<MetadataShowMapper, MetadataShowDO> implements MetadataShowService {

    @Resource
    private MetadataShowMapper metadataShowMapper;
    @Resource
    private DeviceApi deviceApi;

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
                        DeviceQueryRespDTO queryRespDTO = new DeviceQueryRespDTO().setThirdId(thirdId);
                        CommonResult<DeviceRespDTO> commonResult = deviceApi.getByThirdId(queryRespDTO);
                        if (commonResult.isError() || ObjectUtils.isEmpty(commonResult.getData())) {
                            log.warn("[createBatchMetadataShow] 设备数据尚未录入, thirdId : [{}]", thirdId);
                            deviceNameJsonArray.add(String.format("未命名[%s]", thirdId));
                        } else {
                            DeviceRespDTO deviceRespDTO = commonResult.getCheckedData();
                            deviceNameJsonArray.add(deviceRespDTO.getDeviceName());
                        }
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