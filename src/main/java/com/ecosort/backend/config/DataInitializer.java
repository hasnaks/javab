package com.ecosort.backend.config;

import com.ecosort.backend.model.Bin;
import com.ecosort.backend.model.User;
import com.ecosort.backend.repository.BinRepository;
import com.ecosort.backend.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner seed(UserRepository userRepository, BinRepository binRepository, BCryptPasswordEncoder encoder) {
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                User u = new User();
                u.setUsername("admin");
                u.setPasswordHash(encoder.encode("adminpass"));
                u.setDisplayName("Administrator");
                u.setRole("ROLE_ADMIN");
                userRepository.save(u);
            }

            if (binRepository.findAll().isEmpty()) {
                Bin b = new Bin();
                b.setCode("BIN-001");
                b.setLocation("Central Park");
                b.setDescription("Public park recycling bin");
                b.setHeightCm(100);
                b.setImageUrl("https://via.placeholder.com/400x300.png?text=Bin+001");
                b.setCurrentFill(22.5);
                b.setStatus("OK");
                binRepository.save(b);
            }
        };
    }
}
