package com.sn.platform.module.knowl.dal.dataobject.examineuserbind;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import lombok.*;

import java.util.Map;

/**
 * 考试用户绑定 DO
 *
 * @author 广西文船
 */
@TableName(value = "knowl_examine_user_bind", autoResultMap = true)
@KeySequence("knowl_examine_user_bind_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamineUserBindDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 考试计划id
     */
    private Long examineInfoId;
    /**
     * 试卷id
     */
    private Long papersId;
    /**
     * 用户id
     */
    private Long userId;
    /**
     * 用户名称
     */
    private String userName;
    /**
     * 考试状态: -1待考 0缺考 1参考
     */
    private Integer examineState;
    /**
     * 考试结果: 0不合格 1合格
     */
    private Integer examineResult;
    /**
     * 考试成绩
     */
    private Integer resultNum;
    /**
     * 试卷内容,以json字符串存储
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private Map<String, Object> papersContent;

}
