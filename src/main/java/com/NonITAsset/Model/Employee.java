package com.NonITAsset.Model;


import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "employee_mst")
public class Employee {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "employee_id")
  private int employeeId;
  
  @Column(name = "employee_name")
  private String employeeName;
  
  @Column(name = "employee_no")
  private String employeeNo;
  
  @Column(name = "email")
  private String email;
  
  @Column(name = "mobile_no")
  private String mobileNo;
  
  
  @Column(name = "project_name")
  private String projectName;

    @Column(name = "eform_data")
    private int eformData;




    @Column(name = "grade")
    private String grade;

    @Column(name = "business_unit")
    private String businessUnit;

    @Column(name = "site_name")
    private String siteName;

    @ManyToOne
    @JoinColumn(name="location_id")
    private Location location;


  @Column(name = "project_id")
  private String projectId;


    @Column(name = "manager")
  private String manager;

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getEmployeeNo() {
        return employeeNo;
    }

    public void setEmployeeNo(String employeeNo) {
        this.employeeNo = employeeNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public int getEformData() {
        return eformData;
    }

    public void setEformData(int eformData) {
        this.eformData = eformData;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getBusinessUnit() {
        return businessUnit;
    }

    public void setBusinessUnit(String businessUnit) {
        this.businessUnit = businessUnit;
    }

    public String getSiteName() {
        return siteName;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public String getManager() {
        return manager;
    }

    public void setManager(String manager) {
        this.manager = manager;
    }
}
