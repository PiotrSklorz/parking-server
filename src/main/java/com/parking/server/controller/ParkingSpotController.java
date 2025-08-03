package com.parking.server.controller;

import com.parking.server.dto.ParkingSpotRequestDTO;
import com.parking.server.service.ParkingSpotService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/spot")
@RequiredArgsConstructor
public class ParkingSpotController {

    private final ParkingSpotService service;

    @PutMapping("{id}")
    public ResponseEntity<Void> updateParkingSpot(@PathVariable Long id,
                                                  @RequestBody ParkingSpotRequestDTO dto) {
        service.update(id, dto);
        return ResponseEntity.noContent().build();
    }

}
