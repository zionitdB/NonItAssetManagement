/**
 * @Dattatray Bodhale
 */
package com.NonITAsset.Model;


import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name="category_mst")
public class Category implements Serializable {
	
	@Id
	@GeneratedValue
	@Column(name="category_id")
	private int categoryId;
	
	@Column(name="category_name")
	private String categoryName;

	public int getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
}
