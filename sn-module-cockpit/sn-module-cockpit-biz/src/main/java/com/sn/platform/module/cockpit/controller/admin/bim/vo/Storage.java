/**============================================================
 * 版权： 晟能研发部 版权所有 (c) 2017 - 2018
 * 文件： com.sunente.framework.bean.sp
 * 所含类: Storage.java
 * 说明 仓库实体：
 * 修改记录：
 * 日期				作者					版本		内容
 * =============================================================
 * 2018-06-01	    XingZhong.Li	    1.0		建立此文件,实现基本功能
 * =============================================================*/
package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import java.util.List;


public class Storage {

	private static final long serialVersionUID = 3371982349465760505L;
	/**
	* 父级类型
	* */
	private Storage parent;	
	/**
	* 父级id
	* */
	private String  parentId; 
	/**
	* 所有父级路径
	* */
	private String  parentIds; 
	/**
	* 库位名称
	* */
    private String  storageName;
    /**
	* 库位地址
	* */
    private String  storageAddress;
    /**
	* 排序
	* */
    private int     sort;
    /**
	* 子库位
	* */
	private List<Storage> children;
	
	public int getSort() {
		return sort;
	}
	public void setSort(int sort) {
		this.sort = sort;
	}
	public Storage getParent() {
		return parent;
	}
	public void setParent(Storage parent) {
		this.parent = parent;
	}
	public String getParentId() {
		return parentId;
	}
	public void setParentId(String parentId) {
		this.parentId = parentId;
	}
	public String getParentIds() {
		return parentIds;
	}
	public void setParentIds(String parentIds) {
		this.parentIds = parentIds;
	}
	public String getStorageName() {
		return storageName;
	}
	public void setStorageName(String storageName) {
		this.storageName = storageName;
	}
	public String getStorageAddress() {
		return storageAddress;
	}
	public void setStorageAddress(String storageAddress) {
		this.storageAddress = storageAddress;
	}
	
	public List<Storage> getChildren() {
		return children;
	}
	public void setChildren(List<Storage> children) {
		this.children = children;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
    
 
    
}
