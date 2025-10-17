package com.ecosort.backend.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "bins")
public class Bin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String code;

    private String location;
    @Column(columnDefinition = "TEXT")
    private String description;
    private String imageUrl;
    private Integer heightCm;
    private Double currentFill; // percentage
    private Instant lastSensorAt;
    private String status;

    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public Integer getHeightCm() { return heightCm; }
    public void setHeightCm(Integer heightCm) { this.heightCm = heightCm; }
    public Double getCurrentFill() { return currentFill; }
    public void setCurrentFill(Double currentFill) { this.currentFill = currentFill; }
    public Instant getLastSensorAt() { return lastSensorAt; }
    public void setLastSensorAt(Instant lastSensorAt) { this.lastSensorAt = lastSensorAt; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
