package com.emergencyAssist.entity;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "emergency_request")
public class EmergencyRequestEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private double longitude;
    private double latitude;
    private Instant timestamp;

    @Enumerated(EnumType.STRING)
    private RequestStatus status = RequestStatus.PENDING;

    @ManyToOne
    @JoinColumn(name = "requester_id")
    private RequesterEntity requester;

    @ManyToOne
    @JoinColumn(name = "ambulance_id")
    private AmbulanceEntity assignedAmbulance;

    @PrePersist
    private void onCreate(){
        this.timestamp = Instant.now();
    }
}
