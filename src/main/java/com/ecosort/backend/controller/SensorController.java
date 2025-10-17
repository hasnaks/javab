package com.ecosort.backend.controller;

import com.ecosort.backend.model.Bin;
import com.ecosort.backend.model.SensorEvent;
import com.ecosort.backend.repository.BinRepository;
import com.ecosort.backend.repository.SensorEventRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api/sensors")
public class SensorController {

    private final BinRepository binRepository;
    private final SensorEventRepository sensorEventRepository;

    public SensorController(BinRepository binRepository, SensorEventRepository sensorEventRepository) {
        this.binRepository = binRepository;
        this.sensorEventRepository = sensorEventRepository;
    }

    @PostMapping("/events")
    public ResponseEntity<?> ingest(@RequestBody Map<String, Object> body) {
        String binCode = (String) body.get("binCode");
        Double ultrasonic = body.get("ultrasonicCm") == null ? null : Double.valueOf(body.get("ultrasonicCm").toString());
        Double weight = body.get("weightKg") == null ? null : Double.valueOf(body.get("weightKg").toString());
        Boolean cameraDetected = body.get("cameraDetected") == null ? null : Boolean.valueOf(body.get("cameraDetected").toString());

        var binOpt = binRepository.findByCode(binCode);
        if (binOpt.isEmpty()) return ResponseEntity.badRequest().body(Map.of("error","unknown_bin"));
        var bin = binOpt.get();

        SensorEvent ev = new SensorEvent();
        ev.setBinId(bin.getId());
        ev.setUltrasonicCm(ultrasonic);
        ev.setWeightKg(weight);
        ev.setCameraDetected(cameraDetected);
        ev.setCreatedAt(Instant.now());
        sensorEventRepository.save(ev);

        // simple fill% calculation using ultrasonic and bin.heightCm
        Double fillPct = null;
        if (ultrasonic != null && bin.getHeightCm() != null && bin.getHeightCm() > 0) {
            double filled = bin.getHeightCm() - ultrasonic;
            if (filled < 0) filled = 0;
            if (filled > bin.getHeightCm()) filled = bin.getHeightCm();
            fillPct = (filled / bin.getHeightCm()) * 100.0;
        } else if (weight != null) {
            // fallback: naive mapping weight -> % (needs calibration)
            fillPct = Math.min(100.0, weight * 10.0);
        }

        if (fillPct != null) {
            bin.setCurrentFill(fillPct);
            bin.setLastSensorAt(Instant.now());
            if (fillPct >= 90) bin.setStatus("FULL");
            else if (fillPct >= 60) bin.setStatus("NEEDS_COLLECTION");
            else bin.setStatus("OK");
            binRepository.save(bin);
        }

        return ResponseEntity.ok(Map.of("success", true, "binId", bin.getId(), "fillPercentage", fillPct));
    }
}
