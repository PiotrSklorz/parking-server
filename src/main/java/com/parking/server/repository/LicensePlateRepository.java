package com.parking.server.repository;

import com.parking.server.entity.LicensePlate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LicensePlateRepository extends JpaRepository<LicensePlate, Long> {

    Optional<LicensePlate> findByNumberAndParkingId(String number, Long parkingId);
    Optional<LicensePlate> findByNumber(String number);

}
