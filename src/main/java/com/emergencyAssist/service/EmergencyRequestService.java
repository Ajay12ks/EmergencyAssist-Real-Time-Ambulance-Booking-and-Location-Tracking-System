package com.emergencyAssist.service;

import com.emergencyAssist.entity.*;
import com.emergencyAssist.repository.AmbulanceRepo;
import com.emergencyAssist.repository.EmergencyRequestRepo;
import com.emergencyAssist.repository.RequesterRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class EmergencyRequestService {

    private final EmergencyRequestRepo emergencyRequestRepo;
    private final RequesterRepo requesterRepo;
    private final AmbulanceRepo ambulanceRepo;

    public ResponseEntity<?> bookAmbulance(Long requesterId, double latitude, double longitude) {
        Optional<RequesterEntity> requesterOpt = requesterRepo.findById(requesterId);
        if (requesterOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Requester not found");
        }

        List<AmbulanceEntity> availableAmbulances = ambulanceRepo.findByStatus(AmbulanceStatus.AVAILABLE);
        if (availableAmbulances.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No ambulances available currently");
        }

        AmbulanceEntity assignedAmbulance = availableAmbulances.get(0);
        RequesterEntity requester = requesterOpt.get();

        EmergencyRequestEntity request = new EmergencyRequestEntity();
        request.setRequester(requester);
        request.setAssignedAmbulance(assignedAmbulance);
        request.setLatitude(latitude);
        request.setLongitude(longitude);
        request.setStatus(RequestStatus.ASSIGNED);

        requester.addEmergencyRequest(request);
        assignedAmbulance.addEmergencyRequest(request);
        assignedAmbulance.setStatus(AmbulanceStatus.BUSY);

        requesterRepo.save(requester);
        ambulanceRepo.save(assignedAmbulance);
        emergencyRequestRepo.save(request);


        Map<String, Object> response = new HashMap<>();
        response.put("ambulanceName", assignedAmbulance.getName());
        response.put("ambulancePhone", assignedAmbulance.getPhoneNo());
        response.put("status", "Ambulance assigned successfully");

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
