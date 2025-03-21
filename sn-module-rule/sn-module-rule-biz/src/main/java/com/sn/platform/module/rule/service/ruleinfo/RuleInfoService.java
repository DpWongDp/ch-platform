package com.sn.platform.module.rule.service.ruleinfo;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleInfoPageReqVO;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleInfoSaveReqVO;
import com.sn.platform.module.rule.dal.dataobject.ruleinfo.RuleInfoDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 规则 Service 接口
 *
 * @author laona
 */
public interface RuleInfoService extends IService<RuleInfoDO> {

    /**
     * 创建规则
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createInfo(@Valid RuleInfoSaveReqVO createReqVO);

    /**
     * 更新规则
     *
     * @param updateReqVO 更新信息
     */
    void updateInfo(@Valid RuleInfoSaveReqVO updateReqVO);

    /**
     * 删除规则
     *
     * @param id 编号
     */
    void deleteInfo(String id);

    /**
     * 获得规则
     *
     * @param id 编号
     * @return 规则
     */
    RuleInfoDO getInfo(String id);

    /**
     * 获得规则分页
     *
     * @param pageReqVO 分页查询
     * @return 规则分页
     */
    PageResult<RuleInfoDO> getInfoPage(RuleInfoPageReqVO pageReqVO);
    
    /**
     * 获取规则列表
     * @param listReqVO 规则查询参数
     * @return 规则列表
     */
    List<RuleInfoDO> getInfoList(RuleInfoPageReqVO listReqVO);
    
    /**
     * 获取有效的规则列表
     * @param productId 产品ID
     * @param deviceCode 设备编号(单个)
     * @return 规则列表
     */
    List<RuleInfoDO> getLegalRuleInfoList(String productId, String deviceCode);
}