package com.sam.gardenappmqttbroker.mqtt;

import lombok.RequiredArgsConstructor;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MqttPublisherService {
    private final MqttClient mqttClient;

    public void publish(String topic, String payload) {
        try {
            if (!mqttClient.isConnected()) {
                mqttClient.connect();
            }

            MqttMessage message = new MqttMessage(payload.getBytes());
            message.setQos(1);
            mqttClient.publish(topic, message);

        } catch (MqttException e) {
            e.printStackTrace();
        }
    }

}
