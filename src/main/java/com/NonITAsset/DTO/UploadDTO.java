/**
 * Author: Dattatray Bodhale
 * Date: 05-06-2025
 */


package com.NonITAsset.DTO;

import java.util.List;

public class UploadDTO {
    private int rowNo;
    private String message;

    private UploadAssetValidationDTO data;
    private List<String> logs;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<String> getLogs() {
        return logs;
    }

    public void setLogs(List<String> logs) {
        this.logs = logs;
    }

    public int getRowNo() {
        return rowNo;
    }

    public UploadAssetValidationDTO getData() {
        return data;
    }

    public void setData(UploadAssetValidationDTO data) {
        this.data = data;
    }

    public void setRowNo(int rowNo) {
        this.rowNo = rowNo;
    }
}
