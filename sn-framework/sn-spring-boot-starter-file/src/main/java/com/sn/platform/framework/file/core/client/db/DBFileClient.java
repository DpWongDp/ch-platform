package com.sn.platform.framework.file.core.client.db;

import cn.hutool.extra.spring.SpringUtil;
import com.sn.platform.framework.file.core.client.AbstractFileClient;

import java.util.List;

/**
 * 基于 DB 存储的文件客户端的配置类
 *
 * @author ""
 */
public class DBFileClient extends AbstractFileClient<DBFileClientConfig> {

    private DBFileContentFrameworkDAO dao;

    public DBFileClient(Long id, DBFileClientConfig config) {
        super(id, config);
    }

    @Override
    protected void doInit() {
    }

    @Override
    public String upload(byte[] content, String path, String type) {
        getDao().insert(getId(), path, content);
        // 拼接返回路径
        return super.formatFileUrl(config.getDomain(), path);
    }

    @Override
    public String uploadSlice(byte[] content, String path, String type) throws Exception {
        throw new IllegalAccessException("DB存储-暂不支持分片上传功能");
    }

    @Override
    public String mergeSliceFile(List<String> objects, String path) throws Exception {
        throw new IllegalAccessException("DB存储-暂不支持分片合并功能");
    }

    @Override
    public void delete(String path) {
        getDao().delete(getId(), path);
    }

    @Override
    public byte[] getContent(String path) {
        return getDao().selectContent(getId(), path);
    }

    private DBFileContentFrameworkDAO getDao() {
        // 延迟获取，因为 SpringUtil 初始化太慢
        if (dao == null) {
            dao = SpringUtil.getBean(DBFileContentFrameworkDAO.class);
        }
        return dao;
    }

}
