package com.renault.event.producer;

import com.renault.event.VehicleCreatedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

    @Component
    public class VehicleEventProducer {

        private final KafkaTemplate<String, VehicleCreatedEvent> kafkaTemplate;

        private static final String TOPIC = "vehicle.created";

        public VehicleEventProducer(KafkaTemplate<String, VehicleCreatedEvent> kafkaTemplate) {
            this.kafkaTemplate = kafkaTemplate;
        }

        public void sendEvent(VehicleCreatedEvent event) {
            kafkaTemplate.send(TOPIC, event);
            System.out.println("Kafka event sent: "+ event.getBrand());
        }
    }
