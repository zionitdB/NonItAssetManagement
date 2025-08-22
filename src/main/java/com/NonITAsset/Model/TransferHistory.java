/**
 * Author: Dattatray Bodhale
 * Date: 21-08-2025
 */


package com.NonITAsset.Model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name="transfer_history")
public class TransferHistory {


    @Id
    @GeneratedValue
    @Column(name="id")
    private int id;

    @ManyToOne
    @JoinColumn(name="asset_id")
    private Asset asset;


    @ManyToOne
    @JoinColumn(name="from_location_id")
    private Location fromlocation;

    @ManyToOne
    @JoinColumn(name="to_location_id")
    private Location tolocation;

    @Column(name="transfer_by")
    private String transferBy;


    @Column(name="transfer_date")
    private Date transferDate;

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

    public Location getFromlocation() {
        return fromlocation;
    }

    public void setFromlocation(Location fromlocation) {
        this.fromlocation = fromlocation;
    }

    public Location getTolocation() {
        return tolocation;
    }

    public void setTolocation(Location tolocation) {
        this.tolocation = tolocation;
    }

    public String getTransferBy() {
        return transferBy;
    }

    public void setTransferBy(String transferBy) {
        this.transferBy = transferBy;
    }

    public Date getTransferDate() {
        return transferDate;
    }

    public void setTransferDate(Date transferDate) {
        this.transferDate = transferDate;
    }
}
