package com.example.tripbuddy.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateFlightRequest {

    private String airLineName;
    private Integer capacity;
    private String flightId;
    private List<SchedulerRequest> listOfSchedule;

}
