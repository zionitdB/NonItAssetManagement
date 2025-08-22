package com.NonITAsset.Repo;

import com.NonITAsset.DTO.NameCountProjection;
import com.NonITAsset.Model.Asset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface AssetRepo extends JpaRepository<Asset,Integer>,GenericPaginationRepo {

    @Query("select MAX(maxNo) from  Asset ")
    String getMaxNo();
    @Query("from  Asset where assetCode=?1")
    Optional<Asset> findByAssetCode(String assetCode);
    @Query("select count(*) from  Asset where allocationStatus=?1")
    int countByStatus(String allocated);
    @Query("select count(*) from  Asset where conditionStatus=?1")
    int countByConditionStatus(String s);

    @Query("SELECT a.category.categoryName AS name, COUNT(a) AS count FROM Asset a GROUP BY a.category.categoryName")
    List<NameCountProjection> getCategoryWiseCount();

    @Query("SELECT a.allocationStatus AS name, COUNT(a) AS count FROM Asset a GROUP BY a.allocationStatus")
    List<NameCountProjection> getStatusWiseCount();

    @Query("SELECT a.conditionStatus AS name, COUNT(a) AS count FROM Asset a GROUP BY a.conditionStatus")
    List<NameCountProjection> getConditionWiseCount();

    @Query("SELECT a.location.locationName AS name, COUNT(a) AS count FROM Asset a GROUP BY a.location.locationName")
    List<NameCountProjection> getLocationWiseCount();

    @Query("SELECT a.site.siteName AS name, COUNT(a) AS count FROM Asset a GROUP BY a.site.siteName")
    List<NameCountProjection> getSiteWiseCount();

    @Query("SELECT a.assetName AS name, COUNT(a) AS count FROM Asset a GROUP BY a.assetName")
    List<NameCountProjection> getAssetNameWiseCount();
}
