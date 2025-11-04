package com.emergencyAssist.service;

import com.emergencyAssist.entity.AmbulanceEntity;
import com.emergencyAssist.entity.AmbulanceStatus;
import com.emergencyAssist.repository.AmbulanceRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AmbulanceService {

    private final AmbulanceRepo ambulanceRepo;

    public ResponseEntity<?> register(AmbulanceEntity ambulanceEntity) {
        Optional<AmbulanceEntity> existingAmbulance = ambulanceRepo.findByPhoneNo(ambulanceEntity.getPhoneNo());

        if (existingAmbulance.isPresent()) {
            return ResponseEntity.ok(existingAmbulance.get());
        } else {
            ambulanceEntity.setStatus(AmbulanceStatus.AVAILABLE);
            AmbulanceEntity savedAmbulance = ambulanceRepo.save(ambulanceEntity);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedAmbulance);
        }
    }

    public ResponseEntity<?> changeStatus(Long id) {
        Optional<AmbulanceEntity> ambulanceOpt = ambulanceRepo.findById(id);

        if (ambulanceOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    java.util.Map.of("error", "Ambulance Not Found")
            );
        }

        AmbulanceEntity ambulance = ambulanceOpt.get();
        if (ambulance.getStatus() == AmbulanceStatus.BUSY)
            ambulance.setStatus(AmbulanceStatus.AVAILABLE);
        else
            ambulance.setStatus(AmbulanceStatus.BUSY);

        ambulanceRepo.save(ambulance);


        return ResponseEntity.ok(
                java.util.Map.of("status", ambulance.getStatus().name())
        );
    }
}
