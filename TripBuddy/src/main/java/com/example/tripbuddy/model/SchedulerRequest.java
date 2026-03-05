package com.example.tripbuddy.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SchedulerRequest {

    private String day;
    private String startTime;
    private String endTime;
    private String departureAirport;
    private String arrivalAirport;

}
