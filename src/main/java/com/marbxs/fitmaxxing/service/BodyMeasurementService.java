package com.marbxs.fitmaxxing.service;


import com.marbxs.fitmaxxing.dto.BodyMeasurementRequest;
import com.marbxs.fitmaxxing.dto.BodyMeasurementResponse;
import com.marbxs.fitmaxxing.entity.BodyMeasurement;
import com.marbxs.fitmaxxing.entity.User;
import com.marbxs.fitmaxxing.repository.BodyMeasurementRepository;
import com.marbxs.fitmaxxing.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BodyMeasurementService {

    private final BodyMeasurementRepository bodyMeasurementRepository;
    private final UserRepository userRepository;

    public BodyMeasurementResponse create(Long userId, BodyMeasurementRequest request) {
        User user = findUserById(userId);

        BodyMeasurement measurement = BodyMeasurement.builder()
                .user(user)
                .measurementDate(request.measurementDate())
                .weightKg(request.weightKg())
                .waistCm(request.waistCm())
                .chestCm(request.chestCm())
                .hipCm(request.hipCm())
                .neckCm(request.neckCm())
                .leftArmCm(request.leftArmCm())
                .rightArmCm(request.rightArmCm())
                .leftThighCm(request.leftThighCm())
                .rightThighCm(request.rightThighCm())
                .bodyFatPercentage(request.bodyFatPercentage())
                .notes(request.notes())
                .build();

        BodyMeasurement savedMeasurement = bodyMeasurementRepository.save(measurement);

        return toResponse(savedMeasurement);
    }

    @Transactional(readOnly = true)
    public List<BodyMeasurementResponse> findAllByUser(Long userId) {
        findUserById(userId);

        return bodyMeasurementRepository.findByUserIdOrderByMeasurementDateDesc(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public BodyMeasurementResponse findById(Long userId, Long measurementId) {
        BodyMeasurement measurement = findMeasurementByUser(userId, measurementId);
        return toResponse(measurement);
    }

    public BodyMeasurementResponse update(
            Long userId,
            Long measurementId,
            BodyMeasurementRequest request
    ) {
        BodyMeasurement measurement = findMeasurementByUser(userId, measurementId);

        measurement.setMeasurementDate(request.measurementDate());
        measurement.setWeightKg(request.weightKg());
        measurement.setWaistCm(request.waistCm());
        measurement.setChestCm(request.chestCm());
        measurement.setHipCm(request.hipCm());
        measurement.setNeckCm(request.neckCm());
        measurement.setLeftArmCm(request.leftArmCm());
        measurement.setRightArmCm(request.rightArmCm());
        measurement.setLeftThighCm(request.leftThighCm());
        measurement.setRightThighCm(request.rightThighCm());
        measurement.setBodyFatPercentage(request.bodyFatPercentage());
        measurement.setNotes(request.notes());

        return toResponse(measurement);
    }

    public void delete(Long userId, Long measurementId) {
        BodyMeasurement measurement = findMeasurementByUser(userId, measurementId);
        bodyMeasurementRepository.delete(measurement);
    }

    private User findUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado"));
    }

    private BodyMeasurement findMeasurementByUser(Long userId, Long measurementId) {
        return bodyMeasurementRepository.findById(measurementId)
                .filter(measurement -> measurement.getUser().getId().equals(userId))
                .orElseThrow(() -> new EntityNotFoundException("Medición no encontrada"));
    }

    private BodyMeasurementResponse toResponse(BodyMeasurement measurement) {
        return new BodyMeasurementResponse(
                measurement.getId(),
                measurement.getUser().getId(),
                measurement.getMeasurementDate(),
                measurement.getWeightKg(),
                measurement.getWaistCm(),
                measurement.getChestCm(),
                measurement.getHipCm(),
                measurement.getNeckCm(),
                measurement.getLeftArmCm(),
                measurement.getRightArmCm(),
                measurement.getLeftThighCm(),
                measurement.getRightThighCm(),
                measurement.getBodyFatPercentage(),
                measurement.getNotes(),
                measurement.getCreatedAt(),
                measurement.getUpdatedAt()
        );
    }
}
