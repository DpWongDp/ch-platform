/**============================================================
 * 版权： 电脑部 版权所有 (c) 2017 - 2018
 * 文件： com.sunente.framework.bean.sp
 * 所含类: SpareParts.java
 * 说明 备件实体：
 * 修改记录：
 * 日期				作者					版本		内容
 * =============================================================
 * 2018-06-01	    XingZhong.Li	    1.0		建立此文件,实现基本功能
 * =============================================================*/
package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import com.sunente.framework.bean.BaseEntity;

public class SpareParts{
	/**
	 * 
	 */
	private static final long serialVersionUID = -872489790256026195L;
	/**
	* 备件编号
	* */
	private String sparePartsCode;	
	/**
	* 备件名称
	* */
	private String sparePartsName;
	/**
	* 备件规格
	* */
	private String sparePartsSpec;
	/**
	* 备件型号
	* */
	private String sparePartsModel;
	/**
	* 备件品牌
	* */
	private String sparePartsBrand;
	/**
	* 备件单位
	* */
	private String sparePartsUnit; 
	/**
	* 仓库编号
	* */
    private String storageId;
    /**
	* 生产日期
	* */
	private String productionDate;
	/**
	* 备件数量
	* */
    private int   number;
    /**
	* 规格和型号
	* */
    private String sparePartsSpecOrModel;
    
    private SparePartsType sparePartsType;

    private Double unitPrice;

    private Double sumPrice;

	public String getProductionDate() {
		return productionDate;
	}
	public void setProductionDate(String productionDate) {
		this.productionDate = productionDate;
	}
	public String getSparePartsName() {
		return sparePartsName;
	}
	public void setSparePartsName(String sparePartsName) {
		this.sparePartsName = sparePartsName;
	}
	public String getStorageId() {
		return storageId;
	}
	
	public String getSparePartsBrand() {
		return sparePartsBrand;
	}
	public void setSparePartsBrand(String sparePartsBrand) {
		this.sparePartsBrand = sparePartsBrand;
	}
	public void setStorageId(String storageId) {
		this.storageId = storageId;
	}
	public int getNumber() {
		return number;
	}
	public void setNumber(int number) {
		this.number = number;
	}
	public String getSparePartsCode() {
		return sparePartsCode;
	}
	public void setSparePartsCode(String sparePartsCode) {
		this.sparePartsCode = sparePartsCode;
	}

	public String getSparePartsSpec() {
		return sparePartsSpec;
	}
	public void setSparePartsSpec(String sparePartsSpec) {
		this.sparePartsSpec = sparePartsSpec;
	}
	public String getSparePartsModel() {
		return sparePartsModel;
	}
	public void setSparePartsModel(String sparePartsModel) {
		this.sparePartsModel = sparePartsModel;
	}
	public String getSparePartsUnit() {
		return sparePartsUnit;
	}
	public void setSparePartsUnit(String sparePartsUnit) {
		this.sparePartsUnit = sparePartsUnit;
	}
	public String getSparePartsSpecOrModel() {
		return sparePartsSpecOrModel;
	}
	public void setSparePartsSpecOrModel(String sparePartsSpecOrModel) {
		this.sparePartsSpecOrModel = sparePartsSpecOrModel;
	}
	public SparePartsType getSparePartsType() {
		return sparePartsType;
	}
	public void setSparePartsType(SparePartsType sparePartsType) {
		this.sparePartsType = sparePartsType;
	}

	public Double getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(Double unitPrice) {
		this.unitPrice = unitPrice;
	}

	public Double getSumPrice() {
		return sumPrice;
	}

	public void setSumPrice(Double sumPrice) {
		this.sumPrice = sumPrice;
	}
}
