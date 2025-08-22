/**
 * @Dattatray Bodhale
 */
package com.NonITAsset.Model;


import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name="sub_category_mst")
public class SubCategory implements Serializable {
	
	@Id
	@GeneratedValue
	@Column(name="sub_category_id")
	private int subCategoryId;
	
	@Column(name="sub_category_name")
	private String subCategoryName;


	@ManyToOne
	@JoinColumn(name = "category_id")
	private Category category;
	public int getSubCategoryId() {
		return subCategoryId;
	}

	public void setSubCategoryId(int subCategoryId) {
		this.subCategoryId = subCategoryId;
	}

	public String getSubCategoryName() {
		return subCategoryName;
	}

	public void setSubCategoryName(String subCategoryName) {
		this.subCategoryName = subCategoryName;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}
}
