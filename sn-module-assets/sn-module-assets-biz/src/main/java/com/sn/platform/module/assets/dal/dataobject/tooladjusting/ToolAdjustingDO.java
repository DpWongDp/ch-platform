package com.sn.platform.module.assets.dal.dataobject.tooladjusting;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 计量工具校准 DO
 *
 * @author 广西文船
 */
@TableName("assets_tool_adjusting")
@KeySequence("assets_tool_adjusting_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ToolAdjustingDO extends BaseNotDeletedDO {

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
     * 工单编号
     */
    private String workCode;
    /**
     * 证书编号
     */
    private String certificateCode;
    /**
     * 有效日期
     */
    private LocalDateTime validTime;
    /**
     * 校准时间
     */
    private LocalDateTime adjustingTime;
    /**
     * 接收时间
     */
    private LocalDateTime receiptTime;
    /**
     * 签发时间
     */
    private LocalDateTime signTime;
    /**
     * 签发人id
     */
    private Long signerId;
    /**
     * 签发人名称
     */
    private String signerName;
    /**
     * 校验人id
     */
    private Long verifierId;
    /**
     * 校验人名称
     */
    private String verifierName;
    /**
     * 校准人id
     */
    private Long authorizerId;
    /**
     * 校准人名称
     */
    private String authorizerName;
    /**
     * 校验报告附件url
     */
    private String reportUrl;
    /**
     * 处理状态，0 待处理 1 处理中 2 已处理
     */
    private Integer state;

}
