package com.emergencyAssist.controller;

import com.emergencyAssist.entity.EmergencyRequestDTO;
import com.emergencyAssist.entity.EmergencyRequestEntity;
import com.emergencyAssist.entity.RequesterEntity;
import com.emergencyAssist.service.EmergencyRequestService;
import com.emergencyAssist.service.RequesterService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/requester")
@RequiredArgsConstructor
public class RequesterController {

    private final RequesterService requesterService;
    private final EmergencyRequestService emergencyRequestService;

    @PostMapping("/registerUser")
    ResponseEntity<?> requesterRegister(@RequestBody RequesterEntity requester){
        return requesterService.register(requester);
    }

    @PostMapping("/bookAmbulance")
    public ResponseEntity<?> bookAmbulance(@RequestBody EmergencyRequestDTO request) {
        return emergencyRequestService.bookAmbulance(
                request.getRequesterId(),
                request.getLatitude(),
                request.getLongitude()
        );
    }




}
