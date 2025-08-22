/**
 * Author: Dattatray Bodhale
 * Date: 21-08-2025
 */


package com.NonITAsset.Model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name="asset_allocation_history")
public class AssetAllocationHistory {
    @Id
    @GeneratedValue
    @Column(name="id")
    private int id;

    @ManyToOne
    @JoinColumn(name="asset_id")
    private Asset asset;

    @Column(name="allocationTo")
    private String allocationTo;

    @ManyToOne
    @JoinColumn(name="employee_id")
    private Employee employee;

    @ManyToOne
    @JoinColumn(name="room_id")
    private Room room;

    @ManyToOne
    @JoinColumn(name="project_id")
    private Project project;

    @ManyToOne
    @JoinColumn(name="department_id")
    private Department department;

    @ManyToOne
    @JoinColumn(name="desk_id")
    private Desk desk;

    @Column(name="allocation_by")
    private String allocationBy;


    @Column(name="allocation_date")
    private Date allocationDate;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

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

    public Date getAllocationDate() {
        return allocationDate;
    }

    public void setAllocationDate(Date allocationDate) {
        this.allocationDate = allocationDate;
    }
}
