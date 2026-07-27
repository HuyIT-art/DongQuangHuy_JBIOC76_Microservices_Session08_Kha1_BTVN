package com.example.doctorservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DoctorController {

    @GetMapping("/doctor/check")
    public String checkDoctor() {
        return "Doctor is available";
    }

}
