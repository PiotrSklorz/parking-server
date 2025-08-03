package com.parking.server.service;

import com.parking.server.repository.LicensePlateRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LicensePlateService {

    private final LicensePlateRepository repository;

    public void getLicensePlateByNumberAndParkingId(String number, Long parkingId) {
        var licensePlate = repository.findByNumberAndParkingId(number, parkingId);

        if (licensePlate.isEmpty()) {
            var temp = repository.findByNumber(number)
                    .orElseThrow(() -> new EntityNotFoundException("License plate with number:" + number + " not found"));
            throw new IllegalArgumentException("License plate with number:" + number + " is not assigned to parking with id:" + parkingId);
        }
    }

}
