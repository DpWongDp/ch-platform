package com.sn.platform.module.knowl.dal.dataobject.others;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

/**
 * 安全知识其他库 DO
 *
 * @author 超级管理员
 */
@TableName("knowl_others")
@KeySequence("knowl_others_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OthersDO extends BaseNotDeletedDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 附件编号
     */
    private String attachCode;
    /**
     * 附件名称
     */
    private String attachName;
    /**
     * 状态，0 失效 1生效
     */
    private Integer state;
    /**
     * 附件Url
     */
    private String fileUrl;

}
