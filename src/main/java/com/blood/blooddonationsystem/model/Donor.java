package com.blood.blooddonationsystem.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "donors")
public class Donor {

    @Id
    private String id;

    private String name;
    private String bloodGroup;
    private String city;
    private String phone;
    private boolean available;
}