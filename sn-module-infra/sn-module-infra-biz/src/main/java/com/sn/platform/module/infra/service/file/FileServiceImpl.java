package com.sn.platform.module.infra.service.file;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.io.FileUtils;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.infra.api.file.dto.FileResultRespVO;
import com.sn.platform.module.infra.controller.admin.file.vo.file.FileCreateReqVO;
import com.sn.platform.module.infra.controller.admin.file.vo.file.FilePageReqVO;
import com.sn.platform.module.infra.controller.admin.file.vo.file.FilePresignedUrlRespVO;
import com.sn.platform.module.infra.convert.file.FileConvert;
import com.sn.platform.module.infra.dal.dataobject.file.FileDO;
import com.sn.platform.module.infra.dal.mysql.file.FileMapper;
import com.sn.platform.module.infra.framework.file.core.client.FileClient;
import com.sn.platform.module.infra.framework.file.core.client.s3.FilePresignedUrlRespDTO;
import com.sn.platform.module.infra.framework.file.core.utils.FileTypeUtils;
import jakarta.annotation.Resource;
import lombok.SneakyThrows;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.infra.enums.ErrorCodeConstants.FILE_NOT_EXISTS;
import static org.apache.commons.math3.fitting.leastsquares.GaussNewtonOptimizer.Decomposition.QR;

/**
 * 文件 Service 实现类
 *
 * @author 芋道源码
 */
@Service
public class FileServiceImpl implements FileService {

    @Resource
    private FileConfigService fileConfigService;

    @Resource
    private FileMapper fileMapper;

    @Override
    public PageResult<FileDO> getFilePage(FilePageReqVO pageReqVO) {
        return fileMapper.selectPage(pageReqVO);
    }

    @Override
    @SneakyThrows
    public String createFile(String name, String path, byte[] content) {
        String uuid = IdUtil.simpleUUID();
        // 计算默认的 path 名
        String type = FileTypeUtils.getMineType(content, name);
        if (StrUtil.isEmpty(path)) {
            path = FileUtils.generatePath(content, name);
        }
        // 如果 name 为空，则使用 path 填充
        if (StrUtil.isEmpty(name)) {
            name = path;
        }

        // 上传到文件存储器
        FileClient client = fileConfigService.getMasterFileClient();
        Assert.notNull(client, "客户端(master) 不能为空");
        String url = client.upload(content, path, type);

        // 保存到数据库
        FileDO file = new FileDO();
        file.setConfigId(client.getId());
        file.setName(name);
        file.setPath(path);
        file.setUrl(url);
        file.setType(type);
        file.setSize(content.length);
        fileMapper.insert(file);
        return url;
    }

    @Override
    public Long createFile(FileCreateReqVO createReqVO) {
        FileDO file = BeanUtils.toBean(createReqVO, FileDO.class);
        fileMapper.insert(file);
        return file.getId();
    }

    @Override
    public void deleteFile(Long id) throws Exception {
        // 校验存在
        FileDO file = validateFileExists(id);

        // 从文件存储器中删除
        FileClient client = fileConfigService.getFileClient(file.getConfigId());
        Assert.notNull(client, "客户端({}) 不能为空", file.getConfigId());
        client.delete(file.getPath());

        // 删除记录
        fileMapper.deleteById(id);
    }

    private FileDO validateFileExists(Long id) {
        FileDO fileDO = fileMapper.selectById(id);
        if (fileDO == null) {
            throw exception(FILE_NOT_EXISTS);
        }
        return fileDO;
    }

    @Override
    public byte[] getFileContent(Long configId, String path) throws Exception {
        FileClient client = fileConfigService.getFileClient(configId);
        Assert.notNull(client, "客户端({}) 不能为空", configId);
        return client.getContent(path);
    }

    @Override
    public FilePresignedUrlRespVO getFilePresignedUrl(String path) throws Exception {
        FileClient fileClient = fileConfigService.getMasterFileClient();
        FilePresignedUrlRespDTO presignedObjectUrl = fileClient.getPresignedObjectUrl(path);
        return BeanUtils.toBean(presignedObjectUrl, FilePresignedUrlRespVO.class,
                object -> object.setConfigId(fileClient.getId()));
    }

    @Override
    @SneakyThrows
    public FileResultRespVO createFiles(String name, String path, byte[] content) {
        String uuid = IdUtil.simpleUUID();
        // 计算默认的 path 名
        String type = FileTypeUtils.getMineType(content, name);
        if (StrUtil.isEmpty(path)) {
            path = FileUtils.generatePath(content, name);
        }
        // 如果 name 使用uuid进行重命名
        name = uuid + "." + FileUtils.getFileSuff(content, name);
        //将path进行格式化，把文件名进行uuid替换
        if (!path.equals(QR)) {
            path = path.substring(0, path.lastIndexOf("/") + 1) + name;
        }
        // 上传到文件存储器
        FileClient client = fileConfigService.getMasterFileClient();
        Assert.notNull(client, "客户端(master) 不能为空");
        String url = client.upload(content, path, type);

        // 保存到数据库
        FileDO file = new FileDO();
        file.setConfigId(client.getId());
        file.setName(name);
        file.setPath(path);
        file.setUrl(url);
        file.setType(type);
        file.setSize(content.length);
        fileMapper.insert(file);
        FileResultRespVO fileResultRespVO = BeanUtils.toBean(file, FileResultRespVO.class);
        fileResultRespVO.setId(file.getId());
        return fileResultRespVO;
    }

    @Override
    public List<FileResultRespVO> getFileListByids(String ids) {
        List<FileResultRespVO> list = new ArrayList<>();
        if (StringUtils.isNotEmpty(ids)) {
            String[] idArray = ids.split(",");
            List<String> stringList = Arrays.asList(idArray);
            List<FileDO> fileDOList = this.fileMapper.selectBatchIds(stringList);
            list = FileConvert.INSTANCE.convertResultList(fileDOList);
        }
        return list;
    }

    @Override
    public FileResultRespVO getFileById(Long id) {
        FileDO fileDO = this.fileMapper.selectById(id);
        return FileConvert.INSTANCE.convertResult(fileDO);
    }

    @Override
    public FileResultRespVO getFileByMd5(String md5) {
        FileDO fileDO = this.fileMapper.selectOne(Wrappers.<FileDO>lambdaQuery()
                .eq(FileDO::getSign, md5));
        if (null == fileDO) {
//            throw new ServiceException("文件为空！")
        }
        return FileConvert.INSTANCE.convertResult(fileDO);
    }

    @Override
    public byte[] getFileContentByPath(String url) throws Exception {
        List<FileDO> fileDOS = fileMapper.selectList(FileDO::getUrl, url);
        byte[] content = null;
        if (fileDOS.size() > 0) {
            FileClient client = fileConfigService.getFileClient(fileDOS.get(0).getConfigId());
            content = client.getContent(fileDOS.get(0).getPath());
        }
        return content;
    }

    @Override
    public byte[] getFileContentByOrPath(String name) throws Exception {
        List<FileDO> fileDOS = fileMapper.selectList(FileDO::getPath, name);
        byte[] content = null;
        if (fileDOS.size() > 0) {
            FileClient client = fileConfigService.getFileClient(fileDOS.get(0).getConfigId());
            content = client.getContent(fileDOS.get(0).getPath());
        }
        return content;
    }

    @Override
    @SneakyThrows
    public FileResultRespVO createFilesOrigin(String name, String path, byte[] content) {
        String uuid = IdUtil.simpleUUID();
        // 计算默认的 path 名
        String type = FileTypeUtils.getMineType(content, name);
        if (StrUtil.isEmpty(path)) {
            path = FileUtils.generatePath(content, name);
        }
        // 上传到文件存储器
        FileClient client = fileConfigService.getMasterFileClient();
        Assert.notNull(client, "客户端(master) 不能为空");
        String url = client.upload(content, path, type);

        // 保存到数据库
        FileDO file = new FileDO();
        file.setConfigId(client.getId());
        file.setName(name);
        file.setPath(path);
        file.setUrl(url);
        file.setType(type);
        file.setSize(content.length);
        fileMapper.insert(file);
        FileResultRespVO fileResultRespVO = FileConvert.INSTANCE.convertResult(file);
        fileResultRespVO.setId(file.getId());
        return fileResultRespVO;
    }

    @Override
    public void deleteByName(String name) throws Exception {
        List<FileDO> fileDOS = fileMapper.selectList(FileDO::getName, name);
        // 从文件存储器中删除
        FileClient client = fileConfigService.getFileClient(fileDOS.get(0).getConfigId());
        Assert.notNull(client, "客户端({}) 不能为空", fileDOS.get(0).getConfigId());
        client.delete(name);
        // 删除记录
        fileMapper.deleteById(fileDOS.get(0).getId());
    }

        @Override
    public String getUrlByPath(String path) {
        LambdaQueryWrapper<FileDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, FileDO::getPath, path).orderByDesc(FileDO::getCreateTime);
        List<FileDO> fileDO = fileMapper.selectList(lqw);
        if (fileDO.size() > 0) {
            return fileDO.get(0).getUrl();
        }
        return "";
    }
}
