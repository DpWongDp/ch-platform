package com.sn.platform.module.infra.service.file;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.infra.api.file.dto.FileResultRespVO;
import com.sn.platform.module.infra.controller.admin.file.vo.file.FileCreateReqVO;
import com.sn.platform.module.infra.controller.admin.file.vo.file.FilePageReqVO;
import com.sn.platform.module.infra.controller.admin.file.vo.file.FilePresignedUrlRespVO;
import com.sn.platform.module.infra.dal.dataobject.file.FileDO;

import java.util.List;

/**
 * 文件 Service 接口
 *
 * @author 芋道源码
 */
public interface FileService {

    /**
     * 获得文件分页
     *
     * @param pageReqVO 分页查询
     * @return 文件分页
     */
    PageResult<FileDO> getFilePage(FilePageReqVO pageReqVO);

    /**
     * 保存文件，并返回文件的访问路径
     *
     * @param name    文件名称
     * @param path    文件路径
     * @param content 文件内容
     * @return 文件路径
     */
    String createFile(String name, String path, byte[] content);

    /**
     * 创建文件
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createFile(FileCreateReqVO createReqVO);

    /**
     * 删除文件
     *
     * @param id 编号
     */
    void deleteFile(Long id) throws Exception;

    /**
     * 获得文件内容
     *
     * @param configId 配置编号
     * @param path     文件路径
     * @return 文件内容
     */
    byte[] getFileContent(Long configId, String path) throws Exception;

    /**
     * 生成文件预签名地址信息
     *
     * @param path 文件路径
     * @return 预签名地址信息
     */
    FilePresignedUrlRespVO getFilePresignedUrl(String path) throws Exception;

    /**
     * 根据id获取文件信息
     * @param id 文件id
     * @return 文件信息
     */
    FileResultRespVO getFileById(Long id);

    /**
     * 根据MD5获取文件信息
     * @param md5 文件md5
     * @return 文件信息
     */
    FileResultRespVO getFileByMd5(String md5);

    /**
     * 获得文件内容
     *
     * @param name 文件名称
     * @return 文件内容
     */
    public byte[] getFileContentByOrPath(String name) throws Exception;

    /**
     * 删除文件
     *
     * @param name 编号
     */
    void deleteByName(String name) throws Exception;
    /**
     * 保存文件，并返回文件基本信息
     *
     * @param name 文件名称
     * @param path 文件路径
     * @param content 文件内容
     * @return 文件基本信息
     */
    FileResultRespVO createFilesOrigin(String name, String path, byte[] content);

    /**
     * 根据path获取文件URL
     * @param path 文件id
     * @return url
     */
    String getUrlByPath(String path);

    List<FileResultRespVO> getFileListByids(String ids);

    /**
     * 获得文件内容
     *
     * @param url 文件路径
     * @return 文件内容
     */
    public byte[] getFileContentByPath(String url) throws Exception;

    /**
     * 保存文件，并返回文件基本信息
     *
     * @param name 文件名称
     * @param path 文件路径
     * @param content 文件内容
     * @return 文件基本信息
     */
    FileResultRespVO createFiles(String name, String path, byte[] content);
}
