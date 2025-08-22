package com.NonITAsset.Repo;

import com.NonITAsset.Model.Department;
import com.NonITAsset.Model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepo extends JpaRepository<Project,Integer> {
}
