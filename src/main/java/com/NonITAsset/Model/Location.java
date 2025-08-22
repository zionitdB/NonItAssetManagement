package com.NonITAsset.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "location_mst")
public class Location {
	  public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	@Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  @Column(name = "location_id")
	  private int locationId;
	  
	  @Column(name = "location_name")
	  private String locationName;
	  
	  @Column(name = "location_code")
	  private String locationCode;


	@Column(name = "min_order_qty")
	private int minOrderQty;

	public int getMinOrderQty() {
		return minOrderQty;
	}

	public void setMinOrderQty(int minOrderQty) {
		this.minOrderQty = minOrderQty;
	}

	@Column(name = "country_code")
	  private String countryCode;
	  
	public int getLocationId() {
		return locationId;
	}

	public void setLocationId(int locationId) {
		this.locationId = locationId;
	}

	public String getLocationName() {
		return locationName;
	}

	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}

	public String getLocationCode() {
		return locationCode;
	}

	public void setLocationCode(String locationCode) {
		this.locationCode = locationCode;
	}


	@Override
	public String toString() {
		return "Location{" +
				"locationId=" + locationId +
				", locationName='" + locationName + '\'' +
				", locationCode='" + locationCode + '\'' +
				", countryCode='" + countryCode + '\'' +
				'}';
	}
}
