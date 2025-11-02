package com.sam.gardenappmqttbroker.domain.repositories;

import com.sam.gardenappmqttbroker.domain.models.SensorReading;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.UUID;

public interface ISensorReadingRepository extends MongoRepository<SensorReading, UUID> { }
