package com.sn.platform.module.infra.framework.file.core.client.local;

import cn.hutool.core.io.FileUtil;
import com.sn.platform.module.infra.framework.file.core.client.AbstractFileClient;

import java.io.File;
import java.util.List;

/**
 * 本地文件客户端
 *
 * @author 芋道源码
 */
public class LocalFileClient extends AbstractFileClient<LocalFileClientConfig> {

    public LocalFileClient(Long id, LocalFileClientConfig config) {
        super(id, config);
    }

    @Override
    protected void doInit() {
        // 补全风格。例如说 Linux 是 /，Windows 是 \
        if (!config.getBasePath().endsWith(File.separator)) {
            config.setBasePath(config.getBasePath() + File.separator);
        }
    }

    @Override
    public String upload(byte[] content, String path, String type) {
        // 执行写入
        String filePath = getFilePath(path);
        FileUtil.writeBytes(content, filePath);
        // 拼接返回路径
        return super.formatFileUrl(config.getDomain(), path);
    }

    @Override
    public String uploadSlice(byte[] content, String path, String type) throws Exception {
        throw new IllegalAccessException("本地文件-暂不支持分片上传功能");
    }

    @Override
    public String mergeSliceFile(List<String> objects, String path) throws Exception {
        throw new IllegalAccessException("本地文件-暂不支持分片合并功能");
    }

    @Override
    public void delete(String path) {
        String filePath = getFilePath(path);
        FileUtil.del(filePath);
    }

    @Override
    public byte[] getContent(String path) {
        String filePath = getFilePath(path);
        return FileUtil.readBytes(filePath);
    }

    private String getFilePath(String path) {
        return config.getBasePath() + path;
    }

}
