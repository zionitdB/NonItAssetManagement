package com.NonITAsset.Model;


import jakarta.persistence.*;

@Entity
@Table(name = "site_mst")
public class Site {
	
	 @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  @Column(name = "site_id")
	  private int siteId;
	  
	  @Column(name = "site_name")
	  private String siteName;
	  
	  @Column(name = "site_code")
	  private String siteCode;

	  
	  @ManyToOne
	  @JoinColumn(name = "lcaotion_id")
	  private Location location;


	public int getSiteId() {
		return siteId;
	}


	public void setSiteId(int siteId) {
		this.siteId = siteId;
	}


	public String getSiteName() {
		return siteName;
	}


	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}


	public String getSiteCode() {
		return siteCode;
	}


	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}


	public Location getLocation() {
		return location;
	}


	public void setLocation(Location location) {
		this.location = location;
	}

	@Override
	public String toString() {
		return "Site{" +
				"siteId=" + siteId +
				", siteName='" + siteName + '\'' +
				", siteCode='" + siteCode + '\'' +
				", location=" + location +
				'}';
	}
}
