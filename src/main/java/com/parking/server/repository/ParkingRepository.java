package com.parking.server.repository;

import com.parking.server.entity.Parking;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ParkingRepository extends JpaRepository<Parking, Long> {

    @EntityGraph(attributePaths = "spots")
    Optional<Parking> findWithSpotsById(long id);

}
