package com.sn.platform.module.infra.framework.file.core.client;

import com.sn.platform.module.infra.framework.file.core.client.s3.FilePresignedUrlRespDTO;

import java.util.List;

/**
 * 文件客户端
 *
 * @author 芋道源码
 */
public interface FileClient {

    /**
     * 获得客户端编号
     *
     * @return 客户端编号
     */
    Long getId();

    /**
     * 上传文件
     *
     * @param content 文件流
     * @param path    相对路径
     * @return 完整路径，即 HTTP 访问地址
     * @throws Exception 上传文件时，抛出 Exception 异常
     */
    String upload(byte[] content, String path, String type) throws Exception;

    /**
     * 上传分片文件
     * @param content 文件流
     * @param path 相对路径
     * @param type 文件类型
     * @return 完整路径，即 HTTP 访问地址
     * @throws Exception 上传文件时，抛出 Exception 异常
     */
    String uploadSlice(byte[] content, String path, String type) throws Exception;

    /**
     * 合并分片文件
     * @param objects 待合并分片
     * @param path 文件路径
     * @return 完整路径，即 HTTP 访问地址
     */
    String mergeSliceFile(List<String> objects, String path) throws Exception;

    /**
     * 删除文件
     *
     * @param path 相对路径
     * @throws Exception 删除文件时，抛出 Exception 异常
     */
    void delete(String path) throws Exception;

    /**
     * 获得文件的内容
     *
     * @param path 相对路径
     * @return 文件的内容
     */
    byte[] getContent(String path) throws Exception;

    /**
     * 获得文件预签名地址
     *
     * @param path 相对路径
     * @return 文件预签名地址
     */
    default FilePresignedUrlRespDTO getPresignedObjectUrl(String path) throws Exception {
        throw new UnsupportedOperationException("不支持的操作");
    }

}
