package com.parking.server.mapper;

import com.parking.server.dto.ParkingSpotResponseDTO;
import com.parking.server.entity.ParkingSpot;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ParkingSpotMapper {

    ParkingSpotResponseDTO toParkingSpotDTO(ParkingSpot parkingSpot);
    ParkingSpot toParkingSpot(ParkingSpotResponseDTO dto);

}
