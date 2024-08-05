package com.sn.platform.module.risk.dal.dataobject.inspectsignin;

import com.baomidou.mybatisplus.annotation.*;
import lombok.*;
import org.apache.ibatis.type.JdbcType;

import java.time.LocalDateTime;

/**
 * 检查人员签到 DO
 *
 * @author 广西文船
 */
@TableName("risk_inspect_sign_in")
@KeySequence("risk_inspect_sign_in_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InspectSignInDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 检查计划ID
     */
    private Long recordId;
    /**
     * 检查计划名称
     */
    private String recordName;
    /**
     * 类型(0未报到,1已签到,2请假)
     */
    private Byte type;
    /**
     * 检查人员ID
     */
    private String inspectorId;
    /**
     * 检查人员姓名
     */
    private String inspectorName;
    /**
     * 签发人签名图片
     */
    private String signInPic;
    /**
     * 创建时间
     */
    private LocalDateTime signInTime;
    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 创建者，目前使用 SysUser 的 id 编号
     *
     * 使用 String 类型的原因是，未来可能会存在非数值的情况，留好拓展性。
     */
    @TableField(fill = FieldFill.INSERT, jdbcType = JdbcType.VARCHAR)
    private String creator;
}
