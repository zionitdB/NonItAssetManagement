/**
 * Author: Dattatray Bodhale
 * Date: 22-08-2025
 */


package com.NonITAsset.Service;

import com.NonITAsset.Repo.AssetRepo;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardServiceImpl implements  DashboardService{
    public final AssetRepo assetRepo;
    public DashboardServiceImpl(AssetRepo assetRepo) {
        this.assetRepo = assetRepo;
    }

    public Map<String, Object> getAssetSummary() {
        Map<String, Object> response = new HashMap<>();

        response.put("total", assetRepo.count());
        response.put("allocated", assetRepo.countByStatus("Allocated"));
        response.put("instock", assetRepo.countByStatus("InStock"));
        response.put("scrap", assetRepo.countByStatus("Scrap"));
        response.put("expired", assetRepo.countByStatus("Expired"));
        response.put("disposed", assetRepo.countByStatus("Disposed"));

        response.put("categories", assetRepo.getCategoryWiseCount());
        response.put("statusData", assetRepo.getStatusWiseCount());
        response.put("conditionstatusData", assetRepo.getConditionWiseCount());
        response.put("locationData", assetRepo.getLocationWiseCount());
        response.put("sitenData", assetRepo.getSiteWiseCount());
        response.put("nameDatas", assetRepo.getAssetNameWiseCount());

        return response;
    }
}
