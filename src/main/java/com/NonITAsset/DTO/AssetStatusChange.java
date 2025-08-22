/**
 * Author: Dattatray Bodhale
 * Date: 22-08-2025
 */


package com.NonITAsset.DTO;

import com.NonITAsset.Model.Asset;

public class AssetStatusChange {
    private Asset asset;
    private String newConditionStatus;

    public Asset getAsset() {
        return asset;
    }

    public void setAsset(Asset asset) {
        this.asset = asset;
    }

    public String getNewConditionStatus() {
        return newConditionStatus;
    }

    public void setNewConditionStatus(String newConditionStatus) {
        this.newConditionStatus = newConditionStatus;
    }
}
