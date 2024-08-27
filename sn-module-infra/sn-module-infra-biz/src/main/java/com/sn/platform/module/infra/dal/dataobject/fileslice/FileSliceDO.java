package com.sn.platform.module.infra.dal.dataobject.fileslice;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

/**
 * 分片文件 DO
 *
 * @author 超级管理员
 */
@TableName("infra_file_slice")
@KeySequence("infra_file_slice_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FileSliceDO extends BaseNotDeletedDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 配置编号
     */
    private Long configId;
    /**
     * 父文件key
     */
    private String parentKey;
    /**
     * 文件路径
     */
    private String path;
    /**
     * 文件 URL
     */
    private String url;
    /**
     * 文件类型
     */
    private String type;
    /**
     * 文件大小
     */
    private Integer size;
    /**
     * 分片文件页数
     */
    private Integer pageNum;

}
