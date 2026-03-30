package com.blood.blooddonationsystem.controller;

import com.blood.blooddonationsystem.model.Donor;
import com.blood.blooddonationsystem.service.DonorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donors")
@CrossOrigin(origins = "http://localhost:3000")

public class DonorController {

    private final DonorService donorService;

    public DonorController(DonorService donorService) {
        this.donorService = donorService;
    }

    @PostMapping
    public Donor addDonor(@RequestBody Donor donor) {
        return donorService.addDonor(donor);
    }

    @GetMapping
    public List<Donor> getAllDonors() {
        return donorService.getAllDonors();
    }

    @GetMapping("/search/{bloodGroup}")
    public List<Donor> search(@PathVariable String bloodGroup) {
        return donorService.searchByBloodGroup(bloodGroup);
    }

}