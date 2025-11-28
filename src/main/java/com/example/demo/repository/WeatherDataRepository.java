package com.example.demo.repository;

import com.example.demo.domain.Location;
import com.example.demo.domain.WeatherData;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;

@RepositoryRestResource(path = "weather")
public interface WeatherDataRepository extends JpaRepository<WeatherData, Long> {

    Page<WeatherData> findByTimestampGreaterThanEqualAndLocation(
            @Param("timestamp") LocalDateTime timestamp,
            @Param("location") Location location,
            Pageable pageable
    );
}
