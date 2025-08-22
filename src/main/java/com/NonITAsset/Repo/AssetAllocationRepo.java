package com.NonITAsset.Repo;

import com.NonITAsset.Model.AssetAllocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AssetAllocationRepo extends JpaRepository<AssetAllocation,Integer> ,GenericPaginationRepo{
    @Query("from AssetAllocation where asset.assetCode=?1")
    List<AssetAllocation> getAllAllocationHistoryByAssetCode(String assetCode);
}
