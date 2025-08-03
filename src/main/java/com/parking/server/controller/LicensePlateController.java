package com.parking.server.controller;

import com.parking.server.service.LicensePlateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/parking/{id}/license-plate")
@RequiredArgsConstructor
public class LicensePlateController {

    private final LicensePlateService service;

    @GetMapping("{number}")
    public ResponseEntity<Void> findById(@PathVariable Long id,
                                         @PathVariable String number) {
        service.getLicensePlateByNumberAndParkingId(number, id);
        return ResponseEntity.noContent().build();
    }

}
