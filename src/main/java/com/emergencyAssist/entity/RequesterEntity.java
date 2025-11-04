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
@Table(name = "requester")
public class RequesterEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long id;
    private String name;
    private String phoneNo;
    private String role = "USER";

    @OneToMany(mappedBy = "requester")
    private List<EmergencyRequestEntity> emergencyRequest;

    public void addEmergencyRequest(EmergencyRequestEntity request){
        this.emergencyRequest.add(request);
    }
}
