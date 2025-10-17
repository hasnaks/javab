package com.ecosort.backend.repository;

import com.ecosort.backend.model.Bin;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface BinRepository extends JpaRepository<Bin, Long> {
    Optional<Bin> findByCode(String code);
}
