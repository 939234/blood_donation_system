package com.blood.blooddonationsystem.controller;

import com.blood.blooddonationsystem.model.BloodRequest;
import com.blood.blooddonationsystem.service.BloodRequestService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin(origins = "http://localhost:3000")

public class BloodRequestController {

    private final BloodRequestService requestService;

    public BloodRequestController(BloodRequestService requestService) {
        this.requestService = requestService;
    }

    @PostMapping
    public BloodRequest createRequest(@RequestBody BloodRequest request) {
        return requestService.createRequest(request);
    }

    @GetMapping
    public List<BloodRequest> getRequests() {
        return requestService.getAllRequests();
    }

}