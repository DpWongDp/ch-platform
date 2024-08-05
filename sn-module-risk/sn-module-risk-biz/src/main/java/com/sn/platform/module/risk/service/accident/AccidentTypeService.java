package com.sn.platform.module.risk.service.accident;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.accident.vo.AccidentTypeCreateReqVO;
import com.sn.platform.module.risk.controller.admin.accident.vo.AccidentTypeExportReqVO;
import com.sn.platform.module.risk.controller.admin.accident.vo.AccidentTypePageReqVO;
import com.sn.platform.module.risk.controller.admin.accident.vo.AccidentTypeUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.accident.AccidentTypeDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;

/**
 * 安全风险管理-事故类型 Service 接口
 *
 * @author 广西文船
 */
public interface AccidentTypeService {

    /**
     * 创建安全风险管理-事故类型
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAccidentType(@Valid AccidentTypeCreateReqVO createReqVO);

    /**
     * 更新安全风险管理-事故类型
     *
     * @param updateReqVO 更新信息
     */
    void updateAccidentType(@Valid AccidentTypeUpdateReqVO updateReqVO);

    /**
     * 删除安全风险管理-事故类型
     *
     * @param id 编号
     */
    void deleteAccidentType(Long id);

    /**
     * 获得安全风险管理-事故类型
     *
     * @param id 编号
     * @return 安全风险管理-事故类型
     */
    AccidentTypeDO getAccidentType(Long id);

    /**
     * 获得安全风险管理-事故类型列表
     *
     * @param ids 编号
     * @return 安全风险管理-事故类型列表
     */
    List<AccidentTypeDO> getAccidentTypeList(Collection<Long> ids);

    /**
     * 获得安全风险管理-事故类型分页
     *
     * @param pageReqVO 分页查询
     * @return 安全风险管理-事故类型分页
     */
    PageResult<AccidentTypeDO> getAccidentTypePage(AccidentTypePageReqVO pageReqVO);

    /**
     * 获得安全风险管理-事故类型列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 安全风险管理-事故类型列表
     */
    List<AccidentTypeDO> getAccidentTypeList(AccidentTypeExportReqVO exportReqVO);

}
