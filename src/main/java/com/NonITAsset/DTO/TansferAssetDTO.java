/**
 * Author: Dattatray Bodhale
 * Date: 21-08-2025
 */


package com.NonITAsset.DTO;

import com.NonITAsset.Model.Asset;
import com.NonITAsset.Model.Desk;
import com.NonITAsset.Model.Location;

public class TansferAssetDTO {
    private Asset asset;
    private String transferBy;
    private Location newlocation;

    public Asset getAsset() {
        return asset;
    }

    public void setAsset(Asset asset) {
        this.asset = asset;
    }

    public String getTransferBy() {
        return transferBy;
    }

    public void setTransferBy(String transferBy) {
        this.transferBy = transferBy;
    }

    public Location getNewlocation() {
        return newlocation;
    }

    public void setNewlocation(Location newlocation) {
        this.newlocation = newlocation;
    }
}
