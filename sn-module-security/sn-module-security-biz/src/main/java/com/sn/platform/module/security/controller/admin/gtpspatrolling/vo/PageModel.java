package com.sn.platform.module.security.controller.admin.gtpspatrolling.vo;

import lombok.Data;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

@Data
public class PageModel<T> {
	// 当前第几页
	private int pageNum;
	// 每页行数
	private int pageSize;
	// 数据集合
	// jquery.dataTable 数据集合
	private List<T> data;
	// jquery.dataTable 记录总数
	private Integer recordsTotal;
	
	private Integer recordsFiltered;
	
	public PageModel() {
		super();
	}
	
	public PageModel(int pageNum, int pageSize) {
		this.pageNum = pageNum;
		this.pageSize = pageSize;
	}
	
	public PageModel(int pageNum, int pageSize, int recordsTotal) {
		this.pageNum = pageNum;
		this.pageSize = pageSize;
		this.recordsTotal = recordsTotal;
		this.data = new ArrayList<>();
	}
	
	/**
	 * <h2>获取默认分页模型</h2>
	 *
	 * @return 默认当前页:1, 每页数量:10
	 */
	public static <T> PageModel<T> defaultPageModel() {
		return new PageModel<T>(1, 10);
	}
	
	/**
	 * <h2>将 list 转换成 PageModel 对象</h2>
	 *
	 * @param pageNum  当前页码
	 * @param pageSize 每页数量
	 * @param total    数据总条数
	 * @param list     list对象
	 * @param <T>      实体
	 * @return {@linkplain PageModel 分页对象}
	 */
	public static <T> PageModel<T> of(int pageNum, int pageSize, int total, List<T> list) {
		if (CollectionUtils.isEmpty(list)) {
			return new PageModel<>();
		}
		PageModel<T> result = new PageModel<>(pageNum, pageSize, total);
		result.setData(list);
		return result;
	}
	
	/**
	 * <h2>将 list 转换成 PageModel 对象</h2>
	 *
	 * @param pageNum  当前页码
	 * @param pageSize 每页数量
	 * @param total    数据总条数
	 * @param list     list对象
	 * @param <T>      实体
	 * @return {@linkplain PageModel 分页对象}
	 */
	public static <T> PageModel<T> of(long pageNum, long pageSize, long total, List<T> list) {
		if (CollectionUtils.isEmpty(list)) {
			return new PageModel<>();
		}
		PageModel<T> result = new PageModel<>((int) pageNum, (int) pageSize, (int) total);
		result.setData(list);
		return result;
	}
}