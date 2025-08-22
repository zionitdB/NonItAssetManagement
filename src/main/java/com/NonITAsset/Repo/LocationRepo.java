package com.NonITAsset.Repo;

import com.NonITAsset.Model.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface LocationRepo extends JpaRepository<Location,Integer> {
    @Query("from  Location where locationName=?1")
    Optional<Location> findByLocationName(String locationName);
}
