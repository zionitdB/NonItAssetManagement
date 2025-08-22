/**
 * Author: Dattatray Bodhale
 * Date: 21-08-2025
 */


package com.NonITAsset.DTO;

import java.util.List;

public class ResponceObject {
    private int code;

    private String message;
    private String resmessage;
    private Object data;
    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public String getResmessage() {
        return resmessage;
    }

    public void setResmessage(String resmessage) {
        this.resmessage = resmessage;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage(String assetCodeAlreadyExit) {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    private List<Object[]> results;

    public List<Object[]> getResults() {
        return results;
    }

    public void setResults(List<Object[]> results) {
        this.results = results;
    }
}
