package com.parking.server.service;

import com.parking.server.dto.ParkingDTO;
import com.parking.server.dto.ParkingWithSpotsDTO;

import com.parking.server.mapper.ParkingMapper;
import com.parking.server.repository.ParkingRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ParkingService {

    private final ParkingRepository repository;
    private final ParkingMapper parkingMapper;

    public List<ParkingDTO> getAllParkings() {
        var parkings = repository.findAll();
        return parkingMapper.toParkingDTOs(parkings);
    }

    public ParkingWithSpotsDTO getSpecificParking(Long id) {
        var parking = repository.findWithSpotsById(id)
                .orElseThrow(() -> new EntityNotFoundException("Parking with id:" + id + " not found"));

        return parkingMapper.toParkingWithSpotsDTO(parking);
    }
}
