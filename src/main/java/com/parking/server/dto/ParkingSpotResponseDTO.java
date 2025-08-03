package com.parking.server.dto;

public record ParkingSpotResponseDTO(Long id, String sector, Long number, Boolean isOccupied) {
}
