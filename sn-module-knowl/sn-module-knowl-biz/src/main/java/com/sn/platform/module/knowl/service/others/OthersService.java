package com.sn.platform.module.knowl.service.others;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.knowl.controller.admin.others.vo.OthersCreateReqVO;
import com.sn.platform.module.knowl.controller.admin.others.vo.OthersExportReqVO;
import com.sn.platform.module.knowl.controller.admin.others.vo.OthersPageReqVO;
import com.sn.platform.module.knowl.controller.admin.others.vo.OthersUpdateReqVO;
import com.sn.platform.module.knowl.dal.dataobject.others.OthersDO;
import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 安全知识其他库 Service 接口
 *
 * @author 超级管理员
 */
public interface OthersService {


    /**
     * 上传安全知识其他库文件,固定文件上传路径为/knowl/others
     * @param file
     * @return
     * @throws IOException
     */
    String uploadLawsFile(MultipartFile file) throws IOException;

    /**
     * 创建安全知识其他库
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOthers(@Valid OthersCreateReqVO createReqVO);

    /**
     * 更新安全知识其他库
     *
     * @param updateReqVO 更新信息
     */
    void updateOthers(@Valid OthersUpdateReqVO updateReqVO);

    /**
     * 删除安全知识其他库
     *
     * @param id 编号
     */
    void deleteOthers(Long id);

    /**
    * 批量删除安全知识其他库
    * @param ids ids
    */
    void deleteBatchOthers(Set<Long> ids);

    /**
     * 获得安全知识其他库
     *
     * @param id 编号
     * @return 安全知识其他库
     */
    OthersDO getOthers(Long id);

    /**
     * 获得安全知识其他库列表
     *
     * @param ids 编号
     * @return 安全知识其他库列表
     */
    List<OthersDO> getOthersList(Collection<Long> ids);

    /**
     * 获得安全知识其他库分页
     *
     * @param pageReqVO 分页查询
     * @return 安全知识其他库分页
     */
    PageResult<OthersDO> getOthersPage(OthersPageReqVO pageReqVO);

    /**
     * 获得安全知识其他库列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 安全知识其他库列表
     */
    List<OthersDO> getOthersList(OthersExportReqVO exportReqVO);


    /**
    * 获得所有安全知识其他库列表
    *
    * @return 安全知识其他库列表
    */
    List<OthersDO> getAllOthersList();

}
