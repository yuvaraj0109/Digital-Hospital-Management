package com.Hospital.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.Hospital.models.adminModel;
import com.Hospital.repository.adminRepository;

@Configuration
public class AdminInitializer {

    @Bean
    CommandLineRunner createDefaultAdmin(adminRepository adminRepository) {
        return args -> {

            // Check if admin already exists
            adminModel existingAdmin = adminRepository.findByName("admin");

            if (existingAdmin == null) {
                adminModel admin = new adminModel();
                admin.setName("admin");
                admin.setPassword("admin");   // later encrypt
                admin.setRole("ADMIN");

                adminRepository.save(admin);

                System.out.println("✅ Default Admin Created");
            } else {
                System.out.println("ℹ️ Admin already exists");
            }
        };
    }
}
