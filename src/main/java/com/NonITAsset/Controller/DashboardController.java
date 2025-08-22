/**
 * Author: Dattatray Bodhale
 * Date: 22-08-2025
 */


package com.NonITAsset.Controller;

import com.NonITAsset.DTO.DashboardData;
import com.NonITAsset.DTO.NameCountData;
import com.NonITAsset.DTO.ResponceObject;
import com.NonITAsset.Model.Asset;
import com.NonITAsset.Repo.AssetRepo;
import com.NonITAsset.Service.DashboardService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
@CrossOrigin(origins = "*")
@RequestMapping("/dashboard")
public class DashboardController {


    public final AssetRepo assetRepo;
    public final DashboardService dashboardService;
    public DashboardController(AssetRepo assetRepo, DashboardService dashboardService) {
        this.assetRepo = assetRepo;
        this.dashboardService = dashboardService;
    }
    @GetMapping("/getNonItDashboardData")
    public ResponseEntity<Map<String, Object>> getAssetSummary() {
        return ResponseEntity.ok(dashboardService.getAssetSummary());
    }

}
