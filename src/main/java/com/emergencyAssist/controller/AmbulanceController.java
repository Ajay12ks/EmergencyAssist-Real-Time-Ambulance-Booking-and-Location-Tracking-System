package com.emergencyAssist.controller;

import com.emergencyAssist.entity.AmbulanceEntity;
import com.emergencyAssist.service.AmbulanceService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ambulance")
@RequiredArgsConstructor

public class AmbulanceController {

    private final AmbulanceService ambulanceService;

    @PostMapping("/registerAmbulance")
    public ResponseEntity<?> ambulanceRegister(@RequestBody AmbulanceEntity ambulance) {
        return ambulanceService.register(ambulance);
    }

    @PostMapping("/changeStatus/{id}")
    public ResponseEntity<?> changeStatus(@PathVariable Long id) {
        return ambulanceService.changeStatus(id);
    }
}
