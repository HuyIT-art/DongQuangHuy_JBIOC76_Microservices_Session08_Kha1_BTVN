package com.example.appointmentservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
public class AppointmentController {

    private final RestTemplate restTemplate = new RestTemplate();


    @CircuitBreaker(
            name = "doctorServiceCB",
            fallbackMethod = "doctorFallback"
    )
    @GetMapping("/appointment")
    public String createAppointment() {

        String response = restTemplate.getForObject(
                "http://localhost:8082/doctor/check",
                String.class
        );

        return "Appointment created - " + response;
    }


    public String doctorFallback(Exception ex) {

        return "Doctor Service is unavailable";
    }
}