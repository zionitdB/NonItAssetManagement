/**
 * Author: Dattatray Bodhale
 * Date: 21-08-2025
 */


package com.NonITAsset.DTO;

import com.NonITAsset.Model.Category;
import com.NonITAsset.Model.Location;
import com.NonITAsset.Model.Site;
import com.NonITAsset.Model.SubCategory;
import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

public class AssetDTO {




    private String assetName;

    private int noOfAsset;

    private Category category;


    private Location location;

    private Site site;

    private SubCategory subCategory;

    private String description;


    private Date purchaseDate;

    private Date warrantyDate;
    private String addedBy;
    private Date addedDate;

    List<String> assetCodes;
    public String getAddedBy() {
        return addedBy;
    }

    public void setAddedBy(String addedBy) {
        this.addedBy = addedBy;
    }

    public Date getAddedDate() {
        return addedDate;
    }

    public void setAddedDate(Date addedDate) {
        this.addedDate = addedDate;
    }


    public List<String> getAssetCodes() {
        return assetCodes;
    }

    public void setAssetCodes(List<String> assetCodes) {
        this.assetCodes = assetCodes;
    }

    public String getAssetName() {
        return assetName;
    }

    public void setAssetName(String assetName) {
        this.assetName = assetName;
    }

    public int getNoOfAsset() {
        return noOfAsset;
    }

    public void setNoOfAsset(int noOfAsset) {
        this.noOfAsset = noOfAsset;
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
