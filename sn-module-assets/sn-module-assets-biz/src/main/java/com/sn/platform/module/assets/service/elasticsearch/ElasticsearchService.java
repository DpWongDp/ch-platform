package com.sn.platform.module.assets.service.elasticsearch;

import com.sn.platform.framework.es.doc.IDocument;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import org.dromara.easyes.core.kernel.BaseEsMapper;

/**
 * @author LLD
 * @date 2025/3/19
 */
public interface ElasticsearchService {


    /**
     * 异步落库ES
     * @param mapper 执行Mapper
     * @param indexName 索引
     * @param device 设备信息
     * @param document 文本
     */
    void asyncToES(BaseEsMapper mapper, String indexName, DeviceDO device,
                   IDocument document);
}
