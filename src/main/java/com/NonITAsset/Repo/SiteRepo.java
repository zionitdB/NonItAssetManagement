package com.NonITAsset.Repo;


import com.NonITAsset.Model.Site;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface SiteRepo extends JpaRepository<Site,Integer> {
    @Query("from Site where location.locationId=?1")
    List<Site> findAllByLocation(int locationId);
    @Query("from  Site where siteName=?1")
    Optional<Site> findBySiteName(String siteName);
}
