package com.sn.platform.module.assets.dal.dataobject.toolfile;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 计量工具设备资料 DO
 *
 * @author 广西文船
 */
@TableName("assets_tool_file")
@KeySequence("assets_tool_file_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ToolFileDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 计量工具id
     */
    private Long meteringToolId;
    /**
     * 文件名称
     */
    private String fileName;
    /**
     * 文件id
     */
    private Long fileId;

}
