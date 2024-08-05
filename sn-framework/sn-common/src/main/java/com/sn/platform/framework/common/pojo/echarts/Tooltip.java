package com.sn.platform.framework.common.pojo.echarts;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author laona
 * @since 2023/4/20
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Tooltip {
	/**
	 * 触发类型。
	 */
	private String trigger;
	/**
	 * 文本标签文字的格式化器。
	 */
	private String formatter;
}
