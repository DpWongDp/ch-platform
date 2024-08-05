package com.sn.platform.module.knowl.dal.dataobject.laws;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 安全知识法规库 DO
 *
 * @author 广西文船
 */
@TableName("knowl_laws")
@KeySequence("knowl_laws_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LawsDO extends BaseNotDeletedDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 状态，0 失效 1生效
     */
    private Integer state;
    /**
     * 附件编号
     */
    private String attachCode;
    /**
     * 附件名称
     */
    private String attachName;
    /**
     * 发布时间
     */
    private LocalDateTime issuedTime;
    /**
     * 生效时间
     */
    private LocalDateTime effectiveTime;
    /**
     * 发布单位
     */
    private String issuedUnit;
    /**
     * 效力级别, 0 国家法律 1 国家标准 2 部门规章
     */
    private Integer potencyLevel;
    /**
     * 附件Id
     */
    private String fileUrl;

}
