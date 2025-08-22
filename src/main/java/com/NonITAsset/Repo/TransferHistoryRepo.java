package com.NonITAsset.Repo;

import com.NonITAsset.Model.TransferHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferHistoryRepo extends JpaRepository<TransferHistory,Integer> {
}
