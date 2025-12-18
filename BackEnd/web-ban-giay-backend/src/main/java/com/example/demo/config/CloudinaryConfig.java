package com.example.demo.config;

import com.cloudinary.Cloudinary;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class CloudinaryConfig {

    @Bean
    public Cloudinary cloudinary() {
        Map<String, String> config = new HashMap<>();
        config.put("cloud_name", "db8bzpkle");
        config.put("api_key", "774674856922989");
        config.put("api_secret", "eBR2PmDP3LQxCcSHMPeKz2QM4uQ");
        
        return new Cloudinary(config);
    }
}