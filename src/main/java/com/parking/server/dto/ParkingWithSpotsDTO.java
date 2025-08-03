package com.parking.server.dto;

import java.util.List;

public record ParkingWithSpotsDTO(Long id, String name, List<ParkingSpotResponseDTO> spots) {}
