package com.NonITAsset.Repo;


import com.NonITAsset.Model.SubCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface SubCategoryRepo extends JpaRepository<SubCategory,Integer> {
    @Query("from SubCategory where category.categoryId=?1")
    List<SubCategory> findAllCategory(int categoryId);
    @Query("from SubCategory where subCategoryName=?1")
    Optional<SubCategory> findBySubCategoryName(String subCategoryName);
}
