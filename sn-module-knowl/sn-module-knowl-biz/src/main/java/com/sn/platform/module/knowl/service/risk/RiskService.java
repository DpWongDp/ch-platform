package com.sn.platform.module.knowl.service.risk;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.risk.vo.RiskCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.risk.vo.RiskExportReqVO;
import com.sn.platform.module.knowl.controller.admin.risk.vo.RiskPageReqVO;
import com.sn.platform.module.knowl.controller.admin.risk.vo.RiskUpdateReqVO;
import com.sn.platform.module.knowl.dal.dataobject.risk.RiskDO;
import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 安全知识行业风险库 Service 接口
 *
 * @author 广西文船
 */
public interface RiskService {

    /**
     * 行业风险库文件上传，固定文件上传路径knowl/risk/
     * @param file 文件
     * @return 文件路径url
     */
    String uploadRiskFile(MultipartFile file) throws IOException;

    /**
     * 创建安全知识行业风险库
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createRisk(@Valid RiskCreateReqVO createReqVO);

    /**
     * 更新安全知识行业风险库
     *
     * @param updateReqVO 更新信息
     */
    void updateRisk(@Valid RiskUpdateReqVO updateReqVO);

    /**
     * 删除安全知识行业风险库
     *
     * @param id 编号
     */
    void deleteRisk(Long id);

    /**
     * 批量删除安全知识行业风险库
     * @param ids ids
     */
    void deleteBatchRisk(Set<Long> ids);

    /**
     * 获得安全知识行业风险库
     *
     * @param id 编号
     * @return 安全知识行业风险库
     */
    RiskDO getRisk(Long id);

    /**
     * 获得安全知识行业风险库列表
     *
     * @param ids 编号
     * @return 安全知识行业风险库列表
     */
    List<RiskDO> getRiskList(Collection<Long> ids);

    /**
     * 获得安全知识行业风险库分页
     *
     * @param pageReqVO 分页查询
     * @return 安全知识行业风险库分页
     */
    PageResult<RiskDO> getRiskPage(RiskPageReqVO pageReqVO);

    /**
     * 获得安全知识行业风险库列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 安全知识行业风险库列表
     */
    List<RiskDO> getRiskList(RiskExportReqVO exportReqVO);

}
