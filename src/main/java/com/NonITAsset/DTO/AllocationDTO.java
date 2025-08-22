/**
 * Author: Dattatray Bodhale
 * Date: 21-08-2025
 */


package com.NonITAsset.DTO;

import com.NonITAsset.Model.*;

import java.util.Date;

public class AllocationDTO {

    private Asset asset;
    private String allocationTo;
    private Employee employee;
    private Room room;
    private Project project;
    private Department department;
    private Desk desk;
    private String allocationBy;


    public Asset getAsset() {
        return asset;
    }

    public void setAsset(Asset asset) {
        this.asset = asset;
    }

    public String getAllocationTo() {
        return allocationTo;
    }

    public void setAllocationTo(String allocationTo) {
        this.allocationTo = allocationTo;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public Desk getDesk() {
        return desk;
    }

    public void setDesk(Desk desk) {
        this.desk = desk;
    }

    public String getAllocationBy() {
        return allocationBy;
    }

    public void setAllocationBy(String allocationBy) {
        this.allocationBy = allocationBy;
    }


}
