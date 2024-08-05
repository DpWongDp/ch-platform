package com.sn.platform.module.knowl.dal.dataobject.trainquestion;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.util.Map;

/**
 * 培训题库 DO
 *
 * @author 广西文船
 */
@TableName(value = "knowl_train_question", autoResultMap = true)
@KeySequence("knowl_train_question_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TrainQuestionDO extends BaseNotDeletedDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 考试题目
     */
    private String name;
    /**
     * 题目类型(knowl_question_type)，0 单选 1 多选 2 判断
     */
    private Integer type;
    /**
     * 题目图片
     */
    private String fileUrl;
    /**
     * 答案解析
     */
    private String parses;
    /**
     * 题目内容Json字符串
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private Map<String, Object> content;
    /**
     * 正确答案，使用","隔开
     */
    private String correctAnswer;
    /**
     * 摆渡同步状态, 0 未同步 1 已同步
     */
    private Integer ferrySync;
}
