package com.sn.platform.module.assets.service.elasticsearch;

import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.es.doc.IDocument;
import com.sn.platform.framework.es.mapper.DeviceDocumentMapper;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import lombok.extern.slf4j.Slf4j;
import org.dromara.easyes.core.kernel.BaseEsMapper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

/**
 * ES统一操作服务类
 * 因为存在异步方法，需要将异步AOP处理所以要单独开一个类
 * @author LLD
 * @date 2025/3/19
 */
@Slf4j
@Service
public class ElasticsearchServiceImpl implements ElasticsearchService {

    private final RedisUtil redisUtil;

    public ElasticsearchServiceImpl(RedisUtil redisUtil) {
        this.redisUtil = redisUtil;
    }

    @Async("elasticsearchTaskExecutor")
    @Override
    public void asyncToES(BaseEsMapper mapper, String indexName, DeviceDO device, IDocument document) {
        // 检查并创建索引
        DeviceDocumentMapper.checkAndCreateIndex(
                indexName::toString,
                device::getProductId,
                redisUtil::hasKey,
                mapper::existsIndex,
                redisUtil::set,
                mapper::createIndex
        );
        // 落库处理
        mapper.insert(document, indexName);
        log.info("[asyncToES]异步数据落库ES成功，索引:[{}],内容:[{}]",
                indexName, JSONUtil.toJsonStr(document));
    }
}
