package com.skillorbit;

import com.skillorbit.entity.User;
import com.skillorbit.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class AdminSetup {

    @Bean
    CommandLineRunner init(UserRepository userRepository) {
        return args -> {
            if (userRepository.findByEmail("admingayatri@skillorbit.com").isEmpty()) {
                User admin = new User();
                admin.setName("ADMIN");
                admin.setEmail("admingayatri@skillorbit.com");
                admin.setPassword(new BCryptPasswordEncoder().encode("admin123"));
                admin.setRole("ADMIN");
                userRepository.save(admin);
                System.out.println("Admin user created");
            } else {
                System.out.println("Admin already exists");
            }
        };
    }
}
