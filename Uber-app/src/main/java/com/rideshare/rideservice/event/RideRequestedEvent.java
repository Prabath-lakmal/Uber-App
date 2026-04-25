package com.rideshare.rideservice.event;

//Event published to kafka when ride is requested
//Matching service consumes this event
//Topic: ride.requested

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class RideRequestedEvent {
    private String rideId;
    private String riderId;

    //pickup
    private double pickupLatitude;
    private double pickupLongitude;
    private String pickupAddress;

    //drop
    private double dropLatitude;
    private double dropLongitude;
    private String dropAddress;
}
