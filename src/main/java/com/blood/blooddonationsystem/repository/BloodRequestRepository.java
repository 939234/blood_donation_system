package com.blood.blooddonationsystem.repository;

import com.blood.blooddonationsystem.model.BloodRequest;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BloodRequestRepository extends MongoRepository<BloodRequest,String> {
}