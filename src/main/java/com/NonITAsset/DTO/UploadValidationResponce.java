/**
 * Author: Dattatray Bodhale
 * Date: 22-08-2025
 */


package com.NonITAsset.DTO;

import com.NonITAsset.Model.Asset;

import java.util.List;

public class UploadValidationResponce {
    private int code;
    private  String message;
    private Asset asset;
    private List<String> validMessages;
    private  UploadAssetValidationDTO data;
    private int row;

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Asset getAsset() {
        return asset;
    }

    public void setAsset(Asset asset) {
        this.asset = asset;
    }

    public List<String> getValidMessages() {
        return validMessages;
    }

    public void setValidMessages(List<String> validMessages) {
        this.validMessages = validMessages;
    }

    public UploadAssetValidationDTO getData() {
        return data;
    }

    public void setData(UploadAssetValidationDTO data) {
        this.data = data;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }
}
