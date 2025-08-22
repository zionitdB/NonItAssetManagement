package com.NonITAsset.Repo;

import com.NonITAsset.Model.Category;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface CategoryRepo extends JpaRepository<Category,Integer> {
    @Query("from  Category where categoryName=?1")
    Optional<Category> findByName(String categoryName);
}
