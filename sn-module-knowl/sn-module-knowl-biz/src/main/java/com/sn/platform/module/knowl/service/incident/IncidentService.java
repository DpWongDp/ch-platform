package com.sn.platform.module.knowl.service.incident;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.incident.vo.IncidentCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.incident.vo.IncidentExportReqVO;
import com.sn.platform.module.knowl.controller.admin.incident.vo.IncidentPageReqVO;
import com.sn.platform.module.knowl.controller.admin.incident.vo.IncidentUpdateReqVO;
import com.sn.platform.module.knowl.dal.dataobject.incident.IncidentDO;
import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 安全知识事故案例库 Service 接口
 *
 * @author 广西文船
 */
public interface IncidentService {

    /**
     * 事故案例库文件上传，固定文件上传路径knowl/incident/
     * @param file 文件
     * @return 文件路径url
     */
    String uploadIncidentFile(MultipartFile file) throws IOException;

    /**
     * 创建安全知识事故案例库
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createIncident(@Valid IncidentCreateReqVO createReqVO);

    /**
     * 更新安全知识事故案例库
     *
     * @param updateReqVO 更新信息
     */
    void updateIncident(@Valid IncidentUpdateReqVO updateReqVO);

    /**
     * 删除安全知识事故案例库
     *
     * @param id 编号
     */
    void deleteIncident(Long id);

    /**
     * 批量删除安全知识事故案例库
     * @param ids ids
     */
    void deleteBatchIncident(Set<Long> ids);

    /**
     * 获得安全知识事故案例库
     *
     * @param id 编号
     * @return 安全知识事故案例库
     */
    IncidentDO getIncident(Long id);

    /**
     * 获得安全知识事故案例库列表
     *
     * @param ids 编号
     * @return 安全知识事故案例库列表
     */
    List<IncidentDO> getIncidentList(Collection<Long> ids);

    /**
     * 获得安全知识事故案例库分页
     *
     * @param pageReqVO 分页查询
     * @return 安全知识事故案例库分页
     */
    PageResult<IncidentDO> getIncidentPage(IncidentPageReqVO pageReqVO);

    /**
     * 获得安全知识事故案例库列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 安全知识事故案例库列表
     */
    List<IncidentDO> getIncidentList(IncidentExportReqVO exportReqVO);

}
