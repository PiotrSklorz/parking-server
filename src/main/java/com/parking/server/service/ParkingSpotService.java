package com.parking.server.service;

import com.parking.server.dto.ParkingSpotRequestDTO;
import com.parking.server.mapper.ParkingSpotMapper;
import com.parking.server.repository.ParkingSpotRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ParkingSpotService {

    private final ParkingSpotRepository repository;
    private final SimpMessagingTemplate messagingTemplate;
    private final ParkingSpotMapper parkingSpotMapper;

    @Transactional
    public void update(Long id, ParkingSpotRequestDTO dto) {
        var spot = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Parking Spot with id:" + id + " not found"));

        spot.setIsOccupied(dto.isOccupied());
        var response = parkingSpotMapper.toParkingSpotDTO(spot);
        messagingTemplate.convertAndSend("/topic/parking/" + spot.getParking().getId() + "/sector/" + spot.getSector(), response);
    }
}
