package com.sam.gardenappmqttbroker.controller;

import com.sam.gardenappmqttbroker.mqtt.MqttPublisherService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/mqtt")
public class MqttController {

    private final MqttPublisherService mqttPublisherService;

    @Value("${mqtt.topic.publish}")
    private String topicPublish;

    @PostMapping("/{gardenCode}")
    public ResponseEntity<String> assignGarden(@PathVariable String gardenCode) {
        mqttPublisherService.publish(topicPublish, gardenCode);
        return ResponseEntity.ok("Garden Code: " + gardenCode);
    }

}
