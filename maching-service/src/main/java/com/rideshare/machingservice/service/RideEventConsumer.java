package com.rideshare.machingservice.service;

import com.rideshare.machingservice.event.RideRequestedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RideEventConsumer {
    private final MatchingService matchingService;

    /**
     * Listen to ride.requested kafka topic
     * Triggered every time ride service published a new ride request
     *
     * flow:
     * Ride Service -> kafka (ride.requested) -> this consumer -> MatchingService
     * */
    @KafkaListener(
            topics = "ride.requested",
            groupId = "matching-service-group"
    )
    public void consumeRideRequestedEvent(RideRequestedEvent event){
        try {
            matchingService.matchDriverForRide(event);
        }
        catch (Exception e){
            log.error("Error processing ride event: {} - {}",
                    event.getRideId(), e.getMessage());
        }
    }
}
