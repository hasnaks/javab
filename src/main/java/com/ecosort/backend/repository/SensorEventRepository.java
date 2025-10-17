package com.ecosort.backend.repository;

import com.ecosort.backend.model.SensorEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SensorEventRepository extends JpaRepository<SensorEvent, Long> {
}
