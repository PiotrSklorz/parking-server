package com.parking.server.controller;

import com.parking.server.dto.ParkingDTO;
import com.parking.server.dto.ParkingWithSpotsDTO;
import com.parking.server.service.ParkingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/parking")
@RequiredArgsConstructor
public class ParkingController {

    private final ParkingService service;

    @GetMapping
    public ResponseEntity<List<ParkingDTO>> findAll() {
        return ResponseEntity.ok(service.getAllParkings());
    }

    @GetMapping("{id}")
    public ResponseEntity<ParkingWithSpotsDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getSpecificParking(id));
    }

}
