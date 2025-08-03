package com.parking.server.mapper;

import com.parking.server.dto.ParkingDTO;
import com.parking.server.dto.ParkingWithSpotsDTO;
import com.parking.server.entity.Parking;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ParkingMapper {

    ParkingDTO toParkingDTO(Parking parking);
    List<ParkingDTO> toParkingDTOs(List<Parking> spots);

    @Mapping(source = "spots", target = "spots")
    ParkingWithSpotsDTO toParkingWithSpotsDTO(Parking parking);

}
