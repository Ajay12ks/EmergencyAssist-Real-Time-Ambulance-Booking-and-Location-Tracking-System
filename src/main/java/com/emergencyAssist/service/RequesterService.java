package com.emergencyAssist.service;

import com.emergencyAssist.entity.RequesterEntity;
import com.emergencyAssist.repository.RequesterRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RequesterService {

    private final RequesterRepo requesterRepo;

    public ResponseEntity<?> register(RequesterEntity requester){
        Optional<RequesterEntity> requesterEntity = requesterRepo.findByPhoneNo(requester.getPhoneNo());
        if(requesterEntity.isPresent()){
            return ResponseEntity.status(HttpStatus.OK).body(requesterEntity);
        }
        else {
            RequesterEntity savedRequester = requesterRepo.save(requester);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedRequester);
        }
    }


}
