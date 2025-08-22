/**
 * Author: Dattatray Bodhale
 * Date: 22-08-2025
 */


package com.NonITAsset.DTO;

import java.util.ArrayList;
import java.util.List;

public class DashboardData {
    private int totoal;
    private int allocated;
    private int instock;
    private int scrap;
    private int expired;
    private int disposed;
    private  List<NameCountData> categories;
    private List<NameCountData> statusData;
    private List<NameCountData> conditionstatusData;

    private List<NameCountData> locationData;
    private List<NameCountData> sitenData;
    private  List<NameCountData> nameDatas;

    public int getTotoal() {
        return totoal;
    }

    public void setTotoal(int totoal) {
        this.totoal = totoal;
    }

    public int getAllocated() {
        return allocated;
    }

    public void setAllocated(int allocated) {
        this.allocated = allocated;
    }

    public int getInstock() {
        return instock;
    }

    public void setInstock(int instock) {
        this.instock = instock;
    }

    public int getScrap() {
        return scrap;
    }

    public void setScrap(int scrap) {
        this.scrap = scrap;
    }

    public int getExpired() {
        return expired;
    }

    public void setExpired(int expired) {
        this.expired = expired;
    }

    public int getDisposed() {
        return disposed;
    }

    public void setDisposed(int disposed) {
        this.disposed = disposed;
    }

    public List<NameCountData> getCategories() {
        return categories;
    }

    public void setCategories(List<NameCountData> categories) {
        this.categories = categories;
    }

    public List<NameCountData> getStatusData() {
        return statusData;
    }

    public void setStatusData(List<NameCountData> statusData) {
        this.statusData = statusData;
    }

    public List<NameCountData> getConditionstatusData() {
        return conditionstatusData;
    }

    public void setConditionstatusData(List<NameCountData> conditionstatusData) {
        this.conditionstatusData = conditionstatusData;
    }

    public List<NameCountData> getLocationData() {
        return locationData;
    }

    public void setLocationData(List<NameCountData> locationData) {
        this.locationData = locationData;
    }

    public List<NameCountData> getSitenData() {
        return sitenData;
    }

    public void setSitenData(List<NameCountData> sitenData) {
        this.sitenData = sitenData;
    }

    public List<NameCountData> getNameDatas() {
        return nameDatas;
    }

    public void setNameDatas(List<NameCountData> nameDatas) {
        this.nameDatas = nameDatas;
    }

    @Override
    public String toString() {
        return "DashboardData{" +
                "locationData=" + locationData +
                '}';
    }
}
