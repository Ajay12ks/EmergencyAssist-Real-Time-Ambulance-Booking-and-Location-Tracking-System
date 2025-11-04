package com.emergencyAssist.repository;

import com.emergencyAssist.entity.AmbulanceEntity;
import com.emergencyAssist.entity.AmbulanceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AmbulanceRepo extends JpaRepository<AmbulanceEntity, Long> {

    List<AmbulanceEntity> findByStatus(AmbulanceStatus status);
    Optional<AmbulanceEntity> findByPhoneNo(String phoneNo);
}
