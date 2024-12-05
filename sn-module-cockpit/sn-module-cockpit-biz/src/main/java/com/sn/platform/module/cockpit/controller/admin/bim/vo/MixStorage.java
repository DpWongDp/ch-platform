package com.sn.platform.module.cockpit.controller.admin.bim.vo;


public class MixStorage {

    private static final long serialVersionUID = 189705144281753332L;

    /**
     * 出入库编码
     * */
    private String storageCode;
    /**
     * 类型(出/入库)
     */
    private String storageType;
    /**
     * 备件
     * */
    private SpareParts spareParts;
    /**
     * 备件数量
     * */
    private int number;
    /**
     * 仓库
     */
    private Storage storage;

    /**
     * 出入库时间
     * */
    private String mixStorageDate;

    public String getStorageCode() {
        return storageCode;
    }

    public void setStorageCode(String storageCode) {
        this.storageCode = storageCode;
    }

    public String getStorageType() {
        return storageType;
    }

    public void setStorageType(String storageType) {
        this.storageType = storageType;
    }

    public SpareParts getSpareParts() {
        return spareParts;
    }

    public void setSpareParts(SpareParts spareParts) {
        this.spareParts = spareParts;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public Storage getStorage() {
        return storage;
    }

    public void setStorage(Storage storage) {
        this.storage = storage;
    }

    public String getMixStorageDate() {
        return mixStorageDate;
    }

    public void setMixStorageDate(String mixStorageDate) {
        this.mixStorageDate = mixStorageDate;
    }
}
