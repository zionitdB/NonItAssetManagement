package com.NonITAsset.DTO;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class GroupSearchDTO {
	 private List<Column> columns = new ArrayList<>();  // Initialize with an empty list
	    private int pageNo;
	    private int perPage;
		private Date fromDate;
		private Date toDate;
	private 	List<Integer>  years;

	private String role;
	private String location;

	public List<Integer> getYears() {
		return years;
	}

	public void setYears(List<Integer> years) {
		this.years = years;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public List<Column> getColumns() {
			return columns;
		}
		public void setColumns(List<Column> columns) {
			this.columns = columns;
		}
		public int getPageNo() {
			return pageNo;
		}
		public void setPageNo(int pageNo) {
			this.pageNo = pageNo;
		}
		public int getPerPage() {
			return perPage;
		}
		public void setPerPage(int perPage) {
			this.perPage = perPage;
		}


	public Date getFromDate() {
		return fromDate;
	}

	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}

	public Date getToDate() {
		return toDate;
	}

	public void setToDate(Date toDate) {
		this.toDate = toDate;
	}

	@Override
	public String toString() {
		return "GroupSearchDTO{" +
				"columns=" + columns +
				", pageNo=" + pageNo +
				", perPage=" + perPage +
				", fromDate=" + fromDate +
				", toDate=" + toDate +
				", role='" + role + '\'' +
				", location='" + location + '\'' +

				'}';
	}
}
