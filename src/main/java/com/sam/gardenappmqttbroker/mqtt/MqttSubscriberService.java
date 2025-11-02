package com.sam.gardenappmqttbroker.mqtt;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sam.gardenappmqttbroker.domain.models.SensorReading;
import com.sam.gardenappmqttbroker.domain.repositories.ISensorReadingRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MqttSubscriberService {

    private final MqttClient mqttClient;
    private final ISensorReadingRepository sensorReadingRepository;
    private final ObjectMapper objectMapper;

    @Value("${mqtt.topic}")
    private String topic;

    @PostConstruct
    public void subscribe() throws Exception {
        mqttClient.subscribe(topic, this::handleMessage);
    }

    private void handleMessage(String topic, MqttMessage message) {
        try {
            String payload = new String(message.getPayload());

            SensorReading reading = objectMapper.readValue(payload, SensorReading.class);

            reading.setId(UUID.randomUUID());
            reading.setCreatedAt(LocalDateTime.now());
            reading.setUpdatedAt(LocalDateTime.now());
            reading.setVersion(UUID.randomUUID());
            sensorReadingRepository.save(reading);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
