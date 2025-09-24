package com.example.healthmap_hospitals_locator.service;
import com.example.healthmap_hospitals_locator.repository.HospitalRepository;
import com.example.healthmap_hospitals_locator.model.Hospital;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class HospitalService {

        private final HospitalRepository hospitalRepository;

        public HospitalService(HospitalRepository hospitalRepository) {
            this.hospitalRepository = hospitalRepository;
        }

        // Returns hospitals sorted by distance from user coordinates
        public List<Hospital> getNearestHospitals(double userLat, double userLon) {
            List<Hospital> hospitals = hospitalRepository.getAllHospitals();

            // Sort hospitals by distance to user
            return hospitals.stream()
                    .sorted(Comparator.comparingDouble(h -> calculateDistance(userLat, userLon, h.getLatitude(), h.getLongitude())))
                    .collect(Collectors.toList());
        }

        // Haversine formula to calculate distance between two points in kilometers
        private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
            final int R = 6371; // Radius of the earth in km
            double latDistance = Math.toRadians(lat2 - lat1);
            double lonDistance = Math.toRadians(lon2 - lon1);
            double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                    + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                    * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
            double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
            return R * c; // Distance in km
        }
    }



