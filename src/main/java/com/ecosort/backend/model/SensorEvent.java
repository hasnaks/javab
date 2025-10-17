package com.ecosort.backend.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "sensor_events")
public class SensorEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long binId;
    private Double ultrasonicCm;
    private Double weightKg;
    private Boolean cameraDetected;
    private Double batteryVoltage;
    private Instant createdAt = Instant.now();

    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getBinId() { return binId; }
    public void setBinId(Long binId) { this.binId = binId; }
    public Double getUltrasonicCm() { return ultrasonicCm; }
    public void setUltrasonicCm(Double ultrasonicCm) { this.ultrasonicCm = ultrasonicCm; }
    public Double getWeightKg() { return weightKg; }
    public void setWeightKg(Double weightKg) { this.weightKg = weightKg; }
    public Boolean getCameraDetected() { return cameraDetected; }
    public void setCameraDetected(Boolean cameraDetected) { this.cameraDetected = cameraDetected; }
    public Double getBatteryVoltage() { return batteryVoltage; }
    public void setBatteryVoltage(Double batteryVoltage) { this.batteryVoltage = batteryVoltage; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
