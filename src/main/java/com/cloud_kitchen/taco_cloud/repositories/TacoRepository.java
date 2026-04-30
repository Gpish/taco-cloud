package com.cloud_kitchen.taco_cloud.repositories;

import com.cloud_kitchen.taco_cloud.models.Taco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TacoRepository extends JpaRepository<Taco, Long> {
}
