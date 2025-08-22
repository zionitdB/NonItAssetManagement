/**
 * Author: Dattatray Bodhale
 * Date: 22-08-2025
 */


package com.NonITAsset.DTO;

import jakarta.persistence.*;
import jakarta.persistence.Column;

import java.util.Date;

public class UploadDetail {





    private String moduleName;


    private String fileName;



    private Date fileUploadDate;


       private int noOfData;



    private String status;

    public String getModuleName() {
        return moduleName;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public Date getFileUploadDate() {
        return fileUploadDate;
    }

    public void setFileUploadDate(Date fileUploadDate) {
        this.fileUploadDate = fileUploadDate;
    }

    public int getNoOfData() {
        return noOfData;
    }

    public void setNoOfData(int noOfData) {
        this.noOfData = noOfData;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
