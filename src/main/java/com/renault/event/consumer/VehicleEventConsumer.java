package com.renault.event.consumer;

import com.renault.event.VehicleCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class VehicleEventConsumer {

    @KafkaListener(topics = "vehicle.created", groupId = "garage-group")
    public void consumeVehicleCreated(VehicleCreatedEvent event) {
        System.out.println("Kafka Consumer: Vehicle Received");
        System.out.println("Event details: "+ event.getBrand()+" | "+event.getModel()+" | "+event.getGarageId());
    }
}
