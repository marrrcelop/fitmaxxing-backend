package com.marbxs.fitmaxxing.repository;

import com.marbxs.fitmaxxing.entity.BodyMeasurement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BodyMeasurementRepository extends JpaRepository<BodyMeasurement, Long> {

    List<BodyMeasurement> findByUserIdOrderByMeasurementDateDesc(Long userId);
}