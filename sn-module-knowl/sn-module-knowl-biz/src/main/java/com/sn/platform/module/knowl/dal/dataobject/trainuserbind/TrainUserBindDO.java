package com.sn.platform.module.knowl.dal.dataobject.trainuserbind;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import lombok.*;

import java.util.Map;

/**
 * 培训用户绑定 DO
 *
 * @author 广西文船
 */
@TableName(value = "knowl_train_user_bind", autoResultMap = true)
@KeySequence("knowl_train_user_bind_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TrainUserBindDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 培训计划id
     */
    private Long trainInfoId;
    /**
     * 用户id
     */
    private Long userId;
    /**
     * 用户名称
     */
    private String userName;
    /**
     * 完成情况，0未完成 1已完成
     */
    private Integer finished;
    /**
     * 培训内容，json字符串存储
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private Map<String, Object> trainContent;
    /**
     * 签名文件
     */
    private String signUrl;

}
