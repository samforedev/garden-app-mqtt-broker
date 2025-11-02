package com.sam.gardenappmqttbroker.domain.models;

import lombok.Data;

@Data
public class SensorData {
    private String type;
    private double value;
}
