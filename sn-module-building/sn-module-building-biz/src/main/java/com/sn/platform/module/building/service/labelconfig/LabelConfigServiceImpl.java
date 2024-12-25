package com.sn.platform.module.building.service.labelconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.building.controller.admin.labelconfig.vo.LabelConfigPageReqVO;
import com.sn.platform.module.building.controller.admin.labelconfig.vo.LabelConfigSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.labelconfig.LabelConfigDO;
import com.sn.platform.module.building.dal.mysql.labelconfig.LabelConfigMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.LABEL_CONFIG_NOT_EXISTS;

/**
 * 资产标签管理 Service 实现类
 *
 * @author 顺德农商行
 */
@Service
@Validated
public class LabelConfigServiceImpl implements LabelConfigService {

    @Resource
    private LabelConfigMapper labelConfigMapper;

    @Override
    public Long createLabelConfig(LabelConfigSaveReqVO createReqVO) {
        // 插入
        LabelConfigDO labelConfig = BeanUtils.toBean(createReqVO, LabelConfigDO.class);
        labelConfigMapper.insert(labelConfig);
        // 返回
        return labelConfig.getId();
    }

    @Override
    public void updateLabelConfig(LabelConfigSaveReqVO updateReqVO) {
        // 校验存在
        validateLabelConfigExists(updateReqVO.getId());
        // 更新
        LabelConfigDO updateObj = BeanUtils.toBean(updateReqVO, LabelConfigDO.class);
        labelConfigMapper.updateById(updateObj);
    }

    @Override
    public void deleteLabelConfig(Long id) {
        // 校验存在
        validateLabelConfigExists(id);
        // 删除
        labelConfigMapper.deleteById(id);
    }

    private void validateLabelConfigExists(Long id) {
        if (labelConfigMapper.selectById(id) == null) {
            throw exception(LABEL_CONFIG_NOT_EXISTS);
        }
    }

    @Override
    public LabelConfigDO getLabelConfig(Long id) {
        return labelConfigMapper.selectById(id);
    }

    @Override
    public PageResult<LabelConfigDO> getLabelConfigPage(LabelConfigPageReqVO pageReqVO) {
        return labelConfigMapper.selectPage(pageReqVO);
    }

}