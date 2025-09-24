package com.example.healthmap_hospitals_locator.controller;

import com.example.healthmap_hospitals_locator.model.Hospital;
import com.example.healthmap_hospitals_locator.service.HospitalService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class HospitalController {

    private final HospitalService hospitalService;

    public HospitalController(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    // Example: GET /hospitals?lat=18.95&lon=72.82
    @GetMapping("/hospitals")
    public List<Hospital> getNearestHospitals(
            @RequestParam double lat,
            @RequestParam double lon
    ) {
        return hospitalService.getNearestHospitals(lat, lon);
    }
}

