package com.ecosort.backend.controller;

import com.ecosort.backend.model.Bin;
import com.ecosort.backend.repository.BinRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bins")
public class BinController {
    private final BinRepository binRepository;

    public BinController(BinRepository binRepository) {
        this.binRepository = binRepository;
    }

    @GetMapping
    public ResponseEntity<List<Bin>> list() {
        return ResponseEntity.ok(binRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Bin> get(@PathVariable Long id) {
        return binRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
