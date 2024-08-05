package com.sn.platform.module.event.controller.admin.centerorder.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author ZHH
 * @description 维度统计VO
 * @date 2023/11/13 15:49
 */
@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
public class CenterOrderDimensionVO implements Serializable {
	private static final long serialVersionUID = 3916688327771079294L;
	/**
	 * 维度
	 */
	private String dimension;
	/**
	 * 总量
	 */
	private BigDecimal total;
}
