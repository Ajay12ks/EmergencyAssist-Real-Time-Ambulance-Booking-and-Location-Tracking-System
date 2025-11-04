package com.emergencyAssist.repository;

import com.emergencyAssist.entity.EmergencyRequestEntity;
import com.emergencyAssist.entity.RequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmergencyRequestRepo extends JpaRepository<EmergencyRequestEntity, Long> {

    List<EmergencyRequestEntity> findByStatus(RequestStatus status);
    List<EmergencyRequestEntity> findByRequester_Id(Long requesterId);

    List<EmergencyRequestEntity> findByAssignedAmbulance_Id(Long ambulanceId);

}
