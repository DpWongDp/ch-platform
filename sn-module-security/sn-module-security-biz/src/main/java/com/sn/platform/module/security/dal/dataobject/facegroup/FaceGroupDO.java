package com.sn.platform.module.security.dal.dataobject.facegroup;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * 人脸组管理 DO
 *
 * @author ZhangHH
 */
@TableName("security_face_group")
@KeySequence("security_face_group_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FaceGroupDO extends BaseDO {

    /**
     * 主键id
     */
    @TableId(type = IdType.INPUT)
    @Schema(description = "id")
    private String id;
    /**
     * 名称
     */
    @Schema(description = "名称")
    private String name;
    /**
     * 描述
     */
    @Schema(description = "描述")
    private String description;
    /**
     * 对侧返回的人脸唯一标识
     */
    @Schema(description = "对侧返回的人脸唯一标识")
    private String indexCode;
    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remarks;

}
