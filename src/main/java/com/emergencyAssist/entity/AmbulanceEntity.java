package com.emergencyAssist.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "ambulance")
public class AmbulanceEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long id;
    private String name;
    private String phoneNo;
    private double longitude;
    private double latitude;

    @Enumerated(EnumType.STRING)
    private AmbulanceStatus status = AmbulanceStatus.AVAILABLE;

    @OneToMany(mappedBy = "assignedAmbulance")
    private List<EmergencyRequestEntity> assignedRequest;

    public void addEmergencyRequest(EmergencyRequestEntity request){
        this.assignedRequest.add(request);
    }
}
