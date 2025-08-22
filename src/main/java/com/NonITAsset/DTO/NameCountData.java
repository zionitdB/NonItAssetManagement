/**
 * Author: Dattatray Bodhale
 * Date: 22-08-2025
 */


package com.NonITAsset.DTO;

public class NameCountData {
    private String name;
    private int count;

    public NameCountData(String name, int count) {
        this.name=name;
        this.count=count;
    }

    public String getName(String name) {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    @Override
    public String toString() {
        return "NameCountData{" +
                "name='" + name + '\'' +
                ", count=" + count +
                '}';
    }
}
