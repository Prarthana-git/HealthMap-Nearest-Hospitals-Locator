package com.example.healthmap_hospitals_locator.repository;

import com.example.healthmap_hospitals_locator.model.Hospital;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.dynamodb.model.ScanRequest;
import software.amazon.awssdk.services.dynamodb.model.ScanResponse;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Repository
public class HospitalRepository {

    private final DynamoDbClient dynamoDbClient;
    private final String TABLE_NAME = "Hospitals"; // DynamoDB table name

    public HospitalRepository(DynamoDbClient dynamoDbClient) {
        this.dynamoDbClient = dynamoDbClient;
    }

    public List<Hospital> getAllHospitals() {
        ScanRequest scanRequest = ScanRequest.builder()
                .tableName(TABLE_NAME)
                .build();

        ScanResponse scanResponse = dynamoDbClient.scan(scanRequest);

        List<Hospital> hospitals = new ArrayList<>();
        for (var item : scanResponse.items()) {
            Hospital hospital = new Hospital(); // no-args constructor

            hospital.setHospitalId(item.get("hospitalId").s());
            hospital.setName(item.get("name").s());
            hospital.setAddress(item.get("address").s());
            hospital.setLatitude(Double.parseDouble(item.get("latitude").n()));
            hospital.setLongitude(Double.parseDouble(item.get("longitude").n()));
            hospital.setSpecialties(item.get("specialties") != null ?
                    Set.copyOf(item.get("specialties").ss()) : Set.of());

            hospitals.add(hospital);
        }

        return hospitals;
    }
}
