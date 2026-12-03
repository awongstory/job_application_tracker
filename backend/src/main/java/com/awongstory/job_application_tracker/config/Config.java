package com.awongstory.job_application_tracker.config;

import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import static org.springframework.util.Assert.hasText;

@Setter
@Configuration
@ConfigurationProperties(prefix = "jat")
public class Config {

    @Getter
    private String storageLocation;

    @PostConstruct
    public void postConstruct() throws IOException {
        hasText(storageLocation, "The 'storage-location' property is required.");
        Path path = Path.of(storageLocation).toAbsolutePath().normalize();
        Files.createDirectories(path);
    }
}
