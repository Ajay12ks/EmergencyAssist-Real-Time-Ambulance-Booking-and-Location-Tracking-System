package com.emergencyAssist.entity;

import lombok.Data;

@Data
public class EmergencyRequestDTO {
    private Long requesterId;
    private double latitude;
    private double longitude;
}
