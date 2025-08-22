package com.NonITAsset.Repo;

import com.NonITAsset.Model.AssetAllocation;
import com.NonITAsset.Model.AssetAllocationHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AssetAllocationHistoryRepo extends JpaRepository<AssetAllocationHistory,Integer> {
    @Query("from AssetAllocationHistory where asset.assetCode=?1")
    List<AssetAllocationHistory> getAllAllocationHistoryByAssetCode(String assetCode);
}
