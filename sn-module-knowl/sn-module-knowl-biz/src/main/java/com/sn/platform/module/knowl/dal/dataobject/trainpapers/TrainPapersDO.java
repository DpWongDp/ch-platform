package com.sn.platform.module.knowl.dal.dataobject.trainpapers;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.util.Map;

/**
 * 培训试卷 DO
 *
 * @author 广西文船
 */
@TableName(value ="knowl_train_papers", autoResultMap = true)
@KeySequence("knowl_train_papers_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TrainPapersDO extends BaseNotDeletedDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 试卷名称
     */
    private String name;
    /**
     * 试卷类型(knowl_papers_type)
     */
    private Integer type;
    /**
     * 总分
     */
    private Integer total;
    /**
     * 启停状态(flow_status)，0停用 1启用
     */
    private Integer state;
    /**
     * 合格分
     */
    private Integer passTotal;
    /**
     * 题目内容json字符串
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private Map<String, Object> content;
    /**
     * 摆渡同步状态, 0 未同步 1 已同步
     */
    private Integer ferrySync;

}
