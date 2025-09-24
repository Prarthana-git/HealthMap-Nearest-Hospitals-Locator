package com.example.healthmap_hospitals_locator.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Hospital {
    private String hospitalId;
    private String name;
    private String address;
    private double latitude;
    private double longitude;
    private Set<String> specialties;

    // Explicit getters (optional if Lombok works, but ensures compilation)
    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public String getHospitalId() {
        return hospitalId;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public Set<String> getSpecialties() {
        return specialties;
    }

    // Explicit setters (optional)
    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public void setHospitalId(String hospitalId) {
        this.hospitalId = hospitalId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setSpecialties(Set<String> specialties) {
        this.specialties = specialties;
    }
}
