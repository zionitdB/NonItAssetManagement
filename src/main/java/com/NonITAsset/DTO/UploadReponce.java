/**
 * Author: Dattatray Bodhale
 * Date: 05-06-2025
 */


package com.NonITAsset.DTO;

import java.util.List;

public class UploadReponce {
    private int code;
    private String message;
    private String responceLog;
    private List<UploadDTO> uploadDataLogs;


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

    public String getResponceLog() {
        return responceLog;
    }

    public List<UploadDTO> getUploadDataLogs() {
        return uploadDataLogs;
    }

    public void setUploadDataLogs(List<UploadDTO> uploadDataLogs) {
        this.uploadDataLogs = uploadDataLogs;
    }



    public void setResponceLog(String responceLog) {
        this.responceLog = responceLog;
    }
}
