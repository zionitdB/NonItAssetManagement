/**
 * Author: Dattatray Bodhale
 * Date: 21-08-2025
 */


package com.NonITAsset.Model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name="asset_mst")
public class Asset {

    @Id
    @GeneratedValue
    @Column(name="asset_id")
    private int assetId;

    @Column(name="asset_name")
    private String assetName;


    @Column(name="asset_code")
    private String assetCode;
    @ManyToOne
    @JoinColumn(name="category_id")
    private Category category;

    @ManyToOne
    @JoinColumn(name="location_id")
    private Location location;


    @ManyToOne
    @JoinColumn(name="site_id")
    private Site site;

    @ManyToOne
    @JoinColumn(name="sub_category_id")
    private SubCategory subCategory;


    @Column(name="description")
    private String description;


    @Column(name="allocation_status")
    private String allocationStatus;


    @Column(name="condition_status")
    private String conditionStatus;



    @Column(name="purchase_date")
    private Date purchaseDate;

    @Column(name="max_no")
    private String maxNo;

    @Column(name="warranty_date")
    private Date warrantyDate;

    public int getAssetId() {
        return assetId;
    }

    public void setAssetId(int assetId) {
        this.assetId = assetId;
    }

    public String getAssetName() {
        return assetName;
    }

    public void setAssetName(String assetName) {
        this.assetName = assetName;
    }

    public String getAssetCode() {
        return assetCode;
    }

    public String getMaxNo() {
        return maxNo;
    }

    public void setMaxNo(String maxNo) {
        this.maxNo = maxNo;
    }

    public void setAssetCode(String assetCode) {
        this.assetCode = assetCode;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public Site getSite() {
        return site;
    }

    public void setSite(Site site) {
        this.site = site;
    }

    public SubCategory getSubCategory() {
        return subCategory;
    }

    public void setSubCategory(SubCategory subCategory) {
        this.subCategory = subCategory;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAllocationStatus() {
        return allocationStatus;
    }

    public void setAllocationStatus(String allocationStatus) {
        this.allocationStatus = allocationStatus;
    }

    public String getConditionStatus() {
        return conditionStatus;
    }

    public void setConditionStatus(String conditionStatus) {
        this.conditionStatus = conditionStatus;
    }

    public Date getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(Date purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public Date getWarrantyDate() {
        return warrantyDate;
    }

    public void setWarrantyDate(Date warrantyDate) {
        this.warrantyDate = warrantyDate;
    }
}
