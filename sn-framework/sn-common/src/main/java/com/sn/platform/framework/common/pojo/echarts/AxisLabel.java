package com.sn.platform.framework.common.pojo.echarts;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * @author laona
 * @since 2023/4/20
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AxisLabel {
	/**
	 * 文本样式
	 */
	private Map<String, Object> textStyle;
	/**
	 * 坐标轴刻度的显示间隔，在类目轴中有效。
	 */
	private Integer interval;
	/**
	 * 旋转角度
	 */
	private Integer rotate;
}
