package com.sn.platform.framework.common.pojo.echarts;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * <h1>直角坐标系内绘图网格</h1>
 * @author laona
 * @since 2023/4/20
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Grid {
	/**
	 * grid 组件离容器上侧的距离。
	 */
	private String top;
	/**
	 * grid 组件离容器左侧的距离。
	 */
	private String left;
	/**
	 * grid 组件离容器右侧的距离。
	 */
	private String right;
	/**
	 * grid 组件离容器下侧的距离。
	 */
	private String bottom;
	/**
	 * grid 区域是否包含坐标轴的刻度标签
	 */
	private Boolean containLabel;
}
