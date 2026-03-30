package com.blood.blooddonationsystem.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "blood_requests")
public class BloodRequest {

    @Id
    private String id;

    private String patientName;
    private String bloodGroup;
    private String hospital;
    private String city;
    private String status;
}