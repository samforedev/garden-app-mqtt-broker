package com.sam.gardenappmqttbroker.domain.models;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;

@Data
@NoArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = false)
@Document(collection = "readings")
public class SensorReading extends BaseEntity {
    private String gardenCode;
    private List<SensorData> sensors;
    private Instant timestamp;
}
